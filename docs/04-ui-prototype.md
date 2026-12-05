# UI Prototype

**Open the prototype:** `docs/prototype/index.html` (double-click it, or `start docs\prototype\index.html`).
It is a throwaway HTML draft of the Swing app. The real UI will be built in Java from it.

## Screens
| Screen | What's on it | Requirements |
|---|---|---|
| Game window (`GameWindow`) | 3×3 board of square buttons, status line ("Isa's turn (X)", "Isa wins!", "Draw"), **New game** and **History** buttons | F1, F2, F3, F5, F6, F11, F12 |
| New game dialog (`NewGameDialog`) | Mode choice (2 Players / Vs Computer), X name, O name (locked to "Computer" in Vs Computer), **Start** / **Cancel**, red error line | F4, F11 |
| "Discard this game?" pop-up | **Yes** / **No**, shown when New game is clicked during an unfinished game | Should: confirm before discarding (D6) |
| History window (`HistoryWindow`) | Player box, mode drop-down (All / 2 Players / Vs Computer), table of games (X, O, mode, result, moves), totals line, **Review** button | F7, F8, F10, F13, F14 |
| Review pop-up | Players, mode, result, numbered move list, final board as 3 text rows | F9 (D8) |

## Navigation flow
- Start (no saved game) → **New game dialog** → [Start] → Game window
- Start (saved game) → Game window with the saved board resumed
- Game window → click a square → board + status update (in Vs Computer the computer answers right away)
- Game window → [New game] → (if unfinished) "Discard this game?" → [Yes] → New game dialog
- Game window → [History] → History window → type a player / pick a mode → list + totals update
- History window → select a game → [Review] → Review pop-up → [OK]

## Errors and messages
New game errors appear **in red inside the New game dialog**, which stays open until the names are OK.
All other messages appear in a **pop-up message box** (Swing's `JOptionPane`).

| When | Message | Where |
|---|---|---|
| A name is blank | "Please enter a name for each player." | New game dialog |
| A name contains `\|` | "Names can't contain the \| character." | New game dialog |
| Both names the same (ignoring case) | "The two players need different names." | New game dialog |
| Clicking a taken square | "That square is already taken." | Pop-up |
| Clicking after the game ended | "Game over: click New game to play again." | Pop-up |
| New game during an unfinished game | "Discard this game?" (Yes / No) | Pop-up |
| Review with no game selected | "Select a game in the list first." | Pop-up |

## Screenshots
<!-- Save screenshots in docs/images/ with these names (Win+Shift+S, then paste into Paint and save as PNG). -->
![Game window](images/prototype-game.png)
![History window](images/prototype-history.png)

## What I found clicking through
- I ran every test on my manual test checklist in the prototype. All of them passed except #14 (fresh download + `bash run.sh`), which needs the real Java app. I'll do that on Dec 8.
- I did not find any missing features, confusing parts, or unexpected behavior.
- What changed: before building, I chose where errors appear (red text in the New game dialog, pop-ups for everything else) and the exact wording of the name errors. These are recorded in D14 and in `docs/03-class-design.md`. No features were added or removed.
