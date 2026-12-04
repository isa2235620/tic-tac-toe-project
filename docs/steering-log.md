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
