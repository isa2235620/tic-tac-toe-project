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
// It only shows what GameManager and Game say, and passes square clicks to GameManager.playMove.
// BEYOND CSC110: "extends JFrame" is inheritance: GameWindow is a kind of Swing window.
public class GameWindow extends JFrame {
    private static final Color X_COLOR = new Color(192, 57, 43);    // red, like the prototype
    private static final Color O_COLOR = new Color(36, 113, 163);   // blue, like the prototype
    private static final Color NUMBER_COLOR = new Color(170, 170, 170);

    private GameManager manager;
    private JLabel statusLabel;
    private JButton[] squareButtons;

    public GameWindow(GameManager manager) {
        super("Tic-Tac-Toe");
        this.manager = manager;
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

    // New game (F4) and History (F8) are greyed out until those features are built.
    private JPanel makeButtonRow() {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        JButton newGameButton = new JButton("New game");
        JButton historyButton = new JButton("History");
        newGameButton.setEnabled(false);
        historyButton.setEnabled(false);
        row.add(newGameButton);
        row.add(historyButton);
        return row;
    }

    // Asks the manager to play the square. If the move was not allowed, shows why.
    private void onSquareClicked(int square) {
        String message = manager.playMove(square);
        if (!message.equals("")) {
            // BEYOND CSC110: JOptionPane pops up a small message box with an OK button.
            JOptionPane.showMessageDialog(this, message, "Tic-Tac-Toe", JOptionPane.INFORMATION_MESSAGE);
        }
        refresh();
    }

    // Redraws every square and the status line from the current game.
    private void refresh() {
        Game game = manager.getCurrentGame();
        for (int i = 0; i < 9; i++) {
            showSquare(squareButtons[i], i + 1, game.getMarkAt(i + 1));
        }
        statusLabel.setText(game.getStatusText());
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
