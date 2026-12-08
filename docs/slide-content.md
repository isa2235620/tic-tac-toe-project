# Slide Content (draft from /demo-prep)
Bullets are short on purpose: the slide supports, you do the talking. Build the deck in Google Slides /
PowerPoint / Canva, then export to `docs/slides.pdf` and upload it to Canvas.

## 1. Title
- **Tic-Tac-Toe**
- Two players or vs the computer
- Every game saved and searchable
- Isabelle Garcia · CSC110 Final Project
- **Visual:** `docs/images/screenshot.png`

## 2. The problem & the user
- Friends sharing one computer
- Or one player vs computer
- Who's winning? History remembers
- Close anytime, pick up later
- **Visual:** small icon of two people at one laptop, or none

## 3. Demo roadmap
- Errors: bad names, taken squares
- Win, then History filter + totals
- Review a past game
- Close, reopen: game comes back
- **Visual:** screenshots of History + Review (your backup if the app fails). Then switch to the app.

## 4. Architecture
- **Model:** Game, GameManager (rules, tested)
- **Save/load:** GameFileStore (text files)
- **UI:** GameWindow, NewGameDialog, HistoryWindow
- Sentence: *"Model classes hold data and rules; the UI calls them."*
- **Visual:** the Mermaid diagram from `docs/03-class-design.md`, simplified: just the 7 class names and
  arrows (Main → GameWindow → GameManager → Game; GameWindow → GameFileStore). Drop the field/method lists.
  Paste the Mermaid code into mermaid.live to export a picture.

## 5. A rule I'm proud of: legal moves
- Three checks, in order
- Each returns a clear message
- Only a legal move changes the board
- Game-over check prevents duplicate history
- **Code** (`Game.java` → `makeMove`, highlight the `isOver()` line):
```java
public String makeMove(int square) {
    if (isOver()) {
        return "Game over: click New game to play again.";
    }
    if (square < 1 || square > 9) {
        return "Pick a square from 1 to 9.";
    }
    if (!board[square - 1].equals("")) {
        return "That square is already taken.";
    }
    ... // place the mark, add the move, check for a win
```

## 6. Save & reopen
- One game per line
- `mode | X name | O name | moves`
- Result is NOT saved
- Loading replays moves through makeMove
- **Visual:** 3 lines from `data/history.txt`:
```
2 Players|Isa|Sam|1,4,2,5,3
Vs Computer|Isa|Computer|5,1,9,3,7,2
2 Players|Sam|Lee|1,2,3,5,4,6,8,7,9
```
  Arrow from the first line to "Isa wins (top row)" with the label "rebuilt by replaying moves (D11)".

## 7. CSC110 concepts in my code
| Concept | Where | Why it matters |
|---|---|---|
| ⭐ if/else validation | `Game.makeMove` | Blocks taken, invalid, late moves |
| ⭐ for-each + filtering | `GameManager.filterHistory` | New list; history unchanged |
| ⭐ Encapsulation | `Game` private fields, `getMoves()` copy | Only makeMove changes a game |
- **Visual:** the 3-row table above. Optionally a tiny snippet: `for (Game game : history)`.

## 8. How I steered Claude
- **Chose my own project:** Claude suggested Coffee Shop; I picked Tic-Tac-Toe
- **Tested before "done":** I ran each feature myself before Claude ticked it (F3 onward)
- **Kept code safe:** In F11, made Claude undo its temporary "break the code" test changes
- **Caught a mistake:** Claude's quiz named the wrong check; I answered the right one anyway
- **Visual:** a short quote from `docs/steering-log.md`, e.g. the F11 entry

## 9. What I learned / what's next
- **Programming:** validation keeps data correct
- **AI:** review and test its work
- **Next:** highlight the winning row
- **Next:** computer that blocks wins
- **Visual:** none, or a mock-up of a highlighted winning row

## 10. (optional) Testing
- 27 JUnit tests, all passing
- Model rules + save/load only
- e.g. `rejectsTakenSquareAndKeepsSameTurn`
- e.g. `clickingAfterGameOverDoesNotRecordItAgain`
- Removing the game-over check made that test fail: the game was recorded twice
- **Visual:** screenshot of the `bash test.sh` output showing all tests passing
