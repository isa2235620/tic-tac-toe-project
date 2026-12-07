import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.File;
import java.io.PrintWriter;
import java.nio.file.Path;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

// Tests saving and loading the unfinished game and the history: a round trip gives back the same
// games, and a missing or broken save file loads as "nothing saved" instead of crashing.
public class GameFileStoreTest {

    // JUnit makes a new empty folder for each test, so the real data/ folder is never touched.
    @TempDir
    Path tempFolder;

    @Test
    void savedGameLoadsBackWithSameBoardNamesModeAndTurn() {
        GameFileStore store = new GameFileStore(tempFolder.toString());
        Game game = new Game(Game.TWO_PLAYERS, "Isa", "Sam");
        game.makeMove(5);
        game.makeMove(1);
        game.makeMove(9);
        store.saveCurrentGame(game);

        Game loaded = store.loadCurrentGame();
        assertEquals(Game.TWO_PLAYERS, loaded.getMode());
        assertEquals("Isa", loaded.getXName());
        assertEquals("Sam", loaded.getOName());
        assertEquals("5,1,9", loaded.getMovesText());
        assertEquals("X", loaded.getMarkAt(5));
        assertEquals("O", loaded.getMarkAt(1));
        assertEquals("", loaded.getMarkAt(2));
        assertEquals("Sam", loaded.getCurrentPlayerName());
    }

    @Test
    void newGameWithNoMovesLoadsBackAndClearRemovesIt() {
        GameFileStore store = new GameFileStore(tempFolder.toString());
        store.saveCurrentGame(new Game(Game.VS_COMPUTER, "Isa", Game.COMPUTER_NAME));

        Game loaded = store.loadCurrentGame();
        assertEquals(Game.VS_COMPUTER, loaded.getMode());
        assertEquals("", loaded.getMovesText());
        assertEquals("Isa", loaded.getCurrentPlayerName());

        store.clearCurrentGame();
        assertNull(store.loadCurrentGame());
    }

    @Test
    void missingOrBrokenFileLoadsAsNoGame() throws Exception {
        GameFileStore store = new GameFileStore(tempFolder.toString());
        assertNull(store.loadCurrentGame());

        PrintWriter writer = new PrintWriter(new File(tempFolder.toFile(), "current-game.txt"));
        writer.println("2 Players|Isa|Sam|5,abc");
        writer.close();
        assertNull(store.loadCurrentGame());
    }

    @Test
    void savedHistoryLoadsBackWithSameGamesResultsAndOrder() {
        GameFileStore store = new GameFileStore(tempFolder.toString());
        ArrayList<Game> history = new ArrayList<Game>();
        history.add(playedGame(Game.TWO_PLAYERS, "Isa", "Sam", new int[] {1, 4, 2, 5, 3}));
        history.add(playedGame(Game.TWO_PLAYERS, "Sam", "Lee", new int[] {1, 2, 3, 5, 4, 6, 8, 7, 9}));
        store.saveHistory(history);

        ArrayList<Game> loaded = store.loadHistory();
        assertEquals(2, loaded.size());
        assertEquals("Isa wins", loaded.get(0).getResultText());
        assertEquals("1,4,2,5,3", loaded.get(0).getMovesText());
        assertEquals("Draw", loaded.get(1).getResultText());
        assertEquals("Sam", loaded.get(1).getXName());
        assertEquals("Lee", loaded.get(1).getOName());
    }

    @Test
    void missingHistoryIsEmptyAndBadOrUnfinishedLinesAreSkipped() throws Exception {
        GameFileStore store = new GameFileStore(tempFolder.toString());
        assertEquals(0, store.loadHistory().size());

        PrintWriter writer = new PrintWriter(new File(tempFolder.toFile(), "history.txt"));
        writer.println("2 Players|Isa|Sam|1,4,2,5,3");
        writer.println("this line is broken");
        writer.println("2 Players|Isa|Sam|5,1");
        writer.println("Vs Computer|Isa|Computer|5,1,9,3,7,2");
        writer.close();

        ArrayList<Game> loaded = store.loadHistory();
        assertEquals(2, loaded.size());
        assertEquals("1,4,2,5,3", loaded.get(0).getMovesText());
        assertEquals("Computer wins", loaded.get(1).getResultText());
    }

    // Reads the real shipped data/history.txt (read only, never saved), so a typo in the sample
    // file shows up here instead of in front of the instructor.
    @Test
    void sampleHistoryFileLoadsSixCompletedGamesWithExpectedResults() {
        GameFileStore store = new GameFileStore("data");
        ArrayList<Game> loaded = store.loadHistory();
        assertEquals(6, loaded.size());
        String[] expectedResults = {"Isa wins", "Computer wins", "Draw", "Lee wins", "Isa wins", "Draw"};
        String[] expectedModes = {Game.TWO_PLAYERS, Game.VS_COMPUTER, Game.TWO_PLAYERS,
                Game.VS_COMPUTER, Game.TWO_PLAYERS, Game.VS_COMPUTER};
        for (int i = 0; i < loaded.size(); i++) {
            assertEquals(expectedResults[i], loaded.get(i).getResultText());
            assertEquals(expectedModes[i], loaded.get(i).getMode());
        }
    }

    // A game with these moves already played, in order.
    private Game playedGame(String mode, String xName, String oName, int[] squares) {
        Game game = new Game(mode, xName, oName);
        for (int square : squares) {
            game.makeMove(square);
        }
        return game;
    }
}
