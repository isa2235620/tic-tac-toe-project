import java.util.ArrayList;

// One game of tic-tac-toe: who plays, the board, and the moves so far.
// Knows the rules of a single game: legal moves, whose turn it is, and win/draw.
public class Game {
    public static final String TWO_PLAYERS = "2 Players";
    public static final String VS_COMPUTER = "Vs Computer";
    public static final String COMPUTER_NAME = "Computer";

    public static final String IN_PROGRESS = "In progress";
    public static final String X_WINS = "X wins";
    public static final String O_WINS = "O wins";
    public static final String DRAW = "Draw";

    private String mode;
    private String xName;
    private String oName;
    private String[] board;           // index 0 is square 1; each is "", "X" or "O"
    private ArrayList<Integer> moves; // square numbers in the order they were played
    private String result;

    // Names are already checked by GameManager before a Game is made.
    public Game(String mode, String xName, String oName) {
        this.mode = mode;
        this.xName = xName;
        this.oName = oName;
        board = new String[9];
        for (int i = 0; i < board.length; i++) {
            board[i] = "";
        }
        moves = new ArrayList<Integer>();
        result = IN_PROGRESS;
    }

    // Places the current player's mark. Returns "" if it worked, otherwise an error message.
    public String makeMove(int square) {
        if (isOver()) {
            return "Game over: click New game to play again.";
        }
        if (square < 1 || square > 9) {
            return "Pick a square from 1 to 9.";
        }
        if (!board[square - 1].equals("")) {
            return "That square is already taken.";
        }
        String mark = getCurrentMark();
        board[square - 1] = mark;
        moves.add(square);
        updateResult(mark);
        return "";
    }

    // X moves when an even number of moves have been made (0, 2, 4...), O otherwise.
    public String getCurrentMark() {
        if (moves.size() % 2 == 0) {
            return "X";
        }
        return "O";
    }

    public String getCurrentPlayerName() {
        if (getCurrentMark().equals("X")) {
            return xName;
        }
        return oName;
    }

    public boolean isOver() {
        return !result.equals(IN_PROGRESS);
    }

    // The winner's name, or "" if the game is a draw or still going.
    public String getWinnerName() {
        if (result.equals(X_WINS)) {
            return xName;
        }
        if (result.equals(O_WINS)) {
            return oName;
        }
        return "";
    }

    public String getMarkAt(int square) {
        return board[square - 1];
    }

    // The square numbers (1-9) that are still free. The computer picks from these.
    public ArrayList<Integer> getEmptySquares() {
        ArrayList<Integer> empty = new ArrayList<Integer>();
        for (int square = 1; square <= 9; square++) {
            if (board[square - 1].equals("")) {
                empty.add(square);
            }
        }
        return empty;
    }

    // The moves as text, for example "1,4,2,5,3".
    public String getMovesText() {
        String text = "";
        for (int i = 0; i < moves.size(); i++) {
            if (i > 0) {
                text = text + ",";
            }
            text = text + moves.get(i);
        }
        return text;
    }

    // The line shown under the board: "Isa's turn (X)", "Isa wins!" or "Draw".
    public String getStatusText() {
        if (result.equals(DRAW)) {
            return "Draw";
        }
        if (isOver()) {
            return getWinnerName() + " wins!";
        }
        return getCurrentPlayerName() + "'s turn (" + getCurrentMark() + ")";
    }

    // The result for the history list and review: "Isa wins" or "Draw".
    public String getResultText() {
        if (result.equals(DRAW)) {
            return DRAW;
        }
        return getWinnerName() + " wins";
    }

    // The summary shown by the Review button: players, mode, result, numbered moves, final board (D8).
    public String getReviewText() {
        String text = xName + " (X) vs " + oName + " (O)\n";
        text = text + "Mode: " + mode + "\n";
        text = text + "Result: " + getResultText() + "\n\n";
        text = text + "Moves:\n";
        for (int i = 0; i < moves.size(); i++) {
            String mark = "X";
            if (i % 2 == 1) {
                mark = "O";
            }
            text = text + (i + 1) + ". " + mark + " -> square " + moves.get(i) + "\n";
        }
        text = text + "\nFinal board:\n" + getBoardText();
        return text;
    }

    // The board as 3 rows like "X | O | .", with "." for an empty square.
    private String getBoardText() {
        String text = "";
        for (int square = 1; square <= 9; square++) {
            String mark = getMarkAt(square);
            if (mark.equals("")) {
                mark = ".";
            }
            text = text + mark;
            if (square % 3 != 0) {
                text = text + " | ";
            } else if (square != 9) {
                text = text + "\n";
            }
        }
        return text;
    }

    // Called after each move: did the mover just win? Otherwise, is the board full?
    private void updateResult(String mark) {
        if (hasThreeInARow(mark)) {
            if (mark.equals("X")) {
                result = X_WINS;
            } else {
                result = O_WINS;
            }
        } else if (moves.size() == 9) {
            result = DRAW;
        }
    }

    // Checks all 8 lines: 3 rows, 3 columns, 2 diagonals (square numbers 1-9).
    private boolean hasThreeInARow(String mark) {
        return isLine(mark, 1, 2, 3) || isLine(mark, 4, 5, 6) || isLine(mark, 7, 8, 9)
                || isLine(mark, 1, 4, 7) || isLine(mark, 2, 5, 8) || isLine(mark, 3, 6, 9)
                || isLine(mark, 1, 5, 9) || isLine(mark, 3, 5, 7);
    }

    private boolean isLine(String mark, int a, int b, int c) {
        return getMarkAt(a).equals(mark) && getMarkAt(b).equals(mark) && getMarkAt(c).equals(mark);
    }

    // True if name is the X or the O player, ignoring upper/lower case ("isa" matches "Isa").
    public boolean hasPlayer(String name) {
        return xName.equalsIgnoreCase(name) || oName.equalsIgnoreCase(name);
    }

    public String getMode() {
        return mode;
    }

    public String getXName() {
        return xName;
    }

    public String getOName() {
        return oName;
    }

    public String getResult() {
        return result;
    }

    // Returns a copy, so code outside can't change the moves without going through makeMove.
    public ArrayList<Integer> getMoves() {
        return new ArrayList<Integer>(moves);
    }
}
