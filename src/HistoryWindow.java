import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

// Shows the completed games in a table, filtered by a player name and a mode.
// The list updates as you type or change the mode; the filtering itself is done by GameManager.filterHistory.
// BEYOND CSC110: "extends JDialog" is inheritance: HistoryWindow is a kind of Swing pop-up window.
public class HistoryWindow extends JDialog {
    private static final String[] COLUMNS = {"#", "X", "O", "Mode", "Result", "Moves"};
    private static final String[] MODE_CHOICES = {GameManager.ALL_MODES, Game.TWO_PLAYERS, Game.VS_COMPUTER};

    private GameManager manager;
    private JTextField playerBox;
    private JComboBox<String> modeBox;
    private DefaultTableModel tableRows;

    // Modal: the game window waits until History is closed, so the list can't go out of date.
    public HistoryWindow(JFrame owner, GameManager manager) {
        super(owner, "History", true);
        this.manager = manager;

        JPanel content = new JPanel(new BorderLayout(0, 8));
        content.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        content.add(makeFilterRow(), BorderLayout.NORTH);
        content.add(makeTable(), BorderLayout.CENTER);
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
        JTable table = new JTable(tableRows);
        table.setDefaultEditor(Object.class, null); // cells are read-only
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroller = new JScrollPane(table);
        scroller.setPreferredSize(new Dimension(560, 220));
        return scroller;
    }

    // Asks the manager for the matching games and puts one row per game in the table.
    private void refresh() {
        String mode = (String) modeBox.getSelectedItem();
        ArrayList<Game> games = manager.filterHistory(playerBox.getText(), mode);
        tableRows.setRowCount(0);
        for (int i = 0; i < games.size(); i++) {
            Game game = games.get(i);
            String[] row = {"" + (i + 1), game.getXName(), game.getOName(), game.getMode(),
                    resultText(game), game.getMovesText()};
            tableRows.addRow(row);
        }
    }

    // "Isa wins" or "Draw", like the prototype.
    private String resultText(Game game) {
        if (game.getResult().equals(Game.DRAW)) {
            return Game.DRAW;
        }
        return game.getWinnerName() + " wins";
    }
}
