import java.util.ArrayList;
import javax.swing.SwingUtilities;

// Entry point: loads the unfinished game from data/ (if any), builds the GameManager, opens the
// game window, and shows the New game dialog when there is no game to continue.
// Loading the saved history comes in F13.
public class Main {
    public static void main(String[] args) {
        GameFileStore store = new GameFileStore("data");
        Game savedGame = store.loadCurrentGame();
        GameManager manager = new GameManager(new ArrayList<Game>(), savedGame);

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
