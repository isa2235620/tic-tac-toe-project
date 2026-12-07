import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

// Tests the rules of a single game: turns, illegal moves, and win/draw detection.
public class GameTest {

    // Plays each square in order. Used to set up a board quickly.
    private Game play(int[] squares) {
        Game game = new Game(Game.TWO_PLAYERS, "Isa", "Sam");
        for (int square : squares) {
            game.makeMove(square);
        }
        return game;
    }

    @Test
    void turnsAlternateStartingWithX() {
        Game game = new Game(Game.TWO_PLAYERS, "Isa", "Sam");
        assertEquals("X", game.getCurrentMark());
        assertEquals("", game.makeMove(5));
        assertEquals("X", game.getMarkAt(5));
        assertEquals("O", game.getCurrentMark());
        assertEquals("Sam", game.getCurrentPlayerName());
        game.makeMove(1);
        assertEquals("O", game.getMarkAt(1));
        assertEquals("Isa's turn (X)", game.getStatusText());
    }

    @Test
    void rejectsTakenSquareAndKeepsSameTurn() {
        Game game = play(new int[] {5});
        assertEquals("That square is already taken.", game.makeMove(5));
        assertEquals("Pick a square from 1 to 9.", game.makeMove(10));
        assertEquals("O", game.getCurrentMark());
        assertEquals("5", game.getMovesText());
    }

    @Test
    void rejectsMoveAfterGameOverAndKeepsBoard() {
        Game game = play(new int[] {1, 4, 2, 5, 3}); // X wins on the top row
        assertEquals("Game over: click New game to play again.", game.makeMove(9));
        assertEquals("", game.getMarkAt(9));
        assertEquals("1,4,2,5,3", game.getMovesText());
    }

    @Test
    void detectsRowColumnDiagonalWinsAndDraw() {
        Game row = play(new int[] {1, 4, 2, 5, 3});
        assertEquals(Game.X_WINS, row.getResult());
        assertEquals("Isa wins!", row.getStatusText());
        assertEquals("Game over: click New game to play again.", row.makeMove(9));

        assertEquals(Game.X_WINS, play(new int[] {1, 2, 4, 3, 7}).getResult());
        assertEquals(Game.X_WINS, play(new int[] {1, 2, 5, 3, 9}).getResult());
        assertEquals(Game.O_WINS, play(new int[] {1, 3, 2, 5, 9, 7}).getResult());

        Game draw = play(new int[] {1, 2, 3, 5, 4, 6, 8, 7, 9});
        assertEquals(Game.DRAW, draw.getResult());
        assertEquals("Draw", draw.getStatusText());
    }

    @Test
    void reviewTextListsPlayersMovesAndFinalBoard() {
        Game game = play(new int[] {1, 4, 2, 5, 3});
        String expected = "Isa (X) vs Sam (O)\n"
                + "Mode: 2 Players\n"
                + "Result: Isa wins\n"
                + "\n"
                + "Moves:\n"
                + "1. X -> square 1\n"
                + "2. O -> square 4\n"
                + "3. X -> square 2\n"
                + "4. O -> square 5\n"
                + "5. X -> square 3\n"
                + "\n"
                + "Final board:\n"
                + "X | X | X\n"
                + "O | O | .\n"
                + ". | . | .";
        assertEquals(expected, game.getReviewText());
    }
}
