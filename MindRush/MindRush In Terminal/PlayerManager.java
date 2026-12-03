import java.io.IOException;
import java.util.ArrayList;

public class PlayerManager {

    private FileHandler fileHandler;

    public PlayerManager(FileHandler fileHandler) {
        this.fileHandler = fileHandler;
    }

    // নতুন account খোলে। নিয়ম ভাঙলে IllegalArgumentException ছোঁড়ে
    public Player register(String username, String password) throws IOException {
        if (!isValidUsername(username)) {
            throw new IllegalArgumentException(
                    "Username must be 3-15 characters (letters, digits or _ only).");
        }
        checkPassword(password);

        ArrayList<Player> players = loadPlayers();
        if (findPlayer(players, username) != null) {
            throw new IllegalArgumentException("Username already taken.");
        }

        Player newPlayer = new Player(username, password);
        fileHandler.addLine(newPlayer.toFileLine());
        return newPlayer;
    }

    // login করে। ভুল হলে একই বার্তা দেয় (কোনটা ভুল তা বলে না)
    public Player login(String username, String password) throws IOException {
        ArrayList<Player> players = loadPlayers();
        Player player = findPlayer(players, username);

        if (player == null || !player.getPassword().equals(password)) {
            throw new IllegalArgumentException("Invalid username or password.");
        }
        return player;
    }

    // player-এর নতুন high score file-এ সংরক্ষণ করে
    public void saveHighScore(Player player) throws IOException {
        ArrayList<Player> players = loadPlayers();
        Player saved = findPlayer(players, player.getUsername());

        if (saved != null) {
            saved.setHighScore(player.getHighScore());
            savePlayers(players);
        }
    }

        // সব player-এর তালিকা দেয় (Leaderboard-এর জন্য)
    public ArrayList<Player> getAllPlayers() throws IOException {
        return loadPlayers();
    }

    // ---- নিচের method গুলো শুধু এই class-এর ভেতরে ব্যবহার হয় ----

    // file-এর সব লাইন পড়ে Player-এর তালিকা বানায়
    private ArrayList<Player> loadPlayers() throws IOException {
        ArrayList<Player> players = new ArrayList<>();
        ArrayList<String> lines = fileHandler.readLines();

        for (String line : lines) {
            // "|" একটি বিশেষ চিহ্ন, তাই split-এ \\| লিখতে হয়
            String[] parts = line.split("\\|");

            if (parts.length == 3) {
                try {
                    int score = Integer.parseInt(parts[2]);
                    players.add(new Player(parts[0], parts[1], score));
                } catch (NumberFormatException e) {
                    System.out.println("Skipped damaged line: " + line);
                }
            } else {
                System.out.println("Skipped damaged line: " + line);
            }
        }
        return players;
    }

    // সব player পুরো file-এ আবার লেখে (নষ্ট লাইন এতে বাদ পড়ে যায়)
    private void savePlayers(ArrayList<Player> players) throws IOException {
        ArrayList<String> lines = new ArrayList<>();
        for (Player p : players) {
            lines.add(p.toFileLine());
        }
        fileHandler.writeLines(lines);
    }

    // username খোঁজে (বড়/ছোট হাতের অক্ষর উপেক্ষা করে); না পেলে null
    private Player findPlayer(ArrayList<Player> players, String username) {
        for (Player p : players) {
            if (p.getUsername().equalsIgnoreCase(username)) {
                return p;
            }
        }
        return null;
    }

    // username: 3-15 অক্ষর, শুধু letter, digit বা _
    private boolean isValidUsername(String username) {
        if (username == null) {
            return false;
        }
        if (username.length() < 3 || username.length() > 15) {
            return false;
        }
        for (int i = 0; i < username.length(); i++) {
            char c = username.charAt(i);
            if (!Character.isLetterOrDigit(c) && c != '_') {
                return false;
            }
        }
        return true;
    }

    // password: 6+ অক্ষর, অন্তত একটি letter ও একটি digit, symbol চলবে, space ও | চলবে না
    private void checkPassword(String password) {
        if (password == null || password.length() < 6) {
            throw new IllegalArgumentException("Password must be at least 6 characters.");
        }

        boolean hasLetter = false;
        boolean hasDigit = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);

            if (Character.isWhitespace(c) || c == '|') {
                throw new IllegalArgumentException(
                        "Password cannot contain spaces or the | character.");
            }
            if (Character.isLetter(c)) {
                hasLetter = true;
            }
            if (Character.isDigit(c)) {
                hasDigit = true;
            }
        }

        if (!hasLetter || !hasDigit) {
            throw new IllegalArgumentException(
                    "Password must contain at least one letter and one digit.");
        }
    }
}