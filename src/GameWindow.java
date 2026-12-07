import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

// The main window: a status line, the 3x3 board of square buttons, and the New game / History buttons.
// It only shows what GameManager and Game say, passes square clicks to GameManager.playMove,
// and asks GameFileStore to save the unfinished game after every change.
// BEYOND CSC110: "extends JFrame" is inheritance: GameWindow is a kind of Swing window.
public class GameWindow extends JFrame {
    private static final Color X_COLOR = new Color(192, 57, 43);    // red, like the prototype
    private static final Color O_COLOR = new Color(36, 113, 163);   // blue, like the prototype
    private static final Color NUMBER_COLOR = new Color(170, 170, 170);

    private GameManager manager;
    private GameFileStore store;
    private JLabel statusLabel;
    private JButton[] squareButtons;

    public GameWindow(GameManager manager, GameFileStore store) {
        super("Tic-Tac-Toe");
        this.manager = manager;
        this.store = store;
        squareButtons = new JButton[9];

        JPanel content = new JPanel(new BorderLayout(0, 10));
        content.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        content.add(makeStatusLabel(), BorderLayout.NORTH);
        content.add(makeBoard(), BorderLayout.CENTER);
        content.add(makeButtonRow(), BorderLayout.SOUTH);
        add(content);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        refresh();
    }

    private JLabel makeStatusLabel() {
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        return statusLabel;
    }

    // Builds the 9 square buttons. Button 0 is square 1, top-left.
    private JPanel makeBoard() {
        JPanel board = new JPanel(new GridLayout(3, 3, 4, 4));
        for (int i = 0; i < 9; i++) {
            int square = i + 1;
            JButton button = new JButton();
            button.setPreferredSize(new Dimension(80, 80));
            button.setBackground(Color.WHITE);
            button.setFocusPainted(false);
            // BEYOND CSC110: a lambda "() -> ..." is a short method that runs when the button is clicked.
            button.addActionListener(e -> onSquareClicked(square));
            squareButtons[i] = button;
            board.add(button);
        }
        return board;
    }

    private JPanel makeButtonRow() {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        JButton newGameButton = new JButton("New game");
        JButton historyButton = new JButton("History");
        newGameButton.addActionListener(e -> onNewGame());
        historyButton.addActionListener(e -> openHistory());
        row.add(newGameButton);
        row.add(historyButton);
        return row;
    }

    // Asks the manager to play the square. If it worked, saves; if not, shows why.
    private void onSquareClicked(int square) {
        String message = manager.playMove(square);
        if (message.equals("")) {
            saveCurrentGame();
        } else {
            // BEYOND CSC110: JOptionPane pops up a small message box with an OK button.
            JOptionPane.showMessageDialog(this, message, "Tic-Tac-Toe", JOptionPane.INFORMATION_MESSAGE);
        }
        refresh();
    }

    // Saves the game if it is still going. Once it is over, saves the history (which now includes it)
    // and clears the current-game save so it won't resume (D6).
    private void saveCurrentGame() {
        Game game = manager.getCurrentGame();
        if (game.isOver()) {
            store.saveHistory(manager.getHistory());
            store.clearCurrentGame();
        } else {
            store.saveCurrentGame(game);
        }
    }

    // If a game is still going, asks before throwing it away (it will not be in the history).
    private void onNewGame() {
        Game game = manager.getCurrentGame();
        if (game != null && !game.isOver()) {
            int answer = JOptionPane.showConfirmDialog(this, "Discard this game?", "New game",
                    JOptionPane.YES_NO_OPTION);
            if (answer != JOptionPane.YES_OPTION) {
                return;
            }
        }
        openNewGameDialog();
    }

    // Shows the History window. It is modal, so play continues after it is closed.
    private void openHistory() {
        HistoryWindow history = new HistoryWindow(this, manager);
        history.setVisible(true);
    }

    // Shows the New game dialog. The dialog is modal, so the next lines run only after it closes.
    // If a new game was started (not cancelled), it is saved right away.
    public void openNewGameDialog() {
        Game gameBefore = manager.getCurrentGame();
        NewGameDialog dialog = new NewGameDialog(this, manager);
        dialog.setVisible(true);
        if (manager.getCurrentGame() != gameBefore) {
            saveCurrentGame();
        }
        refresh();
    }

    // Redraws every square and the status line from the current game (blank board if there is none yet).
    private void refresh() {
        Game game = manager.getCurrentGame();
        for (int i = 0; i < 9; i++) {
            String mark = "";
            if (game != null) {
                mark = game.getMarkAt(i + 1);
            }
            showSquare(squareButtons[i], i + 1, mark);
        }
        if (game == null) {
            statusLabel.setText(GameManager.NO_GAME_MESSAGE);
        } else {
            statusLabel.setText(game.getStatusText());
        }
    }

    // An empty square shows its number in small grey text; a taken square shows a big red X or blue O.
    private void showSquare(JButton button, int square, String mark) {
        if (mark.equals("")) {
            button.setText("" + square);
            button.setFont(new Font("SansSerif", Font.PLAIN, 10));
            button.setForeground(NUMBER_COLOR);
        } else {
            button.setText(mark);
            button.setFont(new Font("SansSerif", Font.BOLD, 36));
            if (mark.equals("X")) {
                button.setForeground(X_COLOR);
            } else {
                button.setForeground(O_COLOR);
            }
        }
    }
}
