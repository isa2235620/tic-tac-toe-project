# Tic-Tac-Toe

A Java Swing tic-tac-toe game for two players or one player vs the computer, with a saved game history you can filter, total and review.

![Screenshot](docs/images/screenshot.png)

## How to run
Requires Java 21 or newer. No other installs needed.
- **Windows:** double-click `run.bat`
- **Mac / Linux:** `bash run.sh`
- **Tests:** `test.bat` or `bash test.sh` (27 JUnit tests)

Sample data: `data/history.txt` has 6 finished games. Click **History** to see them right away.

## Features
- **Two modes:** 2 Players on one computer, or Vs Computer (the computer plays a random empty square)
- **Correct rules:** alternating turns, wins on rows, columns and diagonals, and draws
- **Clear error messages** for taken squares, moves after the game is over, and blank, duplicate or invalid names
- **New game** any time without losing past results (it asks before throwing away an unfinished game)
- **History** of every finished game: players, mode, result and moves
- **Filter** the history by player name and/or mode, as you type
- **Win/draw/loss totals** for the games currently listed
- **Review** any past game: numbered move list and final board
- **Auto-save:** close the app mid-game and it resumes exactly where you left off

## Project documents
- [Proposal](docs/01-proposal.md) · [Plan](docs/02-project-plan.md) · [Class design](docs/03-class-design.md) · [UI prototype](docs/04-ui-prototype.md)
- [Final write-up](docs/final-writeup.md) · [Concept map](docs/concept-map.md) · [Steering log](docs/steering-log.md) · [Decisions](docs/decisions.md)

Built for CSC110 with Claude Code as a pair programmer.
