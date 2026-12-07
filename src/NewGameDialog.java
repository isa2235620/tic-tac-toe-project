import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

// The New game window: pick the mode and type the players' names, then Start or Cancel.
// GameManager.startNewGame checks the names; if it returns a message, it is shown in red and the dialog stays open.
// BEYOND CSC110: "extends JDialog" is inheritance: NewGameDialog is a kind of Swing pop-up window.
public class NewGameDialog extends JDialog {
    private GameManager manager;
    private JRadioButton twoPlayersButton;
    private JRadioButton vsComputerButton;
    private JTextField xNameField;
    private JTextField oNameField;
    private JLabel errorLabel;

    // "true" makes the dialog modal: the game window waits until this dialog is closed.
    public NewGameDialog(JFrame owner, GameManager manager) {
        super(owner, "New game", true);
        this.manager = manager;
        xNameField = new JTextField(14);
        oNameField = new JTextField(14);

        JPanel content = new JPanel(new GridLayout(5, 1, 0, 6));
        content.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        content.add(makeModeRow());
        content.add(makeNameRow("X name:", xNameField));
        content.add(makeNameRow("O name:", oNameField));
        content.add(makeErrorLabel());
        content.add(makeButtonRow());
        add(content, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(owner);
    }

    private JPanel makeModeRow() {
        twoPlayersButton = new JRadioButton(Game.TWO_PLAYERS, true);
        vsComputerButton = new JRadioButton(Game.VS_COMPUTER);
        // BEYOND CSC110: a ButtonGroup makes sure only one radio button can be picked at a time.
        ButtonGroup group = new ButtonGroup();
        group.add(twoPlayersButton);
        group.add(vsComputerButton);
        // BEYOND CSC110: a lambda "e -> ..." is a short method that runs when the button is clicked.
        twoPlayersButton.addActionListener(e -> onModeChanged());
        vsComputerButton.addActionListener(e -> onModeChanged());

        JPanel row = makeRow("Mode:");
        row.add(twoPlayersButton);
        row.add(vsComputerButton);
        return row;
    }

    private JPanel makeNameRow(String labelText, JTextField field) {
        JPanel row = makeRow(labelText);
        row.add(field);
        return row;
    }

    // A row that starts with a fixed-width label, so the boxes line up.
    private JPanel makeRow(String labelText) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        JLabel label = new JLabel(labelText);
        label.setPreferredSize(new Dimension(60, 20));
        row.add(label);
        return row;
    }

    private JLabel makeErrorLabel() {
        errorLabel = new JLabel(" ");   // a space keeps the line's height even when there is no error
        errorLabel.setForeground(new Color(192, 57, 43));
        return errorLabel;
    }

    private JPanel makeButtonRow() {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        JButton startButton = new JButton("Start");
        JButton cancelButton = new JButton("Cancel");
        startButton.addActionListener(e -> onStart());
        cancelButton.addActionListener(e -> dispose());
        row.add(startButton);
        row.add(cancelButton);
        // BEYOND CSC110: pressing Enter clicks the "default button", here Start.
        getRootPane().setDefaultButton(startButton);
        return row;
    }

    // In Vs Computer, O is always "Computer", so the O box is greyed out and filled in.
    private void onModeChanged() {
        if (vsComputerButton.isSelected()) {
            oNameField.setText(Game.COMPUTER_NAME);
            oNameField.setEnabled(false);
        } else {
            oNameField.setText("");
            oNameField.setEnabled(true);
        }
    }

    // Asks the manager to start the game. Closes on success; otherwise shows the message in red.
    private void onStart() {
        String mode = Game.TWO_PLAYERS;
        if (vsComputerButton.isSelected()) {
            mode = Game.VS_COMPUTER;
        }
        String message = manager.startNewGame(mode, xNameField.getText(), oNameField.getText());
        if (message.equals("")) {
            dispose();   // BEYOND CSC110: dispose() closes the window.
        } else {
            errorLabel.setText(message);
        }
    }
}
