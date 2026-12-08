# Demo Script
About 3 minutes live (slides + demo together must fit in about 5 minutes). Hits every major requirement,
two error cases, and save → close → reopen.

**Reset before demo** (Git Bash, in the project folder). Do this every time you rehearse, too:
```
git checkout data/history.txt      # back to the 6 sample games
rm -f data/current-game.txt        # no unfinished game, so the New game dialog opens on startup
bash run.sh
```
**Reset after demo:** run `git checkout data/history.txt` again so the extra games aren't committed (D16).

| # | Click / do | Say (one sentence) | Requirement shown |
|---|---|---|---|
| 1 | App opens with the New game dialog. Pick **2 Players**, type `Isa` and `isa`, click Start | "Names must be different, even with different capitals, so it shows a red message and doesn't start." | Bad input rejected (error case 1) |
| 2 | Change O's name to `Sam`, click Start | "Now it starts, and the status line says it's Isa's turn as X." | Two local players, visible state |
| 3 | Click square **1** (top-left), then click square **1** again | "Sam tried a taken square, so it's rejected, and it's still Sam's turn." | Legal moves, alternating turns (error case 2) |
| 4 | Click **4, 2, 5, 3** | "Isa gets three in a row across the top; the game checks all 8 lines after every move." | Win detection |
| 5 | Click any empty square | "The game is over, so no more moves are allowed. This also stops the game being recorded twice." | Game-over rule |
| 6 | Click **History** | "Every finished game is saved with names, mode, result and moves; my new game is at the bottom." | Record of completed games |
| 7 | Type `isa` in the player box | "The list filters as I type, ignoring case, and the totals update: 4 games, 3 wins, 0 draws, 1 loss." | Filter by player, W/D/L totals |
| 8 | Clear the player box, set mode to **Vs Computer** | "Now only computer games, and the totals show X wins, O wins and draws." | Filter by mode |
| 9 | Set mode back to All. Select the **Sam vs Lee** draw, click **Review** | "Review shows the players, the result, each move in order, and the final board." | Review a game's moves |
| 10 | Close History. Click **New game**, pick **Vs Computer**, name `Isa`, Start | "Starting a new game never deletes the history." | Restart keeps past results, mode 2 |
| 11 | Click square **5**, then one more empty square | "The computer answers right away by picking a random empty square." | Computer makes legal moves |
| 12 | **Close the app** (X button). Run `bash run.sh` again | "The game saves after every move, so when I reopen…" | Save & close |
| 13 | Point at the board, then click **History** | "…the same board and turn come back, and my Isa-vs-Sam win is still in History." | Reopen: current game + history persist |

**Expected numbers** (only true if you reset first): after step 4, filtering `isa` shows **4 games: 3 wins,
0 draws, 1 loss** (the sample has 2 wins, 1 loss for Isa, plus your new win).

## Backup plan
- **Slides 3 and 6 carry screenshots** of the game window, History with a filter, and a Review box. If the app
  won't start or freezes, say "here's what it looks like" and talk over the screenshots.
- **Wrong totals or extra games in History?** You forgot the reset. Say "this file has games from my testing"
  and carry on: the filter and totals still work.
- **App won't launch?** Check you're in the project folder and ran `bash run.sh` (or double-click `run.bat`).
- **Running long?** Skip step 8 and step 9. Never skip steps 1, 3 (error cases) or 12–13 (persistence).
