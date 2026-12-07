import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.File;
import java.io.PrintWriter;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

// Tests saving and loading the unfinished game: a round trip gives back the same game,
// and a missing or broken save file loads as "no saved game" instead of crashing.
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
}
