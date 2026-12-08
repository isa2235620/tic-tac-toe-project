# Class Design (Data Design)
Tic-Tac-Toe · decisions D1–D13 in `docs/decisions.md` · words in `docs/glossary.md`.
Keep this TRUE as the code changes: Claude reads it before every feature.

## Big picture
`Game` holds one game (names, mode, board, moves) and knows the rules of a single game.
`GameManager` owns the current game and the history (`ArrayList<Game>`) and enforces the app-wide rules
(valid names, computer move, record each completed game once, filter, totals). The UI classes only call
`GameManager` / `Game` getters and display the `String` messages they return. `GameFileStore` turns games
into text lines and back; the UI calls it to save (D12).

## Class diagram
```mermaid
classDiagram
    class Game {
        -String mode
        -String xName
        -String oName
        -String[] board
        -ArrayList~Integer~ moves
        -String result
        +makeMove(int square) String
        +getCurrentMark() String
        +getCurrentPlayerName() String
        +isOver() boolean
        +getWinnerName() String
        +hasPlayer(String name) boolean
        +getEmptySquares() ArrayList~Integer~
        +getStatusText() String
        +getResultText() String
        +getReviewText() String
    }
    class GameManager {
        -Game currentGame
        -ArrayList~Game~ history
        -Random random
        +startNewGame(String mode, String xName, String oName) String
        +playMove(int square) String
        +filterHistory(String player, String mode) ArrayList~Game~
        +getTotalsText(ArrayList~Game~ games, String player) String
    }
    class GameFileStore {
        -String folder
        +saveCurrentGame(Game game)
        +loadCurrentGame() Game
        +clearCurrentGame()
        +saveHistory(ArrayList~Game~ history)
        +loadHistory() ArrayList~Game~
    }
    class GameWindow
    class NewGameDialog
    class HistoryWindow
    class Main
    GameManager "1" --> "0..1" Game : currentGame
    GameManager "1" --> "*" Game : history
    GameFileStore ..> Game : reads/writes
    Main ..> GameFileStore : loads at startup
    Main ..> GameWindow : opens
    GameWindow --> GameManager
    GameWindow --> GameFileStore
    GameWindow ..> NewGameDialog : opens
    GameWindow ..> HistoryWindow : opens
    HistoryWindow --> GameManager
```

## Classes

### `Game` — model
**Responsibility:** One game of tic-tac-toe: who plays, the board, the moves so far, and the rules of a single game (legal move, whose turn, win/draw).

Constants: `TWO_PLAYERS = "2 Players"`, `VS_COMPUTER = "Vs Computer"`, `COMPUTER_NAME = "Computer"`,
`IN_PROGRESS = "In progress"`, `X_WINS = "X wins"`, `O_WINS = "O wins"`, `DRAW = "Draw"`.

| Fields (all private) | Type | Meaning |
|---|---|---|
| `mode` | `String` | `TWO_PLAYERS` or `VS_COMPUTER` |
| `xName`, `oName` | `String` | player names (O is `"Computer"` in Vs Computer) |
| `board` | `String[]` (9) | `""`, `"X"` or `"O"`; index 0 = square 1 |
| `moves` | `ArrayList<Integer>` | square numbers in order (D7) |
| `result` | `String` | `IN_PROGRESS`, `X_WINS`, `O_WINS` or `DRAW` |

| Method | Purpose |
|---|---|
| `Game(String mode, String xName, String oName)` | empty board, no moves, `IN_PROGRESS` (names already checked by `GameManager`) |
| `String makeMove(int square)` | `""` if placed; else `"Game over: click New game to play again."`, `"That square is already taken."` or `"Pick a square from 1 to 9."`. Adds to `moves`, then updates `result` |
| `String getCurrentMark()` | `"X"` if an even number of moves were made, else `"O"` |
| `String getCurrentPlayerName()` | name of whoever has the current mark |
| `boolean isOver()` | `result` is not `IN_PROGRESS` |
| `String getWinnerName()` | winner's name, or `""` for a draw / in progress |
| `boolean hasPlayer(String name)` | `name` equals X or O, ignoring case (D9) |
| `ArrayList<Integer> getEmptySquares()` | squares still free (used by the computer) |
| `String getMarkAt(int square)` | for drawing the buttons |
| `String getMovesText()` | `"1,4,2,5,3"` (for saving and review) |
| `String getStatusText()` | `"Isa's turn (X)"`, `"Isa wins!"`, `"Draw"` |
| `String getResultText()` | `"Isa wins"` or `"Draw"` (history table and review) |
| `String getReviewText()` | players, mode, result, numbered move list, final board as 3 text rows (D8) |
| `private void updateResult(String mark)` | after each move: did `mark` (the mover) win? else board full → draw |
| `private boolean hasThreeInARow(String mark)` | calls `isLine` for the 8 lines (3 rows, 3 columns, 2 diagonals) |
| `private boolean isLine(String mark, int a, int b, int c)` | are these three squares all `mark`? |
| `private String getBoardText()` | final board as 3 rows like `X \| O \| .` (used by `getReviewText`; added in F9) |
| getters | `getMode`, `getXName`, `getOName`, `getResult`, `getMoves` (no setters: a game only changes through `makeMove`) |

**CSC110 concepts shown:** class with private fields and a constructor, `String` constants, arrays, `ArrayList<Integer>`, loops, `if/else`, methods with return values, private helper methods, `equalsIgnoreCase`.

### `GameManager` — manager
**Responsibility:** Owns the current game and the history, and enforces the app-wide rules: valid names, the computer's move, recording each completed game exactly once, filtering, and totals.

Constants: `ALL_MODES = "All"` (for the filter), `NO_GAME_MESSAGE = "Click New game to start."` (status line / click with no game).

| Fields (all private) | Type | Meaning |
|---|---|---|
| `currentGame` | `Game` | game being played; `null` until one is started or loaded |
| `history` | `ArrayList<Game>` | completed games, oldest first |
| `random` | `Random` | picks the computer's square |

| Method | Purpose |
|---|---|
| `GameManager(ArrayList<Game> history, Game savedGame)` | starts from loaded data (`savedGame` may be `null`) |
| `String startNewGame(String mode, String xName, String oName)` | trims names, checks them (D4, D13); if OK replaces `currentGame` (the unfinished one is dropped, not recorded: D6). In Vs Computer, `oName` is ignored and set to `"Computer"` |
| `String playMove(int square)` | `NO_GAME_MESSAGE` (`"Click New game to start."`) if there is no current game; else human move via `makeMove`; if OK and Vs Computer and not over → computer move; if the game just ended → add to `history`. Returns the error or `""` |
| `private int chooseComputerSquare()` | random square from `currentGame.getEmptySquares()` (D1) |
| `private String checkNames(String xName, String oName)` | called after trimming and after O is set to `"Computer"` in Vs Computer; `""` or the message (D14): `"Please enter a name for each player."`, `"Names can't contain the \| character."`, or `"The two players need different names."` (ignoring case) |
| `ArrayList<Game> filterHistory(String player, String mode)` | games matching player (blank = any) and mode (`ALL_MODES` = any) |
| `String getTotalsText(ArrayList<Game> games, String player)` | with player: `"Isa: 3 wins, 1 draw, 2 losses"`; blank: `"X wins: 3, O wins: 2, Draws: 1"` (D5). The player name is shown as typed (trimmed) |
| `private String getMarkTotalsText(ArrayList<Game> games)` | the blank-player version: counts X wins, O wins, draws |
| `private String countText(int count, String singular, String plural)` | `"1 win"` / `"2 wins"` |
| `Game getCurrentGame()`, `ArrayList<Game> getHistory()` | getters |

**CSC110 concepts shown:** manager class owning `ArrayList`s, object references, validation with `if/else`, for-each loops for filter and counting, returning a new `ArrayList`, `Random`.

### `GameFileStore` — file store
**Responsibility:** Saves games to plain text files in one folder and loads them back. Missing files mean "nothing saved yet"; unreadable lines are skipped.

| Fields (all private) | Type | Meaning |
|---|---|---|
| `folder` | `String` | `"data"` in the app, a test folder in tests (D12) |

| Method | Purpose |
|---|---|
| `GameFileStore(String folder)` | remember the folder |
| `void saveCurrentGame(Game game)` | write one line to `current-game.txt` |
| `Game loadCurrentGame()` | the saved game, or `null` if missing/empty/bad |
| `void clearCurrentGame()` | empty `current-game.txt` (game ended) |
| `void saveHistory(ArrayList<Game> history)` | rewrite `history.txt`, one line per game |
| `ArrayList<Game> loadHistory()` | all readable lines that replay to a completed game, in file order; empty list if file missing |
| `private String toLine(Game game)` | `mode\|xName\|oName\|moves` |
| `private Game fromLine(String line)` | split on `\|`, make a `Game`, replay moves with `makeMove` (D11); `null` if bad |
| `private int toSquare(String text)` | the square number, or `0` (never legal) if the text isn't a whole number (added in F12) |
| `private String readFirstLine(String fileName)` / `private ArrayList<String> readAllLines(String fileName)` | read a file; `""` / empty list if it's missing (added in F12/F13) |
| `private void writeText(String fileName, String text)` | replace a file's contents, creating the folder if needed (added in F12) |

**CSC110 concepts shown:** `Scanner` reading lines, `String.split`, `Integer.parseInt`, loops, `ArrayList`. BEYOND CSC110: `File`, `PrintWriter`, try/catch.

### `GameWindow` — UI (BEYOND CSC110: Swing, extends `JFrame`)
**Responsibility:** The main window: 3×3 square buttons, status line, **New game** and **History** buttons.
Key methods: `GameWindow(GameManager manager, GameFileStore store)` (built in F3 without `store`; the `store` parameter was added in F12, which saves right after a new game starts and after every successful move; the History button opens `HistoryWindow` since F8), `private void onSquareClicked(int square)` (calls `manager.playMove`; shows the message if not `""`; saves the current game; if the game is over, calls `saveHistory` + `clearCurrentGame` (history saving added in F13)), `private void onNewGame()` (asks "Discard this game?" if unfinished, then calls `openNewGameDialog`), `public void openNewGameDialog()` (shows the modal `NewGameDialog`, then refreshes; `Main` calls it at startup when there is no game), `private void refresh()` (button text from `getMarkAt`, status from `getStatusText`, or `NO_GAME_MESSAGE` and a blank board when there is no game).

### `NewGameDialog` — UI (BEYOND CSC110: Swing)
**Responsibility:** Lets the player pick the mode (radio buttons) and type names; calls `manager.startNewGame` and shows its message in red until it returns `""` or the player cancels. In Vs Computer the O box is greyed out and shows "Computer". A modal `JDialog` (D14).

### `HistoryWindow` — UI (BEYOND CSC110: Swing)
**Responsibility:** Player box, mode drop-down (All / 2 Players / Vs Computer), table of games (# · X · O · Mode · Result · Moves), totals line, **Review** button. A modal `JDialog` that re-filters as you type (D15). Calls `filterHistory` and `getTotalsText`; Review shows `getReviewText()` in a message box. Built in F8 with the filter and table; totals come in F10, Review in F9.

### `Main`
**Responsibility:** Creates `GameFileStore("data")`, loads the history and the current game, builds `GameManager`, opens `GameWindow` (which opens `NewGameDialog` if there is no current game).

## Where the rules live
| Rule | Class.method |
|---|---|
| Square must be 1–9, empty, and game not over | `Game.makeMove` |
| X first, turns alternate | `Game.getCurrentMark` (from number of moves) |
| Win on 8 lines / draw when full | `Game.updateResult` → `hasThreeInARow` → `isLine` |
| Names required, no `\|`, different; O = "Computer" in Vs Computer | `GameManager.startNewGame` → `checkNames` |
| Computer plays a random empty square right after the human | `GameManager.playMove` → `chooseComputerSquare` |
| Completed game added to history exactly once | `GameManager.playMove` (only when the move just ended the game) |
| New game mid-game drops the unfinished game | `GameManager.startNewGame` |
| Filter by whole name (ignore case) and mode | `GameManager.filterHistory` → `Game.hasPlayer` |
| W/D/L totals | `GameManager.getTotalsText` |
| Missing file / bad line doesn't crash | `GameFileStore.loadHistory`, `loadCurrentGame`, `fromLine` |

## Save file format
Both files use the same line format: `mode|xName|oName|moves` (moves are square numbers, comma-separated, may be empty).
The result is not saved; it is rebuilt by replaying the moves (D11).

`data/history.txt` (one completed game per line):
```
2 Players|Isa|Sam|1,4,2,5,3
Vs Computer|Isa|Computer|5,1,9,3,7,2
2 Players|Sam|Lee|1,2,3,5,4,6,8,7,9
```
`data/current-game.txt` (zero or one line):
```
2 Players|Isa|Sam|5,1
```
