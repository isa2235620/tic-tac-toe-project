# Steering Log
<!-- How YOU directed Claude. /checkpoint drafts an entry at the end of each task and asks you to correct it.
Be honest and specific. The best entries show a moment you changed Claude's direction.
You'll use these in your write-up and slides. Template:

## <date> — <task>
- **Goal:**
- **What I asked for:**
- **How I steered / corrected Claude:** (rejected an idea, caught a bug, asked for simpler code, gave an example...)
- **What I learned:**
- **Next:**
-->

## 2026-12-04 — Proposal
- **Goal:** Choose a project and write docs/01-proposal.md.
- **What I asked for:** Arcade (Tic-tac-toe), kept as simple as possible while meeting all official requirements.
- **How I steered / corrected Claude:** Claude recommended Coffee Shop or Sports League because of the
  deadline. I chose Tic-tac-toe instead. Claude suggested a light theme, and I chose classic X and O with no theme.
  I told Claude to put the official requirements first, keep the code beginner-friendly and easy to
  explain, and add the stretch goal (highlighting the winning row) only if time allows.
- **What I learned:** Both game modes are required, and the computer can randomly select an empty
  square instead of using a complicated strategy.
- **Next:** /project-plan

## 2026-12-04 — Project plan
- **Goal:** Write docs/02-project-plan.md, with every official requirement mapped to a feature.
- **What I asked for:** A plan that includes every official requirement, keeps the code
  beginner-friendly and easy to explain, keeps move history and review simple, makes
  filtering accurate, and gives clear error messages for invalid moves.
- **How I steered / corrected Claude:** I answered 8 rule questions in two rounds and chose
  Claude's recommended option each time because they kept the game simple while meeting the
  requirements: X always goes first (I am X vs the computer), names are required and different,
  W/D/L totals are shown per filtered player, the unfinished game auto-saves after every move,
  squares are numbered 1–9, review is a text summary (not a replay), the player filter uses
  whole names and ignores case, and invalid clicks show a clear message.
- **What I learned:** A game is added to the history only when it ends, so unfinished games
  don't count toward totals and each completed game is recorded exactly once.
- **Next:** /class-design, then /ui-prototype (both late; due Nov 30).

## 2026-12-04 — Class design
- **Goal:** Write docs/03-class-design.md (classes, fields, methods, where the rules live, save format).
- **What I asked for:** A beginner-friendly design that matches the project plan.
- **How I steered / corrected Claude:** I answered 4 design questions and chose Claude's recommendation
  each time, because it avoids unnecessary classes, prevents duplicate information, simplifies testing,
  and keeps error handling easy to understand: one Game class for current and past games, save only
  mode/names/moves and rebuild the rest, the UI calls save (not GameManager), and errors come back
  as a String message. I reviewed and approved three extra name rules Claude added (trim names,
  compare ignoring case, can't be named "Computer").
- **What I learned:** I explained GameManager in my own words. Claude clarified that Game.makeMove
  is what checks a move, and that a game is recorded only once because makeMove rejects any
  move after the game is over ("Game over"), so playMove never reaches the recording step again.
- **Next:** /ui-prototype (late; due Nov 30).

## 2026-12-04 — UI prototype
- **Goal:** Build a clickable HTML prototype, test it against the manual checklist, and fill in
  docs/04-ui-prototype.md.
- **What I asked for:** A prototype of all the screens so I could check the app before writing Swing code.
- **How I steered / corrected Claude:** I accepted Claude's 3 suggestions (red errors inside the
  New game dialog and pop-ups for move errors, the exact wording of the name errors, and the New game
  dialog opening on startup) because they make the game easy to navigate and help players understand
  and fix their mistakes. After my first round of testing, I asked Claude which checklist tests I
  still hadn't done. Then I finished them: all passed except #14, which needs the real Java app.
  I found no missing features or confusing parts, so no fixes were needed.
- **What I learned:** I learned that testing a prototype before writing the actual code helps make
  sure the features work correctly and allows me to identify potential problems early.
- **Next:** /build-feature (start with the Game model and its tests).

## 2026-12-04 — F1 + F2: Game model (board, turns, win/draw)
- **Goal:** Build the Game class: place X/O, alternate turns, detect wins (rows, columns,
  diagonals) and draws, with 3 JUnit tests.
- **What I asked for:** Build F1 and F2 together, run the tests to verify they work.
- **How I steered / corrected Claude:** Claude suggested combining F1 + F2 because both live in
  Game; I agreed. Claude asked whether to include the move error messages (taken square,
  1–9, game over) now; I said yes because they were already in the class design.
- **What I learned:** I learned how the number of moves determines whose turn it is and why
  invalid moves must be rejected before they are added to the list.
- **Next:** /build-feature F5 (computer's random move in GameManager).

## 2026-12-05 — F5: Vs Computer (model part)
- **Goal:** Make the computer (O) play a random empty square right after the human in Vs Computer
  mode, with tests. The UI wiring waits for the game window (F3/F4).
- **What I asked for:** Build F5 and run the tests to verify everything works.
- **How I steered / corrected Claude:** I approved Claude's plan: build only the model part now,
  since there's no game window yet, and leave name checks (F11) and history (F7) for their own
  features. I confirmed the two rules I wanted: the computer picks a random empty square, and it
  does not move after an invalid move or after the game is over.
- **What I learned:** I learned how the computer randomly selects an empty space and why it is
  important to check whether the game is over before allowing the computer to make a move. I also
  learned how to test random behavior by checking that the computer follows the game rules instead
  of expecting it to choose a specific square.
- **Next:** /build-feature F3 (game window), then wire in F5 and run manual test 7.

## 2026-12-05 — F3: Game window
- **Goal:** Build the Swing game window: 3×3 square buttons, status line, and New game / History
  buttons, matching the UI prototype.
- **What I asked for:** Build F3 so it follows the prototype, and run the tests to verify it works.
- **How I steered / corrected Claude:** I agreed to Claude's plan to start a temporary
  "Player 1" / "Player 2" game until the New game dialog (F4) exists, and to grey out the New game
  and History buttons until F4 and F8. I asked that the window follow our UI prototype. I
  ran the app myself and confirmed manual tests 1, 2, 4 and 5 passed before letting Claude tick F3.
- **What I learned:** Array indexes start at 0 but the game's squares are numbered 1–9, so each
  button uses square = i + 1; using i would break the top-left square and shift every move by one.
- **Next:** /build-feature F4 (New game dialog), then wire in Vs Computer (F5, manual test 7).

## 2026-12-06 — F4: New game dialog (+ F5 wired in)
- **Goal:** Build the New game dialog (mode + names), with name checks in GameManager, and
  wire Vs Computer mode into the game window.
- **What I asked for:** Build F4 with the "Discard this game?" confirmation, reject blank and
  duplicate player names, and automatically set O's name to "Computer" in Vs Computer mode.
- **How I steered / corrected Claude:** I asked for those three rules to be included in F4. I ran
  the app myself and confirmed manual tests 6 and 7 passed before F4 and F5 were ticked.
- **What I learned:** I learned why the computer's name must be assigned before checking for
  duplicate names.
- **Next:** /build-feature F6 (New game keeps the history).

## 2026-12-06 — F6: New game keeps the history
- **Goal:** Make sure starting a new game never changes the history and never records an
  unfinished game.
- **What I asked for:** Build F6.
- **How I steered / corrected Claude:** Claude pointed out that F6's behavior was already built in
  F4/F5 and offered two choices: add one test now, or fold F6 into F7. I chose to add the test now
  so the rule is protected before F7 changes playMove. No app code changed.
- **What I learned:** startNewGame only points currentGame at a new Game, so the unfinished game is
  simply dropped; only history.add(...) can change the history. F7 must add a game only when that
  move just ended it (including the computer's move), so it is recorded exactly once.
- **Next:** /build-feature F7 (record completed games in the history).

## 2026-12-06 — F7: Record completed games in the history
- **Goal:** Add each finished game (win or draw, either mode) to the history exactly once.
- **What I asked for:** Build F7. I approved Claude's plan (one change in GameManager.playMove,
  3 tests) with "go".
- **How I steered / corrected Claude:** I approved the plan as proposed; no corrections this time.
  I ran the app myself and played both modes (2 Players and Vs Computer) to confirm they still work.
- **What I learned:** A game is recorded only by the move that ends it. Clicks after that are
  rejected by makeMove, so playMove returns early before history.add, which prevents duplicates.
- **Next:** /build-feature F8 (History window with player and mode filter).

## 2026-12-06 — F8: History window with player and mode filter
- **Goal:** Let the player open History and filter completed games by player name and mode.
- **What I asked for:** Build F8. Claude asked whether the list should update as I type or only
  when I click a Filter button; I chose "update as you type" so it matches the prototype.
- **How I steered / corrected Claude:** I made the live-filter vs. Filter-button decision (D15).
  I manually tested the History window and confirmed both the player and mode filters work.
- **What I learned:** In filterHistory, a blank player box makes playerOk true so every game
  matches; without that check no games would show, because names can never be blank (checkNames).
- **Next:** /build-feature F9 (Review a past game) or F10 (W/D/L totals).

## 2026-12-07 — F9: Review a past game
- **Goal:** Select a game in History and click Review to see the players, mode, result,
  numbered move list and final board as text (D8).
- **What I asked for:** Build F9. I approved Claude's plan, including moving resultText into
  Game as getResultText() so the "Isa wins"/"Draw" rule lives in one place, with "go".
- **How I steered / corrected Claude:** I approved the plan as proposed; no corrections this time.
  I manually tested Review (no selection, selected game, and with a filter on) and confirmed it works.
- **What I learned:** HistoryWindow keeps shownGames in the same order as the table rows, so
  shownGames.get(selectedRow) is the game the user picked even when a filter is on. The full
  history list could show the wrong game.
- **Next:** /build-feature F10 (W/D/L totals for the filtered list).

## 2026-12-07 — F10: W/D/L totals for the filtered list
- **Goal:** Show win/draw/loss totals under the History table for the games currently listed (D5).
- **What I asked for:** Build F10. Claude asked whether the totals line should show the player
  name as I typed it or as it was saved; I chose "as typed" to match the prototype, then said "go".
- **How I steered / corrected Claude:** I decided the as-typed name display. I manually tested
  the totals and confirmed they update correctly when filtering by player name and by mode.
- **What I learned:** In getTotalsText, the final else can count every non-draw, non-win game as
  a loss because the list was already filtered to games the player was in. The method trusts its
  caller to pass the filtered list.
- **Next:** /build-feature F11 (clear error messages).

## 2026-12-07 — F11: Clear error messages
- **Goal:** Make sure every bad input shows a clear message: blank/duplicate names, "|" in a name,
  taken square, and clicking after the game is over.
- **What I asked for:** Build F11. Claude found the messages were already built during F1/F4/F7 and
  proposed only adding the two missing tests. I said "go", told it to keep the existing messages
  unchanged, and to make sure any temporary changes were restored.
- **How I steered / corrected Claude:** I limited the change to tests only and required the temporary
  "break the code to see the tests fail" step to be undone (Claude restored from backups; src/ matched
  the last commit). I manually tested all five error messages in the app. I also answered Claude's quiz
  correctly even though its question named the wrong check (the "|" check instead of the game-over check).
- **What I learned:** GameManager.playMove treats "" from makeMove as a successful move. Without the
  game-over message, clicking after a win recorded the same game in the history twice, so that check
  protects the history and isn't only a friendly message.
- **Next:** /build-feature F12 (auto-save and resume the current game).

## 2026-12-07 — F12: Auto-save and resume the current game
- **Goal:** Save the unfinished game to data/current-game.txt and bring it back when the app reopens (D6).
- **What I asked for:** Build F12. Claude proposed GameFileStore (current game only; history waits for F13),
  wiring in GameWindow/Main, 3 tests, and ignoring data/current-game.txt in Git. Claude asked whether to
  save right after starting a new game; I said yes, and to save after every successful move.
- **How I steered / corrected Claude:** I chose save-on-new-game and save-after-successful-moves, and
  required that the board, player names, mode and whose turn it is all come back on reopen. I manually
  tested resuming a game in progress, resuming a new game with no moves, and a finished game not resuming;
  all three worked.
- **What I learned:** Saving only the moves and replaying them through makeMove rebuilds the board and
  whose turn it is, so they always match the moves (D11). Replaying also reuses the tested rules and
  rejects a broken file.
- **Next:** /build-feature F13 (save/load history).

## 2026-12-07 — F13: Save/load history
- **Goal:** Save completed games to data/history.txt and load them back on startup, so History
  survives closing the app.
- **What I asked for:** Build F13. Claude proposed saveHistory/loadHistory in GameFileStore (reusing
  the F12 line format), saving the history when a game ends, loading it in Main, and 2 tests. I said
  "go" and required that only completed games go into the history and that past games, results and
  their order are the same after closing and reopening.
- **How I steered / corrected Claude:** I set the "completed games only" and "keep the order and results"
  rules (loadHistory skips any line that isn't a finished game). I manually tested four scenarios:
  a win, a draw, restarting to see both in History in order, and an abandoned game not appearing after
  a restart. All worked.
- **What I learned:** In `game != null && game.isOver()`, the null check stops a broken line from
  causing a NullPointerException. Because && short-circuits, the order of the two checks matters.
- **Next:** /build-feature F14 (sample data/history.txt).

## 2026-12-07 — F14: Sample history data
- **Goal:** Ship a sample data/history.txt so the instructor can open History and see real data right away.
- **What I asked for:** Build F14. Claude proposed 6 hand-checked games and 1 test that loads the real
  file. Claude asked how to stop my own games from piling up in the sample; I chose option A (restore it
  with `git checkout data/history.txt` before committing). I required that all six games are valid, cover
  both modes, show the correct results in History, that all tests pass, and a reminder to restore the file.
- **How I steered / corrected Claude:** I chose the restore-by-hand approach (recorded as D16) and set the
  checks above. I manually tested History: all six games showed correct results, and filtering by Isa
  showed 3 games with 2 wins, 0 draws, 1 loss.
- **What I learned:** The result isn't saved. fromLine() replays the saved moves through Game, and the
  game logic decides the win or draw, so the file can never disagree with the moves.
- **Next:** All Must features (F1–F14) are done; feature freeze. Next: /final-writeup.

## 2026-12-07 — Final write-up (Part 1 concept map + Part 2 draft)
- **Goal:** Fill in docs/concept-map.md and draft the factual parts of docs/final-writeup.md and README.md.
- **What I asked for:** Run /final-writeup. Claude filled the concept map with 1–2 code examples per
  CSC110 concept (marking do-while, break, casting and 2D arrays as "Not used" with a reason) and asked
  me to pick my top 3.
- **How I steered / corrected Claude:** I chose my top 3 concepts (if/else validation, for-each
  filtering, encapsulation) and wrote why each matters in my own words; Claude used them unchanged.
  The reflection sections (8–10) are left for me to write myself.
- **What I learned:** My code doesn't use some CSC110 concepts (do-while, break, 2D arrays), and I can
  explain why: early returns replace break, and a 1D board numbered 1–9 matches the save file.
- **Next:** Write sections 8–10, add the README screenshot, re-run and tick manual tests 3, 8–12, 14;
  then /checkpoint with tag `final` and /demo-prep.

## 2026-12-07 — Final write-up (Part 3: reflections, screenshot, final manual tests)
- **Goal:** Write sections 8–10 of docs/final-writeup.md, take the README screenshot, and finish
  the remaining manual tests (3, 8–12, 14).
- **What I asked for:** I asked Claude to review my steering log and guide me through sections 8–10
  one at a time while I wrote my own answers. Then I asked it to launch the app so I could take
  the screenshot and run the tests.
- **How I steered / corrected Claude:** I wrote all three reflection sections myself. Claude only
  fixed spelling and one word choice ("appearing" → "appealing"). I kept my own wording instead of
  using Claude's optional suggestions. I ran manual tests 3, 8–12 and 14 myself (all passed), took
  the screenshot, and restored data/history.txt with git checkout. I also asked Claude to make sure
  the unfinished Test 12 game would not be part of the submission.
- **What I learned:** The unfinished game is saved in data/current-game.txt, which .gitignore leaves
  out of Git, so only the sample history.txt is submitted. Test 14 had to come before playing,
  because finished games are added to history.txt.
- **Next:** /demo-prep.
