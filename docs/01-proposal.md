# Project Proposal

**Name:** Isabelle Garcia
**Project:** Arcade Game (Tic-tac-toe)
**App name:** Tic-Tac-Toe
**Repo link:** https://github.com/isa2235620/tic-tac-toe-project

## My idea in two sentences
Tic-Tac-Toe is a desktop game where two people play on the same computer or one person plays against
the computer. It keeps a history of finished games with totals, and it can save an unfinished game so
you can close the app and pick up right where you left off.

## My twist / theme
Classic X and O. I want to keep the project as simple as possible while meeting all of the official
requirements. My focus is code that is beginner-friendly and easy to understand and explain during my
presentation.

## Requirements checklist
- [ ] Correct rules and visible game state: legal moves only, alternating turns
- [ ] Detect wins on rows, columns, and diagonals, and detect draws
- [ ] Mode 1: two local players
- [ ] Mode 2: computer opponent that makes legal moves (picks a random empty square)
- [ ] Restart / play again without deleting past results
- [ ] Record of completed games: player names, mode, result, and move history
- [ ] Filter past results by player or by mode
- [ ] Review a past game's moves
- [ ] Calculated win/draw/loss totals, counting each completed game only once
- [ ] Reject bad input with clear messages (e.g. taken square, blank player name)
- [ ] Save and reopen the unfinished game, with everything needed to resume the next move
- [ ] Save and reopen past results
- [ ] Sample data file in `data/` so the instructor can test

## The 60-second demo I imagine
1. Play a quick 2-player game until someone wins.
2. Show that the game now appears in the history.
3. Filter the history by player and show the win/draw/loss totals.
4. Start a game against the computer, make a couple of moves, and close the app mid-game.
5. Reopen the app and show that the game resumes exactly where it stopped.

## One stretch goal (if time allows)
Highlight the winning row in color. The official requirements come first. I'll only add this if
everything else is done and working.

## My biggest worry
Explaining the code in the Q&A, and the deadline. The project is due Dec 9, so I'm keeping it simple
and making sure I understand every class.
