import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

// Shows the completed games in a table, filtered by a player name and a mode.
// The list and the W/D/L totals update as you type or change the mode; GameManager does the filtering and counting.
// BEYOND CSC110: "extends JDialog" is inheritance: HistoryWindow is a kind of Swing pop-up window.
public class HistoryWindow extends JDialog {
    private static final String[] COLUMNS = {"#", "X", "O", "Mode", "Result", "Moves"};
    private static final String[] MODE_CHOICES = {GameManager.ALL_MODES, Game.TWO_PLAYERS, Game.VS_COMPUTER};

    private GameManager manager;
    private JTextField playerBox;
    private JComboBox<String> modeBox;
    private DefaultTableModel tableRows;
    private JTable table;
    private JLabel totalsLabel; // W/D/L totals for the games in the table
    private ArrayList<Game> shownGames; // the games in the table, in the same order as its rows

    // Modal: the game window waits until History is closed, so the list can't go out of date.
    public HistoryWindow(JFrame owner, GameManager manager) {
        super(owner, "History", true);
        this.manager = manager;

        JPanel content = new JPanel(new BorderLayout(0, 8));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(makeFilterRow(), BorderLayout.NORTH);
        content.add(makeTable(), BorderLayout.CENTER);
        content.add(makeBottomRow(), BorderLayout.SOUTH);
        add(content);

        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        pack();
        setLocationRelativeTo(owner);
        refresh();
    }

    // The Player box and Mode drop-down. Any change re-runs the filter.
    private JPanel makeFilterRow() {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        playerBox = new JTextField(12);
        modeBox = new JComboBox<String>(MODE_CHOICES);
        // BEYOND CSC110: a caret listener runs every time the text cursor moves, which includes every
        // letter typed or deleted. The lambda "e -> refresh()" is the code that runs.
        playerBox.addCaretListener(e -> refresh());
        modeBox.addActionListener(e -> refresh());
        row.add(new JLabel("Player:"));
        row.add(playerBox);
        row.add(new JLabel("Mode:"));
        row.add(modeBox);
        return row;
    }

    // BEYOND CSC110: a JTable shows rows and columns; DefaultTableModel holds the text in its cells.
    private JScrollPane makeTable() {
        tableRows = new DefaultTableModel(COLUMNS, 0);
        table = new JTable(tableRows);
        table.setDefaultEditor(Object.class, null); // cells are read-only
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroller = new JScrollPane(table);
        scroller.setPreferredSize(new Dimension(560, 220));
        return scroller;
    }

    // Asks the manager for the matching games and puts one row per game in the table.
    private void refresh() {
        String mode = (String) modeBox.getSelectedItem();
        shownGames = manager.filterHistory(playerBox.getText(), mode);
        tableRows.setRowCount(0);
        for (int i = 0; i < shownGames.size(); i++) {
            Game game = shownGames.get(i);
            String[] row = {"" + (i + 1), game.getXName(), game.getOName(), game.getMode(),
                    game.getResultText(), game.getMovesText()};
            tableRows.addRow(row);
        }
        totalsLabel.setText(manager.getTotalsText(shownGames, playerBox.getText()));
    }

    // Under the table: the bold totals line on the left, the Review button on the right.
    private JPanel makeBottomRow() {
        JPanel row = new JPanel(new BorderLayout(6, 0));
        totalsLabel = new JLabel();
        totalsLabel.setFont(totalsLabel.getFont().deriveFont(Font.BOLD));
        JButton reviewButton = new JButton("Review");
        // BEYOND CSC110: the lambda "e -> showReview()" runs when the button is clicked.
        reviewButton.addActionListener(e -> showReview());
        row.add(totalsLabel, BorderLayout.CENTER);
        row.add(reviewButton, BorderLayout.EAST);
        return row;
    }

    // Shows the selected game's summary (D8). Row numbers match positions in shownGames.
    private void showReview() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select a game in the list first.", "Review",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        Game game = shownGames.get(selectedRow);
        JOptionPane.showMessageDialog(this, game.getReviewText(), "Review", JOptionPane.PLAIN_MESSAGE);
    }
}
