# Decisions
<!-- Claude adds entries during /grill-me and planning. Only the "why did you do it that way?" decisions.
Newest at the bottom. Template:

## D<number>: <short title>
**Decided:** what we chose.
**Why:** the reason, in 1-2 sentences.
**Other options:** what we didn't pick (optional).
-->

## D1: Computer opponent picks a random empty square
**Decided:** In computer mode, the computer chooses a random empty square.
**Why:** The requirements only ask for legal moves, and random is the simplest rule to code and explain. It also keeps the project small with the Dec 9 deadline.
**Other options:** A smarter computer that blocks winning moves (cut for time).

## D2: Simplicity over extras
**Decided:** Classic X and O, no theme. Official requirements first. The only stretch goal is highlighting the winning row, and only if time allows.
**Why:** The deadline is close, and beginner-friendly code is easier to explain in the Q&A.
**Other options:** A themed look, or replaying past games step by step (cut for time).

## D3: X always goes first; the human is X against the computer
**Decided:** X always moves first. In computer mode the human is X, the computer is O, and the computer moves right after the human.
**Why:** One fixed rule is the easiest to code, test, and explain.
**Other options:** Letting players choose who starts, or alternating who starts each game.

## D4: Player names are required and must be different
**Decided:** In 2-player mode both names are required and must be different. In computer mode the human types a name and O is named "Computer". Blank names are rejected with a message.
**Why:** Results must be filterable by player, so names need to be real, and two identical names would make the totals confusing.
**Other options:** Optional names with defaults like "Player X".

## D5: What the win/draw/loss totals show
**Decided:** When the history is filtered by a player, show that player's wins, draws, and losses. With no player filter, show X wins, O wins, and draws for the listed games.
**Why:** It matches the demo ("filter by player, show totals") and is one loop with an if, which is easy to explain.
**Other options:** Only X/O/draw counts, or a table of every player's totals.

## D6: Auto-save the unfinished game after every move
**Decided:** After every move the current game is saved to `data/current-game.txt`. On startup, a saved game resumes. When a game ends it goes into the history and the current-game file is cleared. Clicking "New game" mid-game throws the unfinished game away without recording it.
**Why:** You can't forget to save, so "close mid-game and reopen" always works in the demo, and only completed games count toward totals.
**Other options:** A manual "Save game" button.

## D7: Squares are numbered 1–9; move history is a list of square numbers
**Decided:** Squares are numbered 1–9, left to right and top to bottom. A move history is a list of square numbers in order (for example `5,1,9,3,7`). Odd-numbered moves are X's, even-numbered moves are O's.
**Why:** One number per move fits a plain `ArrayList<Integer>`, saves easily as text, and is easy to explain.
**Other options:** Row/column pairs like `(1,1)`.

## D8: Reviewing a past game shows a summary, not a replay
**Decided:** Selecting a game in the history and clicking Review shows the players, mode, result, a numbered move list, and the final board as text.
**Why:** It meets "review a game's moves" with the least code. Step-through replay was cut in D2.
**Other options:** A replay with Next/Back buttons.

## D9: Player filter uses whole names and ignores upper/lower case
**Decided:** A game matches a player filter if that name was X or O, compared with `equalsIgnoreCase`. A blank player box means "any player". The mode filter is All / 2 Players / Vs Computer.
**Why:** Matching the whole name keeps the totals accurate (so "Al" does not count Alex's games).
**Other options:** Partial matching ("Is" matches "Isabelle").

## D10: One `Game` class for the current game and for history entries
**Decided:** A completed game in the history is the same `Game` object, just finished. There is no separate record class.
**Why:** A finished `Game` already holds the names, mode, moves, and result, so a second class would only duplicate them and add one more class to explain.
**Other options:** A separate `GameRecord` class for history entries.

## D11: Save only the mode, names, and moves; rebuild everything else
**Decided:** Each saved game is one line `mode|xName|oName|moves`. On load, the board, the turn, and the result are rebuilt by replaying the moves through `Game.makeMove`.
**Why:** With one source of truth, the saved result can never disagree with the moves, and loading reuses tested code.
**Other options:** Also saving the board and the result.

## D12: The UI calls save; the file store takes a folder name
**Decided:** `GameWindow` calls `GameFileStore` after each move and when a game ends. `GameManager` knows nothing about files. `GameFileStore` is created with a folder name (`"data"` in the app, a test folder in tests).
**Why:** Tests can play whole games through `GameManager` without touching the real save files.
**Other options:** `GameManager` saving to disk itself after every move.

## D13: Errors come back as a String message
**Decided:** Methods that can fail (`startNewGame`, `playMove`, `makeMove`) return a `String`: `""` means OK, anything else is the message for the UI to show. Names are trimmed, must not be blank, must not contain `|`, and must be different ignoring upper/lower case (in Vs Computer mode the name can't be "Computer").
**Why:** Exceptions aren't covered in CSC110 yet, and keeping the message text in the model means it can be tested. Names are compared ignoring case because the history filter ignores case (D9).
**Other options:** Returning `boolean` and letting the UI write the messages.

## D14: Where errors appear, and the exact name messages
**Decided:** New game errors show in red inside the New game dialog, and the dialog stays open. All other messages (taken square, game over, "Discard this game?", Review with nothing selected) show in a pop-up (`JOptionPane`). Name messages: "Please enter a name for each player.", "Names can't contain the | character.", "The two players need different names." Review with no game selected says "Select a game in the list first."
**Why:** Chosen during the UI prototype. Keeping the dialog open lets the player fix the name without retyping everything, and a pop-up makes a bad move hard to miss.
**Other options:** Red text under the status line for move errors.

## D15: History is a modal window that filters as you type
**Decided:** `HistoryWindow` is a modal `JDialog`: the game window waits until it is closed. The list re-filters on every keystroke in the Player box and every change of the Mode drop-down (no Filter button), matching the prototype.
**Why:** Modal means the list is built fresh each time it opens, so it can never show an out-of-date history. Filtering as you type matches the prototype the student clicked through.
**Other options:** A separate window that stays open while playing (would need refreshing after each game); a Filter button (simpler to explain, but different from the prototype).

## D16: The shipped sample history is restored by hand before committing
**Decided:** `data/history.txt` is committed with 6 sample games (F14). Playing adds new games to the same file, so before committing the student runs `git checkout data/history.txt` to put the sample back. A test (`sampleHistoryFileLoadsSixCompletedGamesWithExpectedResults`) reads the real file and fails if it is not the 6-game sample.
**Why:** Keeps the code simple (one history file, no special "sample" logic) and the instructor always gets the same known data.
**Other options:** Let extra games pile up in the sample (messy, results unpredictable); a separate sample file copied on first run (more code).
