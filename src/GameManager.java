import java.util.ArrayList;
import java.util.Random;

// Owns the current game and the history of completed games, and enforces the app-wide rules.
// So far: starting a game and making the computer move in Vs Computer mode.
public class GameManager {
    private Game currentGame;        // null until a game is started or loaded
    private ArrayList<Game> history; // completed games, oldest first
    private Random random;           // picks the computer's square

    // Starts from loaded data. savedGame may be null if there was no unfinished game.
    public GameManager(ArrayList<Game> history, Game savedGame) {
        this.history = history;
        this.currentGame = savedGame;
        this.random = new Random();
    }

    // Starts a new game and drops any unfinished one. In Vs Computer, O is always "Computer".
    // Returns "" if it worked.
    public String startNewGame(String mode, String xName, String oName) {
        if (mode.equals(Game.VS_COMPUTER)) {
            oName = Game.COMPUTER_NAME;
        }
        currentGame = new Game(mode, xName.trim(), oName.trim());
        return "";
    }

    // The human plays a square. In Vs Computer, the computer answers right away
    // unless the move failed or the game just ended. Returns "" or an error message.
    public String playMove(int square) {
        String message = currentGame.makeMove(square);
        if (!message.equals("")) {
            return message;
        }
        if (currentGame.getMode().equals(Game.VS_COMPUTER) && !currentGame.isOver()) {
            currentGame.makeMove(chooseComputerSquare());
        }
        return "";
    }

    // Picks a random square from the ones still empty.
    private int chooseComputerSquare() {
        ArrayList<Integer> empty = currentGame.getEmptySquares();
        int index = random.nextInt(empty.size());
        return empty.get(index);
    }

    public Game getCurrentGame() {
        return currentGame;
    }

    public ArrayList<Game> getHistory() {
        return history;
    }
}
