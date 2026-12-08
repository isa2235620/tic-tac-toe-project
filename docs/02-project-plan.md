# Project Plan: Tic-Tac-Toe

**Project:** Arcade Game (tic-tac-toe) · **Final due:** Wed Dec 9 · **Feature freeze:** Mon Dec 7
Rule decisions are explained in `docs/decisions.md` (D1–D9). Words are defined in `docs/glossary.md`.

## Requirements → features
Every official requirement (from `docs/reference/project-ideas.md`, Arcade Game + "Every project must")
maps to at least one feature (F1–F14, listed under "Features by priority").

| Requirement (official) | Feature(s) | Priority |
|---|---|---|
| Correct rules: legal moves, alternating turns | F1 Board & turns | Must |
| Row / column / diagonal wins, and draws | F2 Win & draw detection | Must |
| Visible game state | F3 Game window (board + status line: whose turn, or who won) | Must |
| Mode: two local players | F4 New game with names + 2 Players mode | Must |
| Mode: computer opponent making legal moves | F5 Vs Computer mode (random empty square) | Must |
| Restart without deleting past results | F6 New game button (history is kept) | Must |
| Record of completed games: names, mode, result, move history | F7 History of completed games | Must |
| Filter results by player or mode | F8 History filter | Must |
| Review a game's moves | F9 Review a past game | Must |
| Calculated W/D/L totals, each game counted once | F10 Totals | Must |
| Reject bad input with clear messages | F11 Validation messages | Must |
| Save & reopen the unfinished game (everything needed for the next move) | F12 Auto-save current game | Must |
| Save & reopen past results | F13 Save/load history | Must |
| Data in classes/objects and `ArrayList`s | F1, F7 (moves and history are `ArrayList`s) | Must |
| Keep data consistent when things change | F6, F10, F12 (completed games recorded once; abandoned games not recorded) | Must |
| Sample data so the instructor can test | F14 `data/history.txt` sample file | Must |

## Rules I decided
- **Board:** 9 squares, numbered 1–9 left to right, top to bottom (D7).
- **Turns:** X always goes first, then turns alternate (D3).
- **Vs Computer:** the human is X and the computer is O. The computer picks a random empty square right after the human moves (D1, D3).
- **Win:** three of the same mark in any row, column, or diagonal (8 lines). **Draw:** all 9 squares filled with no win.
- **Names:** required and not blank. In 2 Players mode the two names must be different. In Vs Computer mode, O's name is "Computer" (D4).
- **Illegal moves:** clicking a taken square shows "That square is already taken." Clicking after the game ends shows "Game over: click New game to play again." The board does not change (Q8).
- **Completed game:** a game that ends in a win or a draw. It's added to the history exactly once, when it ends.
- **New game mid-game:** the unfinished game is discarded and not recorded (D6).
- **Move history:** square numbers in order, e.g. `5,1,9,3,7`. Odd-numbered moves are X's (D7).
- **Filter:** the player name must match X or O, ignoring upper/lower case, and must be the whole name. A blank name means any player. Mode is All / 2 Players / Vs Computer (D9).
- **Totals:** with a player filter, show that player's wins, draws, and losses. With no player filter, show X wins / O wins / draws for the games listed (D5).
- **Saving:** the current game auto-saves after every move to `data/current-game.txt`. It resumes on startup and is cleared when the game ends. History is saved to `data/history.txt` (D6). Files are plain text, one record per line, with fields separated by `|`.
- **Missing or empty files:** if a file is missing, start fresh (an empty history or a new game) instead of crashing.

## Features by priority
### Must (needed for requirements)
- [x] F1 Board & turns: place X/O on an empty square, then switch turns
- [x] F2 Win (rows, columns, diagonals) & draw detection
- [x] F3 Game window: 3×3 buttons + status line ("Isa's turn (X)", "Isa wins!", "Draw")
- [x] F4 New game dialog: choose the mode and enter names
- [x] F5 Vs Computer: the computer plays a random empty square
- [x] F6 New game button that keeps the history
- [x] F7 History: each completed game is recorded with names, mode, result, and moves
- [x] F8 History window filter by player name and mode
- [x] F9 Review button: players, mode, result, numbered move list, final board as text
- [x] F10 W/D/L totals for the filtered list
- [x] F11 Clear error messages (blank/duplicate names, taken square, game over)
- [x] F12 Auto-save and resume of the current game
- [x] F13 Save/load history
- [x] F14 Sample `data/history.txt` with about 6 games (both modes, a few players, including a draw)
### Should (makes it good)
- [x] Clear confirmation before New game throws away an unfinished game ("Discard this game?")
- [x] Skip unreadable lines in a save file instead of crashing (built in F12/F13, tested by `missingOrBrokenFileLoadsAsNoGame` and `missingHistoryIsEmptyAndBadOrUnfinishedLinesAreSkipped`)
### Could (stretch)
- [ ] Highlight the winning row in color (D2). Only add this after Dec 7 if everything else works.

## Build order
Models and rules first (tested), then the Swing UI, then save/load, then polish.
⚠️ Started late: the plan, design, and prototype were due Nov 30. Doing them first on Dec 4, kept short.

| When | Build | Done? |
|---|---|---|
| Fri Dec 4 | Plan (this file) → `/class-design` → `/ui-prototype` (late deliverable, keep it quick) | ☐ |
| Sat Dec 5 | Model + tests: F1 board & turns, F2 win/draw, F11 move validation, F5 random computer move | ☐ |
| Sat Dec 5 – Sun Dec 6 | Swing: F3 game window, F4 new-game dialog, F6 New game, F5 computer mode wired | ☐ |
| Sun Dec 6 | F7 history recorded on game end → F8 filter, F10 totals, F9 review in a History window | ☐ |
| Mon Dec 7 | F12 auto-save/resume, F13 save/load history (round-trip tests), F14 sample data. **Feature freeze** | ☐ |
| Tue Dec 8 | Bug fixes, test from a fresh download, `/final-writeup` (concept map + write-up) | ☐ |
| Wed Dec 9 (before class) | `/demo-prep`: slides, demo practice, final `/checkpoint` + `final` tag | ☐ |

## Risks
| Risk | What I'll do about it |
|---|---|
| Very little time (started late, due Dec 9) | Only Must features until Dec 7. Stretch goal only if everything works. `/checkpoint` after every feature. |
| Can't explain the code in Q&A | Run `/explain-it` after each feature. Keep classes small, without code that's too clever. |
| Save/load bugs (file I/O is new) | Keep the formats simple (`|`-separated). Write round-trip tests. Handle a missing file. |
| Same game counted twice in the history | Record a game only at the moment it ends, and test it. |
| Doesn't compile from a fresh download | Clone into a new folder on Dec 8 and run `bash run.sh`. |
| Running out of Claude usage | One feature per chat, then `/checkpoint` + `/clear`. |

## Manual test checklist
| # | Do this | Expect this | Pass? |
|---|---|---|---|
| 1 | New game, 2 Players, names Isa / Sam. Click squares 1, 4, 2, 5, 3 | X marks the top row. Status: "Isa wins!" | ✅ |
| 2 | 2 Players: play 1, 2, 3, 5, 4, 6, 8, 7, 9 | Board is full, status: "Draw" | ✅ |
| 3 | Play 1, 2, 5, 3, 9 (diagonal); in a new game, play 1, 2, 4, 3, 7 (column) | Both are detected as X wins | ☐ |
| 4 | Click a square that already has a mark | "That square is already taken." Board unchanged, same player's turn | ✅ |
| 5 | After a win, click an empty square | "Game over: click New game to play again." | ✅ |
| 6 | New game with a blank name, or both names "Isa" | A clear error message. The game does not start | ✅ |
| 7 | New game, Vs Computer, name Isa. Click any square | The computer (O) places a mark on an empty square right away | ✅ |
| 8 | Finish a game, click New game, open History | The finished game is still listed, once | ☐ |
| 9 | Open History, filter player "isa" | Only games where Isa was X or O, with Isa's W/D/L totals | ☐ |
| 10 | Filter mode "Vs Computer", player blank | Only computer games, with X wins / O wins / draws | ☐ |
| 11 | Select a game → Review | Names, mode, result, numbered move list, final board | ☐ |
| 12 | Start a game, make 2 moves, close the app, run it again | Same board, same names, same player's turn | ☐ |
| 13 | Finish a game, close the app, reopen, open History | The game is in the history. A new, empty game starts | ☑ |
| 14 | Fresh download, run `bash run.sh`, open History | The sample games from `data/history.txt` appear | ☐ |
| 15 | Mid-game, click New game and start another | The abandoned game is not in the history, and totals don't change | ☑ |
