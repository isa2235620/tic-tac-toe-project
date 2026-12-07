import java.util.ArrayList;
import javax.swing.SwingUtilities;

// Entry point: builds the GameManager, opens the game window, and shows the New game dialog
// when there is no game to continue. Loading saved games from data/ comes later (F12, F13).
public class Main {
    public static void main(String[] args) {
        GameManager manager = new GameManager(new ArrayList<Game>(), null);

        // BEYOND CSC110: Swing windows must be created on the "event thread"; invokeLater does that.
        SwingUtilities.invokeLater(() -> {
            GameWindow window = new GameWindow(manager);
            window.setVisible(true);
            if (manager.getCurrentGame() == null) {
                window.openNewGameDialog();
            }
        });
    }
}
