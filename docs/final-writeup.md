# Final Write-up
<!-- Assembled with /final-writeup. Due Wed Dec 9. Sections marked (YOU) must be in your own words. -->

**Name:** Isabelle Garcia · **Project:** Arcade Game (Tic-tac-toe) · **Repo:** https://github.com/isa2235620/tic-tac-toe-project

## 1. Overview
Tic-Tac-Toe is a Java Swing desktop game for two people sharing one computer, or for one person playing
against a computer opponent that picks a random empty square. Every finished game is saved to a history
with the player names, mode, result and full move list. The History window lets you filter games by player
or mode, see win/draw/loss totals, and review any past game move by move. The unfinished game is saved
after every move, so you can close the app and pick up exactly where you left off.

## 2. Requirements and how I met them
Official requirements from `docs/reference/project-ideas.md` (Arcade Game + "Every project must").
Manual test numbers refer to the checklist in `docs/02-project-plan.md`.

| Requirement | How it's met | How to test it |
|---|---|---|
| Correct rules: legal moves, alternating turns | `Game.makeMove` rejects squares that are taken, off the board, or played after game over. `getCurrentMark` gives X after an even number of moves and O otherwise. | Manual 1, 4. JUnit `turnsAlternateStartingWithX`, `rejectsTakenSquareAndKeepsSameTurn` |
| Row / column / diagonal wins, and draws | `Game.updateResult` → `hasThreeInARow` checks all 8 lines after each move; 9 moves with no win is a draw. | Manual 1, 2, 3. JUnit `detectsRowColumnDiagonalWinsAndDraw` |
| Visible game state | `GameWindow` shows the 3×3 board and a status line from `Game.getStatusText()` ("Isa's turn (X)", "Isa wins!", "Draw"). | Manual 1, 2 |
| Mode 1: two local players | New game dialog, "2 Players" mode, two names. | Manual 1 |
| Mode 2: computer opponent making legal moves | `GameManager.playMove` → `chooseComputerSquare` picks a random square from `getEmptySquares()` right after the human's move. | Manual 7. JUnit `computerPlaysAnEmptySquareRightAfterHuman`, `computerDoesNotMoveAfterInvalidMove`, `computerDoesNotMoveWhenHumanEndsTheGame` |
| Restart without deleting past results | `startNewGame` only replaces `currentGame` and never touches `history`. It asks "Discard this game?" first if a game is unfinished. | Manual 8, 15. JUnit `newGameKeepsHistoryAndDropsUnfinishedGame`, `failedStartKeepsCurrentGame` |
| Record of completed games: names, mode, result, move history | `playMove` adds the game to `history` on the move that ends it. The History table shows X, O, mode, result and moves. | Manual 8. JUnit `finishedGameIsAddedToHistoryOnce` |
| Filter results by player or mode | `GameManager.filterHistory` (whole name, ignoring case, X or O; mode or "All"). The list updates as you type. | Manual 9, 10. JUnit `filterByPlayerIgnoresCaseAndMatchesXorO`, `filterByModeWithBlankPlayerShowsAllGamesOfThatMode` |
| Review a game's moves | Select a game → **Review** shows `Game.getReviewText()`: players, mode, result, numbered moves, final board. | Manual 11. JUnit `reviewTextListsPlayersMovesAndFinalBoard` |
| Calculated W/D/L totals, each game counted once | `GameManager.getTotalsText` counts the listed games. A game can only be recorded once because `makeMove` rejects any move after game over. | Manual 9, 10. JUnit `playerTotalsCountWinsDrawsAndLossesIgnoringCase`, `blankPlayerTotalsCountXWinsOWinsAndDraws`, `clickingAfterGameOverDoesNotRecordItAgain`, `vsComputerGameIsRecordedOnceWhoeverEndsIt` |
| Reject bad input with clear messages | Names: blank, contains `\|`, or the same name twice (ignoring case) show a red message in the dialog. Moves: "That square is already taken." and "Game over: click New game to play again." | Manual 4, 5, 6. JUnit `rejectsBlankName`, `rejectsSameNamesIgnoringCase`, `rejectsNameWithBarCharacter`, `rejectsMoveAfterGameOverAndKeepsBoard` |
| Save & reopen the unfinished game | `GameFileStore.saveCurrentGame` writes `data/current-game.txt` after every change. On startup the moves are replayed through `makeMove` to rebuild the board and whose turn it is. | Manual 12. JUnit `savedGameLoadsBackWithSameBoardNamesModeAndTurn`, `newGameWithNoMovesLoadsBackAndClearRemovesIt` |
| Save & reopen past results | `saveHistory` / `loadHistory` with `data/history.txt`, one game per line, oldest first. | Manual 13. JUnit `savedHistoryLoadsBackWithSameGamesResultsAndOrder` |
| Data in classes/objects and `ArrayList`s | `Game` objects; `ArrayList<Integer> moves`; `ArrayList<Game> history`. | See `docs/03-class-design.md` |
| Keep data consistent when things change | Abandoned games are never recorded, finished games are recorded once, and the result is rebuilt from the moves (never saved separately). Missing or broken save files are skipped without crashing. | Manual 15. JUnit `missingOrBrokenFileLoadsAsNoGame`, `missingHistoryIsEmptyAndBadOrUnfinishedLinesAreSkipped` |
| Sample data so the instructor can test | `data/history.txt` ships with 6 games (both modes, 3 players, 1 draw). | Manual 14. JUnit `sampleHistoryFileLoadsSixCompletedGamesWithExpectedResults` |

## 3. Architecture
Full design, class diagram and save format: [`docs/03-class-design.md`](03-class-design.md).

- **Model** (no Swing, all rules, all tested):
  - `Game` is one game: board, moves, turn, win/draw.
  - `GameManager` owns the current game and the `ArrayList<Game>` history. It checks names, plays the computer's move, records finished games once, filters, and counts totals.
- **Save/load:** `GameFileStore` reads and writes `data/current-game.txt` and `data/history.txt`. Each line is `mode|xName|oName|moves`. The result is not saved; replaying the moves rebuilds it (D11).
- **UI** (Swing):
  - `GameWindow` is the board and buttons.
  - `NewGameDialog` asks for the mode and names.
  - `HistoryWindow` shows the filtered table, totals and Review.

  They only display what the model returns and pass clicks to it.
- **`Main`** loads the saved data, builds `GameManager`, and opens the window.

**What changed from the original design:**
- `GameWindow` got a `GameFileStore` parameter in F12 so it can save after every move. `GameManager` still knows nothing about files (D12).
- In F9, the "Isa wins" / "Draw" text moved into `Game.getResultText()`, so the History table and Review use the same rule.
- Small private helper methods were added while building (`Game.getBoardText`; `GameFileStore.toSquare`, `readFirstLine`, `readAllLines`, `writeText`). They are now listed in the design doc.

## 4. How to run
Requires Java 21 or newer.
- **Windows:** double-click `run.bat` (or `bash run.sh` in Git Bash)
- **Mac:** open Terminal in this folder → `bash run.sh`
- **Tests:** `test.bat` on Windows, or `bash test.sh`
- **Sample data:** `data/history.txt` has 6 finished games (players Isa, Sam, Lee; both modes; 1 draw).
  Open **History** right away to see them. Example: filter by `isa` to get 3 games: 2 wins, 0 draws, 1 loss.
  Your unfinished game is saved to `data/current-game.txt`, which is not committed to Git.

## 5. Testing
**JUnit:** 27 tests, all passing (`bash test.sh`, run Dec 7 from a clean `out/` folder). They cover model rules and save/load only, not Swing.

| Test class | Tests | What they check |
|---|---|---|
| `GameTest` | `turnsAlternateStartingWithX`, `rejectsTakenSquareAndKeepsSameTurn`, `rejectsMoveAfterGameOverAndKeepsBoard`, `detectsRowColumnDiagonalWinsAndDraw`, `reviewTextListsPlayersMovesAndFinalBoard` | Turns, legal moves, win/draw detection, review text |
| `GameManagerTest` | `computerPlaysAnEmptySquareRightAfterHuman`, `computerDoesNotMoveAfterInvalidMove`, `computerDoesNotMoveWhenHumanEndsTheGame` | Computer opponent |
| | `rejectsBlankName`, `rejectsSameNamesIgnoringCase`, `rejectsNameWithBarCharacter`, `failedStartKeepsCurrentGame` | Name validation |
| | `newGameKeepsHistoryAndDropsUnfinishedGame`, `finishedGameIsAddedToHistoryOnce`, `clickingAfterGameOverDoesNotRecordItAgain`, `vsComputerGameIsRecordedOnceWhoeverEndsIt` | History is recorded once; restart keeps it |
| | `filterByPlayerIgnoresCaseAndMatchesXorO`, `filterByModeWithBlankPlayerShowsAllGamesOfThatMode`, `playerTotalsCountWinsDrawsAndLossesIgnoringCase`, `blankPlayerTotalsCountXWinsOWinsAndDraws` | Filtering and totals |
| `GameFileStoreTest` | `savedGameLoadsBackWithSameBoardNamesModeAndTurn`, `newGameWithNoMovesLoadsBackAndClearRemovesIt`, `missingOrBrokenFileLoadsAsNoGame`, `savedHistoryLoadsBackWithSameGamesResultsAndOrder`, `missingHistoryIsEmptyAndBadOrUnfinishedLinesAreSkipped`, `sampleHistoryFileLoadsSixCompletedGamesWithExpectedResults` | Save/load round trips, bad files, the sample file |
| `SetupCheckTest` | `junitRuns` | JUnit is set up |

**Manual checklist** (`docs/02-project-plan.md`, 15 tests):
- **Ticked as passing:** 1, 2, 4, 5, 6, 7, 13 and 15.
- **Not ticked yet:** 3, 8, 9, 10, 11, 12 and 14. The steering log records that I tested these features by hand while building them (F7–F9, F10, F12, F14). Test 3 is also covered by `detectsRowColumnDiagonalWinsAndDraw`.
- **TODO before submitting:** run the unticked tests once more in the finished app and tick them. Test 14 needs a fresh download of the repo.

## 6. Known issues / not finished
- **Stretch goal not done:** the winning row is not highlighted in color (D2).
- **Playing changes the sample file.** Finished games are added to `data/history.txt`, so after you play, the History window shows more than the 6 sample games. The `sampleHistoryFile...` test also fails until the file is restored with `git checkout data/history.txt` (D16).
- **The computer is not smart.** It picks a random empty square on purpose, which the requirements allow (D1).
- **Player filter needs the whole name.** "is" does not find "Isa". Upper/lower case is ignored (D9).
- **Save errors are silent.** If a save file can't be written, the message only goes to the terminal, not a pop-up. Broken lines in a save file are skipped without telling the user.
## 7. Concept connections
Full map with file and line references: [`docs/concept-map.md`](concept-map.md). My top 3:
1. **`if/else` statements and validation** (`Game.makeMove`): These prevent players from selecting an occupied square, selecting an invalid square, or continuing to play after the game has ended.
2. **For-each loops and filtering** (`GameManager.filterHistory`): These allow the user to search through previous games by player name or game mode without changing the original game history.
3. **Encapsulation** (`Game`'s private fields, no setters, `getMoves()` returns a copy): This protects the game's data from being changed incorrectly and ensures that moves follow the game's rules.

## 8. How I steered Claude (YOU)
Although Claude recommended other projects because of the deadline, I chose Tic-Tac-Toe because I was already familiar with the game and its rules. I felt that this would make it easier for me to develop and test the application. During automated testing, I made sure Claude undid the temporary changes to the code so the original application would continue to function correctly. Throughout the project, I also tested the application myself before allowing Claude to mark features as completed. This helped me verify that each feature worked as expected, identify potential errors, and better understand how the program worked.

## 9. What I learned (YOU)
One programming concept I understand better after completing this project is if/else statements and input validation. I learned how these are used to prevent invalid moves, such as selecting a square that is already occupied. I also learned the importance of breaking a large project into smaller steps and testing each feature before moving on to the next one. This makes it easier to identify and correct errors throughout the development process. Working with Claude helped me understand how AI can assist with writing code, explaining programming concepts, and identifying errors. However, I also learned that AI can make mistakes, so it is important to review its responses and test the application myself rather than assume everything is correct.

## 10. With one more week I would... (YOU)
If I had one more week to work on this project, I would improve the visual appearance of the game by highlighting the three winning squares. This would make it easier for players to recognize how they won. I would also improve the computer opponent by allowing it to recognize potential winning moves and block the player's winning moves instead of randomly selecting an available square. These improvements would make the application more visually appealing, interactive, and challenging for players.

## Notes: "In my words" explanations (YOU, optional, from /explain-it)
