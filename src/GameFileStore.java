import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

// Saves games to plain text files in one folder and loads them back.
// Each game is one line: mode|xName|oName|moves. A missing file means "nothing saved yet",
// and a line that can't be read is skipped (treated as no game) instead of crashing.
public class GameFileStore {
    private static final String CURRENT_GAME_FILE = "current-game.txt";
    private static final String HISTORY_FILE = "history.txt";

    private String folder;

    public GameFileStore(String folder) {
        this.folder = folder;
    }

    // Writes the unfinished game to current-game.txt (replacing whatever was there).
    public void saveCurrentGame(Game game) {
        writeText(CURRENT_GAME_FILE, toLine(game) + "\n");
    }

    // The saved unfinished game, or null if there is none or the line can't be read.
    public Game loadCurrentGame() {
        String line = readFirstLine(CURRENT_GAME_FILE);
        Game game = fromLine(line);
        if (game == null || game.isOver()) {
            return null;
        }
        return game;
    }

    // Empties current-game.txt, so the next start has no game to resume.
    public void clearCurrentGame() {
        writeText(CURRENT_GAME_FILE, "");
    }

    // Rewrites history.txt with every completed game, one line each, oldest first.
    public void saveHistory(ArrayList<Game> history) {
        String text = "";
        for (Game game : history) {
            text = text + toLine(game) + "\n";
        }
        writeText(HISTORY_FILE, text);
    }

    // The completed games in history.txt, in file order. Bad or unfinished lines are skipped;
    // a missing file gives an empty list.
    public ArrayList<Game> loadHistory() {
        ArrayList<Game> history = new ArrayList<Game>();
        for (String line : readAllLines(HISTORY_FILE)) {
            Game game = fromLine(line);
            if (game != null && game.isOver()) {
                history.add(game);
            }
        }
        return history;
    }

    // One game as one line, e.g. "2 Players|Isa|Sam|5,1,9".
    private String toLine(Game game) {
        return game.getMode() + "|" + game.getXName() + "|" + game.getOName() + "|" + game.getMovesText();
    }

    // Rebuilds a game from one line by replaying its moves (D11). Returns null if the line is bad.
    private Game fromLine(String line) {
        // BEYOND CSC110: split's -1 keeps an empty last field, so "2 Players|Isa|Sam|" has 4 parts.
        String[] parts = line.split("\\|", -1);
        if (parts.length != 4) {
            return null;
        }
        String mode = parts[0];
        if (!mode.equals(Game.TWO_PLAYERS) && !mode.equals(Game.VS_COMPUTER)) {
            return null;
        }
        if (parts[1].equals("") || parts[2].equals("")) {
            return null;
        }
        Game game = new Game(mode, parts[1], parts[2]);
        if (parts[3].equals("")) {
            return game;
        }
        String[] squares = parts[3].split(",");
        for (String squareText : squares) {
            int square = toSquare(squareText);
            if (!game.makeMove(square).equals("")) {
                return null;   // not a number, off the board, square taken, or game already over
            }
        }
        return game;
    }

    // The square number in this text, or 0 (never a legal square) if it isn't a whole number.
    private int toSquare(String text) {
        // BEYOND CSC110: try/catch handles the error parseInt throws when the text isn't a number.
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    // The first line of the file, or "" if the file is missing or empty.
    private String readFirstLine(String fileName) {
        // BEYOND CSC110: File points to a file on disk; Scanner can read it like it reads the keyboard.
        File file = new File(folder, fileName);
        try {
            Scanner scanner = new Scanner(file);
            String line = "";
            if (scanner.hasNextLine()) {
                line = scanner.nextLine();
            }
            scanner.close();
            return line;
        } catch (FileNotFoundException e) {
            return "";
        }
    }

    // Every line of the file, or an empty list if the file is missing.
    private ArrayList<String> readAllLines(String fileName) {
        ArrayList<String> lines = new ArrayList<String>();
        // BEYOND CSC110: File points to a file on disk; try/catch handles "the file isn't there".
        File file = new File(folder, fileName);
        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                lines.add(scanner.nextLine());
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            // Nothing saved yet: the list stays empty.
        }
        return lines;
    }

    // Replaces the whole file with this text, making the folder first if needed.
    private void writeText(String fileName, String text) {
        // BEYOND CSC110: PrintWriter writes text into a file; try/catch handles "can't open the file".
        new File(folder).mkdirs();
        try {
            PrintWriter writer = new PrintWriter(new File(folder, fileName));
            writer.print(text);
            writer.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not save " + fileName + ": " + e.getMessage());
        }
    }
}
