import java.util.ArrayList;
import javax.swing.SwingUtilities;

// Entry point: builds the GameManager and opens the game window.
// For now (until the New game dialog, F4) it starts a 2 Players game for "Player 1" and "Player 2".
// Loading saved games from data/ comes later (F12, F13).
public class Main {
    public static void main(String[] args) {
        GameManager manager = new GameManager(new ArrayList<Game>(), null);
        manager.startNewGame(Game.TWO_PLAYERS, "Player 1", "Player 2");

        // BEYOND CSC110: Swing windows must be created on the "event thread"; invokeLater does that.
        SwingUtilities.invokeLater(() -> {
            GameWindow window = new GameWindow(manager);
            window.setVisible(true);
        });
    }
}
