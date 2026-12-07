import java.util.ArrayList;
import java.util.Random;

// Owns the current game and the history of completed games, and enforces the app-wide rules.
// So far: checking names and starting a game, the computer's move in Vs Computer mode,
// recording each finished game in the history exactly once, filtering the history, and totals.
public class GameManager {
    public static final String NO_GAME_MESSAGE = "Click New game to start.";
    public static final String ALL_MODES = "All"; // filter choice meaning "any mode"

    private Game currentGame;        // null until a game is started or loaded
    private ArrayList<Game> history; // completed games, oldest first
    private Random random;           // picks the computer's square

    // Starts from loaded data. savedGame may be null if there was no unfinished game.
    public GameManager(ArrayList<Game> history, Game savedGame) {
        this.history = history;
        this.currentGame = savedGame;
        this.random = new Random();
    }

    // Starts a new game and drops any unfinished one (it is not recorded). In Vs Computer, O is always
    // "Computer". Returns "" if it worked, or a message saying what is wrong (the current game is kept).
    public String startNewGame(String mode, String xName, String oName) {
        xName = xName.trim();
        oName = oName.trim();
        if (mode.equals(Game.VS_COMPUTER)) {
            oName = Game.COMPUTER_NAME;
        }
        String message = checkNames(xName, oName);
        if (!message.equals("")) {
            return message;
        }
        currentGame = new Game(mode, xName, oName);
        return "";
    }

    // Names must not be blank, must not contain "|" (it separates fields in the save file),
    // and must be different, ignoring upper/lower case. Returns "" or the message to show.
    private String checkNames(String xName, String oName) {
        if (xName.equals("") || oName.equals("")) {
            return "Please enter a name for each player.";
        }
        if (xName.contains("|") || oName.contains("|")) {
            return "Names can't contain the | character.";
        }
        if (xName.equalsIgnoreCase(oName)) {
            return "The two players need different names.";
        }
        return "";
    }

    // The human plays a square. In Vs Computer, the computer answers right away
    // unless the move failed or the game just ended. If this click ended the game,
    // the game is added to the history. Returns "" or an error message.
    public String playMove(int square) {
        if (currentGame == null) {
            return NO_GAME_MESSAGE;
        }
        String message = currentGame.makeMove(square);
        if (!message.equals("")) {
            return message; // nothing changed, so nothing new to record
        }
        if (currentGame.getMode().equals(Game.VS_COMPUTER) && !currentGame.isOver()) {
            currentGame.makeMove(chooseComputerSquare());
        }
        if (currentGame.isOver()) {
            history.add(currentGame);
        }
        return "";
    }

    // Picks a random square from the ones still empty.
    private int chooseComputerSquare() {
        ArrayList<Integer> empty = currentGame.getEmptySquares();
        int index = random.nextInt(empty.size());
        return empty.get(index);
    }

    // Returns a new list of the history games that match both filters.
    // A blank player means "any player"; ALL_MODES means "any mode". The history itself is not changed.
    public ArrayList<Game> filterHistory(String player, String mode) {
        player = player.trim();
        ArrayList<Game> matches = new ArrayList<Game>();
        for (Game game : history) {
            boolean playerOk = player.equals("") || game.hasPlayer(player);
            boolean modeOk = mode.equals(ALL_MODES) || game.getMode().equals(mode);
            if (playerOk && modeOk) {
                matches.add(game);
            }
        }
        return matches;
    }

    // Totals for the listed games (D5). With a player: "Isa: 3 wins, 1 draw, 2 losses"
    // (the name is shown as typed). With a blank player: "X wins: 3, O wins: 2, Draws: 1".
    public String getTotalsText(ArrayList<Game> games, String player) {
        player = player.trim();
        if (player.equals("")) {
            return getMarkTotalsText(games);
        }
        int wins = 0;
        int draws = 0;
        int losses = 0;
        for (Game game : games) {
            if (game.getResult().equals(Game.DRAW)) {
                draws++;
            } else if (game.getWinnerName().equalsIgnoreCase(player)) {
                wins++;
            } else {
                losses++;
            }
        }
        return player + ": " + countText(wins, "win", "wins") + ", " + countText(draws, "draw", "draws")
                + ", " + countText(losses, "loss", "losses");
    }

    // Counts X wins, O wins and draws in the listed games.
    private String getMarkTotalsText(ArrayList<Game> games) {
        int xWins = 0;
        int oWins = 0;
        int draws = 0;
        for (Game game : games) {
            if (game.getResult().equals(Game.X_WINS)) {
                xWins++;
            } else if (game.getResult().equals(Game.O_WINS)) {
                oWins++;
            } else {
                draws++;
            }
        }
        return "X wins: " + xWins + ", O wins: " + oWins + ", Draws: " + draws;
    }

    // "1 win" or "2 wins": picks the singular word only when the count is exactly 1.
    private String countText(int count, String singular, String plural) {
        if (count == 1) {
            return count + " " + singular;
        }
        return count + " " + plural;
    }

    public Game getCurrentGame() {
        return currentGame;
    }

    public ArrayList<Game> getHistory() {
        return history;
    }
}
