import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

// Tests the app-wide rules in GameManager: checking names for a new game,
// the computer's move in Vs Computer mode, New game keeping the history, recording finished games,
// filtering the history, and the win/draw/loss totals.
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

    @Test
    void rejectsBlankName() {
        GameManager manager = new GameManager(new ArrayList<Game>(), null);
        assertEquals("Please enter a name for each player.",
                manager.startNewGame(Game.TWO_PLAYERS, "   ", "Sam"));
    }

    @Test
    void rejectsSameNamesIgnoringCase() {
        GameManager manager = new GameManager(new ArrayList<Game>(), null);
        assertEquals("The two players need different names.",
                manager.startNewGame(Game.TWO_PLAYERS, "Isa", " isa "));
        // In Vs Computer, O is "Computer", so X can't also be called that.
        assertEquals("The two players need different names.",
                manager.startNewGame(Game.VS_COMPUTER, "computer", ""));
    }

    @Test
    void rejectsNameWithBarCharacter() {
        GameManager manager = new GameManager(new ArrayList<Game>(), null);
        // "|" separates the fields in the save file, so a name can't contain it.
        assertEquals("Names can't contain the | character.",
                manager.startNewGame(Game.TWO_PLAYERS, "Isa|Sam", "Lee"));
        assertEquals(null, manager.getCurrentGame());
    }

    @Test
    void newGameKeepsHistoryAndDropsUnfinishedGame() {
        // One finished game already in the history: X wins the top row.
        Game finished = new Game(Game.TWO_PLAYERS, "Isa", "Sam");
        int[] winningMoves = {1, 4, 2, 5, 3};
        for (int square : winningMoves) {
            finished.makeMove(square);
        }
        ArrayList<Game> history = new ArrayList<Game>();
        history.add(finished);
        GameManager manager = new GameManager(history, null);

        manager.startNewGame(Game.TWO_PLAYERS, "Isa", "Sam");
        manager.playMove(5);
        Game unfinished = manager.getCurrentGame();
        assertEquals("", manager.startNewGame(Game.TWO_PLAYERS, "Ana", "Ben"));

        assertEquals(1, manager.getHistory().size());
        assertSame(finished, manager.getHistory().get(0));
        assertNotSame(unfinished, manager.getCurrentGame());
    }

    @Test
    void failedStartKeepsCurrentGame() {
        GameManager manager = managerWithSavedGame(new int[] {5, 1});
        Game before = manager.getCurrentGame();
        manager.startNewGame(Game.TWO_PLAYERS, "", "");
        assertSame(before, manager.getCurrentGame());
    }

    @Test
    void finishedGameIsAddedToHistoryOnce() {
        GameManager manager = new GameManager(new ArrayList<Game>(), null);
        manager.startNewGame(Game.TWO_PLAYERS, "Isa", "Sam");
        int[] squares = {1, 4, 2, 5, 3}; // X wins the top row
        for (int square : squares) {
            manager.playMove(square);
        }
        assertEquals(1, manager.getHistory().size());
        assertSame(manager.getCurrentGame(), manager.getHistory().get(0));
    }

    @Test
    void clickingAfterGameOverDoesNotRecordItAgain() {
        GameManager manager = new GameManager(new ArrayList<Game>(), null);
        manager.startNewGame(Game.TWO_PLAYERS, "Isa", "Sam");
        int[] squares = {1, 4, 2, 5, 3, 9}; // the last click comes after X has won
        for (int square : squares) {
            manager.playMove(square);
        }
        assertEquals(1, manager.getHistory().size());
    }

    @Test
    void vsComputerGameIsRecordedOnceWhoeverEndsIt() {
        GameManager manager = new GameManager(new ArrayList<Game>(), null);
        manager.startNewGame(Game.VS_COMPUTER, "Isa", "");
        Game game = manager.getCurrentGame();
        // The human always plays the first empty square until the game ends (the computer may end it).
        while (!game.isOver()) {
            manager.playMove(game.getEmptySquares().get(0));
        }
        assertEquals(1, manager.getHistory().size());
        assertSame(game, manager.getHistory().get(0));
    }

    // A manager whose history has 3 finished games:
    // Isa (X) vs Sam, Sam (X) vs Isa, both 2 Players, and Lee vs Computer.
    private GameManager managerWithThreeGames() {
        ArrayList<Game> history = new ArrayList<Game>();
        history.add(finishedGame(Game.TWO_PLAYERS, "Isa", "Sam"));
        history.add(finishedGame(Game.TWO_PLAYERS, "Sam", "Isa"));
        history.add(finishedGame(Game.VS_COMPUTER, "Lee", Game.COMPUTER_NAME));
        return new GameManager(history, null);
    }

    // X wins the top row: 1, 4, 2, 5, 3.
    private Game finishedGame(String mode, String xName, String oName) {
        Game game = new Game(mode, xName, oName);
        int[] squares = {1, 4, 2, 5, 3};
        for (int square : squares) {
            game.makeMove(square);
        }
        return game;
    }

    @Test
    void filterByPlayerIgnoresCaseAndMatchesXorO() {
        GameManager manager = managerWithThreeGames();
        ArrayList<Game> games = manager.filterHistory("  isa ", GameManager.ALL_MODES);
        assertEquals(2, games.size());
        assertEquals("Isa", games.get(0).getXName());
        assertEquals("Isa", games.get(1).getOName());
    }

    @Test
    void filterByModeWithBlankPlayerShowsAllGamesOfThatMode() {
        GameManager manager = managerWithThreeGames();
        ArrayList<Game> games = manager.filterHistory("", Game.VS_COMPUTER);
        assertEquals(1, games.size());
        assertEquals("Lee", games.get(0).getXName());
        assertEquals(3, manager.filterHistory("", GameManager.ALL_MODES).size());
    }

    // A 2 Players game that has these moves already played.
    private Game playedGame(String xName, String oName, int[] squares) {
        Game game = new Game(Game.TWO_PLAYERS, xName, oName);
        for (int square : squares) {
            game.makeMove(square);
        }
        return game;
    }

    // History: Isa beats Sam (X wins), Sam beats Isa (O wins), Sam and Isa draw, Lee beats the Computer.
    private GameManager managerWithMixedResults() {
        ArrayList<Game> history = new ArrayList<Game>();
        history.add(finishedGame(Game.TWO_PLAYERS, "Isa", "Sam"));
        int[] oWinsMiddleRow = {1, 4, 2, 5, 9, 6};
        history.add(playedGame("Isa", "Sam", oWinsMiddleRow));
        int[] draw = {1, 2, 3, 5, 4, 6, 8, 7, 9};
        history.add(playedGame("Sam", "Isa", draw));
        history.add(finishedGame(Game.VS_COMPUTER, "Lee", Game.COMPUTER_NAME));
        return new GameManager(history, null);
    }

    @Test
    void playerTotalsCountWinsDrawsAndLossesIgnoringCase() {
        GameManager manager = managerWithMixedResults();
        ArrayList<Game> isaGames = manager.filterHistory("isa", GameManager.ALL_MODES);
        assertEquals("isa: 1 win, 1 draw, 1 loss", manager.getTotalsText(isaGames, "isa"));
        ArrayList<Game> leeGames = manager.filterHistory("Lee", GameManager.ALL_MODES);
        assertEquals("Lee: 1 win, 0 draws, 0 losses", manager.getTotalsText(leeGames, "Lee"));
    }

    @Test
    void blankPlayerTotalsCountXWinsOWinsAndDraws() {
        GameManager manager = managerWithMixedResults();
        ArrayList<Game> allGames = manager.filterHistory("", GameManager.ALL_MODES);
        assertEquals("X wins: 2, O wins: 1, Draws: 1", manager.getTotalsText(allGames, "  "));
    }
}
