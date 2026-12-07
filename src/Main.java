import java.util.ArrayList;
import javax.swing.SwingUtilities;

// Entry point: loads the history and the unfinished game (if any) from data/, builds the GameManager,
// opens the game window, and shows the New game dialog when there is no game to continue.
public class Main {
    public static void main(String[] args) {
        GameFileStore store = new GameFileStore("data");
        ArrayList<Game> history = store.loadHistory();
        Game savedGame = store.loadCurrentGame();
        GameManager manager = new GameManager(history, savedGame);

        // BEYOND CSC110: Swing windows must be created on the "event thread"; invokeLater does that.
        SwingUtilities.invokeLater(() -> {
            GameWindow window = new GameWindow(manager, store);
            window.setVisible(true);
            if (manager.getCurrentGame() == null) {
                window.openNewGameDialog();
            }
        });
    }
}
