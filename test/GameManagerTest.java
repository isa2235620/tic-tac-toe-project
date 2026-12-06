import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

// Tests the app-wide rules in GameManager: the computer's move in Vs Computer mode.
public class GameManagerTest {

    // Makes a Vs Computer game that already has these moves, then a manager that resumes it.
    private GameManager managerWithSavedGame(int[] squares) {
        Game saved = new Game(Game.VS_COMPUTER, "Isa", Game.COMPUTER_NAME);
        for (int square : squares) {
            saved.makeMove(square);
        }
        return new GameManager(new ArrayList<Game>(), saved);
    }

    @Test
    void computerPlaysAnEmptySquareRightAfterHuman() {
        GameManager manager = new GameManager(new ArrayList<Game>(), null);
        manager.startNewGame(Game.VS_COMPUTER, "Isa", "Sam");
        Game game = manager.getCurrentGame();
        assertEquals(Game.COMPUTER_NAME, game.getOName());

        assertEquals("", manager.playMove(5));
        assertEquals(2, game.getMoves().size());
        int computerSquare = game.getMoves().get(1);
        assertNotEquals(5, computerSquare);
        assertEquals("O", game.getMarkAt(computerSquare));
        assertEquals("X", game.getCurrentMark());
    }

    @Test
    void computerDoesNotMoveAfterInvalidMove() {
        GameManager manager = managerWithSavedGame(new int[] {5, 1});
        assertEquals("That square is already taken.", manager.playMove(5));
        assertEquals(2, manager.getCurrentGame().getMoves().size());
    }

    @Test
    void computerDoesNotMoveWhenHumanEndsTheGame() {
        // X has 1 and 2, O has 4 and 5. X plays 3 to win the top row.
        GameManager manager = managerWithSavedGame(new int[] {1, 4, 2, 5});
        assertEquals("", manager.playMove(3));
        Game game = manager.getCurrentGame();
        assertEquals(Game.X_WINS, game.getResult());
        assertEquals(5, game.getMoves().size());
    }
}
