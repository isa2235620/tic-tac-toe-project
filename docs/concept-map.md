# Concept Map
<!-- Filled by /final-writeup (Part 1). Mark your top 3 with ⭐ for the slides. -->

How each CSC110 concept shows up in my tic-tac-toe app. Line numbers point to where the example starts.

## CSC110 concepts in my code
| Concept | Where (File → method) | How it's used here |
|---|---|---|
| Variables & types (`int`, `boolean`, `String`) | `GameManager.java:299` → `filterHistory()` | Two `boolean` variables (`playerOk`, `modeOk`) hold the answer to each filter question before the `if` uses them. |
| Calculations (`%`, `+`, `-`) | `Game.java:54` → `getCurrentMark()` | `moves.size() % 2 == 0` decides whose turn it is: X after an even number of moves, O after an odd number. |
| | `Game.java:84` → `getMarkAt()` | `board[square - 1]` turns a square number (1–9) into an array index (0–8). |
| Casting | Not used for numbers | The app only uses whole numbers (squares, counts), so no `int`/`double` casting was needed. (`HistoryWindow.java:82` has a `(String)` cast, but that is a Swing object cast, not the CSC110 kind.) |
| Output & string concatenation | `Game.java:111` → `getStatusText()` | Builds the line under the board, like `"Isa's turn (X)"`, by joining the name, text and mark with `+`. |
| | `Game.java:130` → `getReviewText()` | Builds the multi-line Review summary piece by piece, using `"\n"` for new lines. |
| `Scanner` input | Not used for the keyboard | The GUI replaces typed console input. `Scanner` is still used, but to read save files (see Beyond CSC110). |
| `String` methods (`equals`, `equalsIgnoreCase`, `contains`, `trim`) | `GameManager.java:40` → `checkNames()` | `equals("")` catches blank names, `contains("|")` blocks the save-file separator, `equalsIgnoreCase` stops "Isa" vs "isa". |
| | `GameManager.java:24` → `startNewGame()` | `trim()` removes extra spaces around names before they are checked. |
| ⭐ `if / else if / else` & validation | `Game.java:36` → `makeMove()` | Three checks in a row (game over? square 1–9? square free?) each return an error message; only a legal move changes the board. |
| | `GameManager.java:40` → `checkNames()` | Returns the first problem found with the names, or `""` if they are OK. |
| Boolean logic (`&&`, `\|\|`, `!`) | `Game.java:178` → `hasThreeInARow()` / `isLine()` | A win is line 1 **or** line 2 **or** … of 8 lines; each line is square a **and** b **and** c holding the same mark. |
| | `GameFileStore.java:75` → `fromLine()` | `!mode.equals(...) && !mode.equals(...)` rejects a save line whose mode is neither allowed value. |
| `for` loop (counting) | `Game.java:147` → `getBoardText()` | Loops over squares 1–9, adding `" \| "` between columns and a new line after every 3rd square (`square % 3`). |
| ⭐ Enhanced for-each loop | `GameManager.java:85` → `filterHistory()` | `for (Game game : history)` visits every saved game to check it against the filters. |
| `while` loop | `GameFileStore.java:129` → `readAllLines()` | Keeps reading while the file still has another line. |
| `do-while` | Not used | No loop here needed to run once before checking, so it wasn't a natural fit. |
| `break` | Not used | Loops use an early `return` instead (for example `fromLine()` returns `null` as soon as a bad move is found). |
| Accumulators & counters | `GameManager.java:97` → `getTotalsText()` | Counters `wins`, `draws`, `losses` start at 0 and go up by one (`++`) for each listed game. |
| | `Game.java:99` → `getMovesText()` | A `String` accumulator builds `"1,4,2,5,3"` and only adds a comma when it isn't the first move. |
| Methods: parameters & return values | `GameManager.java:136` → `countText(count, singular, plural)` | Takes 3 parameters and returns `"1 win"` or `"2 wins"`, so the totals code doesn't repeat the same `if` three times. |
| Breaking a problem into pieces | `Game.java:165` → `updateResult()` | After each move, `makeMove` calls `updateResult`, which calls `hasThreeInARow`, which calls `isLine` 8 times. Each method does one small job. |
| Classes & objects | `Game.java:5` → `Game` | Each game played is one `Game` object; the history is a list of them. |
| Constructors & `this` | `Game.java:23` → `Game(mode, xName, oName)` | `this.mode = mode` copies the parameters into fields, then it sets up an empty board and an empty move list. |
| ⭐ Encapsulation (`private` + getters) | `Game.java:15–20` (fields) and `Game.java:210` → `getMoves()` | All fields are `private`. There is no `setResult`, so only `makeMove` can change the game. `getMoves()` returns a *copy* so other code can't change the moves list directly. |
| Objects holding references to other objects | `GameManager.java:11–12` | `GameManager` holds the `currentGame` (a `Game`) and `history` (an `ArrayList<Game>`). `GameWindow` holds a `GameManager`. |
| String constants for statuses | `Game.java:10–13` | `IN_PROGRESS`, `X_WINS`, `O_WINS`, `DRAW` are named constants, so a typo becomes a compile error instead of a silent bug. |
| 1D array | `Game.java:18` → `board` | `String[] board` of 9 squares holds `""`, `"X"` or `"O"`. |
| | `GameWindow.java:32` → `squareButtons` | An array of 9 buttons, one per square, so `refresh()` can update each one in a loop. |
| 2D array | Not used | I chose a 1D board numbered 1–9 because the players and the save file already use square numbers 1–9. |
| `ArrayList` (`add`, `get`, `size`) | `Game.java:48` → `makeMove()` | `moves.add(square)` records each move in order; `moves.size()` tells whose turn it is and when the board is full. |
| | `GameManager.java:74` → `chooseComputerSquare()` | Picks a random index from 0 to `size() - 1` and uses `get(index)` to choose an empty square. |
| ⭐ Searching / filtering into a new list | `GameManager.java:82` → `filterHistory()` | Builds a **new** list of games that match the player and mode, leaving the real history unchanged. |
| | `Game.java:88` → `getEmptySquares()` | Builds a new list of the squares that are still empty, for the computer to choose from. |
| Testing with JUnit | `test/GameTest.java:48` → `detectsRowColumnDiagonalWinsAndDraw()` | Plays a row, a column, a diagonal and a full board, then uses `assertEquals` to check the result for each. |
| | `test/GameManagerTest.java` → `rejectsSameNamesIgnoringCase()` | Checks that "Isa" vs "isa" gives the "different names" message. |

## Beyond CSC110 (Claude wrote these; I can describe what they do)
| Topic | Where | What it does |
|---|---|---|
| Swing GUI windows | `GameWindow.java`, `NewGameDialog.java`, `HistoryWindow.java` | Build the windows from buttons, labels, text fields, radio buttons and a table. They only display what the model says. |
| `extends JFrame` / `JDialog` (inheritance) | `GameWindow.java:18`, `NewGameDialog.java:19`, `HistoryWindow.java:23` | Makes my class "a kind of" Swing window so it gets all the window behavior for free. |
| Lambdas in listeners | `GameWindow.java:63`, `HistoryWindow.java:60`, `NewGameDialog.java:54` | Short code like `e -> onSquareClicked(square)` that runs when a button is clicked or the filter text changes. |
| `JTable`, `JOptionPane`, `ButtonGroup` | `HistoryWindow.java:69`, `GameWindow.java:87`, `NewGameDialog.java:50` | A table for the history, pop-up message boxes, and radio buttons where only one mode can be picked. |
| `invokeLater` (event thread) | `Main.java:13` | Starts the windows on the thread Swing expects. |
| File I/O (`File`, `Scanner` on a file, `PrintWriter`) | `GameFileStore.java:106`, `:123`, `:140` | Reads and writes `data/current-game.txt` and `data/history.txt` as plain text, one game per line. |
| `split` with `"\\|"` | `GameFileStore.java:70` → `fromLine()` | Cuts a saved line like `2 Players\|Isa\|Sam\|5,1,9` into its 4 fields. |
| Exceptions (`try/catch`) | `GameFileStore.java:98` → `toSquare()`, plus the 3 file methods | Handles "that text isn't a number" and "the file isn't there" so a bad or missing save file doesn't crash the app. |
| `Random` | `GameManager.java:13`, `:76` | Picks a random empty square for the computer player. |

## My top 3 ⭐ and why they matter (in my words)
1. ⭐ **`if/else` statements and validation** (`Game.java:36` → `makeMove()`): These prevent players from selecting an occupied square, selecting an invalid square, or continuing to play after the game has ended.
2. ⭐ **For-each loops and filtering** (`GameManager.java:82` → `filterHistory()`): These allow the user to search through previous games by player name or game mode without changing the original game history.
3. ⭐ **Encapsulation** (`Game.java:15–20`, `Game.java:210` → `getMoves()`): This protects the game's data from being changed incorrectly and ensures that moves follow the game's rules.
