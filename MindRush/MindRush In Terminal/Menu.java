import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

    private Scanner scanner = new Scanner(System.in);
    private PlayerManager playerManager;

    public Menu(PlayerManager playerManager) {
        this.playerManager = playerManager;
    }

    // পুরো program-এর মূল loop
    public void run() {
        boolean running = true;

        while (running) {
            showWelcomeMenu();
            int choice = readNumber("Enter your choice: ", 1, 4);

            if (choice == 1) {
                handleRegister();
            } else if (choice == 2) {
                handleLogin();
            } else if (choice == 3) {
                showInstructions();
            } else {
                running = false;
            }
        }
        System.out.println("Goodbye! Thanks for playing MindRush.");
    }

    private void showWelcomeMenu() {
        System.out.println();
        System.out.println("========================================");
        System.out.println(" Welcome to MindRush");
        System.out.println(" \"Train Your Memory. Challenge Your Mind.\"");
        System.out.println("========================================");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Instructions");
        System.out.println("4. Exit");
    }

    private void handleRegister() {
        System.out.println();
        System.out.println("--- Register ---   (type 0 to go back)");
        System.out.println("Password: at least 6 characters, with a letter and a digit.");
        System.out.println("Symbols like @ # $ are allowed.");

        String username = readLine("Choose a username: ");
        if (username.equals("0")) {
            return;
        }
        String password = readLine("Choose a password: ");
        if (password.equals("0")) {
            return;
        }
        String confirm = readLine("Confirm password: ");

        if (!password.equals(confirm)) {
            System.out.println("Registration failed: Passwords do not match.");
            return;
        }

        try {
            playerManager.register(username, password);
            System.out.println("Account created! You can now log in.");
        } catch (IllegalArgumentException e) {
            System.out.println("Registration failed: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("File problem: " + e.getMessage());
        }
    }

    private void handleLogin() {
        System.out.println();
        System.out.println("--- Login ---   (type 0 to go back)");

        String username = readLine("Username: ");
        if (username.equals("0")) {
            return;
        }
        String password = readLine("Password: ");
        if (password.equals("0")) {
            return;
        }

        try {
            Player player = playerManager.login(username, password);
            System.out.println("Login successful. Welcome, " + player.getUsername() + "!");
            runDashboard(player);
        } catch (IllegalArgumentException e) {
            System.out.println("Login failed: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("File problem: " + e.getMessage());
        }
    }

    private void runDashboard(Player player) {
        boolean loggedIn = true;

        while (loggedIn) {
            System.out.println();
            System.out.println("========================================");
            System.out.println(" Dashboard - Welcome, " + player.getUsername());
            System.out.println("========================================");
            System.out.println("1. Play a Challenge");
            System.out.println("2. View High Score");
            System.out.println("3. Leaderboard");
            System.out.println("4. Instructions");
            System.out.println("5. Logout (Back to main menu)");

            int choice = readNumber("Enter your choice: ", 1, 5);

            if (choice == 1) {
                handlePlay(player);
            } else if (choice == 2) {
                System.out.println("Your high score: " + player.getHighScore());
            } else if (choice == 3) {
                showLeaderboard();
            } else if (choice == 4) {
                showInstructions();
            } else {
                loggedIn = false;
                System.out.println("You have been logged out.");
            }
        }
    }

    // ---------- খেলা ----------

    // challenge ও level বেছে খেলা চালায়
    private void handlePlay(Player player) {
        while (true) {
            int challengeNumber = chooseChallenge();
            if (challengeNumber == 0) {
                return;                 // Back: Dashboard-এ ফেরা
            }

            int level = chooseLevel();
            if (level == 0) {
                continue;               // Back: আবার challenge-এর তালিকা
            }

            MemoryChallenge challenge = createChallenge(challengeNumber, level);
            int correct = playChallenge(challenge);
            showScore(player, challenge, correct);

            String again = readLine("Play another round? (y/n): ");
            if (!again.equalsIgnoreCase("y")) {
                return;
            }
        }
    }

    // 0 (Back) অথবা challenge-এর নম্বর (1, 2, 3) ফেরত দেয়
    private int chooseChallenge() {
        System.out.println();
        System.out.println("--- Select a Challenge ---");
        System.out.println("1. Number Memory");
        System.out.println("2. Word Memory");
        System.out.println("3. Color Memory");
        System.out.println("0. Back");

        return readNumber("Enter your choice: ", 0, 3);
    }

    // 0 (Back) অথবা level (1, 2, 3) ফেরত দেয়
    private int chooseLevel() {
        System.out.println();
        System.out.println("--- Select Difficulty ---");
        System.out.println("1. Easy   (3 items)");
        System.out.println("2. Medium (5 items)");
        System.out.println("3. Hard   (7 items)");
        System.out.println("0. Back");

        return readNumber("Enter your choice: ", 0, 3);
    }

    // রিটার্ন টাইপ MemoryChallenge (parent), কিন্তু আসল object child class-এর
    private MemoryChallenge createChallenge(int number, int level) {
        if (number == 1) {
            return new NumberMemoryChallenge(level);
        } else if (number == 2) {
            return new WordMemoryChallenge(level);
        } else if (number == 3) {
            return new ColorMemoryChallenge(level);
        }
        throw new IllegalArgumentException("Unknown challenge: " + number);
    }

    // যেকোনো challenge খেলায়। parameter-এর type parent (Polymorphism)
    private int playChallenge(MemoryChallenge challenge) {
        System.out.println();
        System.out.println("========================================");
        System.out.println(" " + challenge.getName() + " - " + challenge.getLevelName());
        System.out.println("========================================");

        challenge.generateChallenge();

        System.out.println("Remember this:");
        System.out.println();
        System.out.println("   " + challenge.getDisplayText());
        System.out.println();

        countdown(challenge.getStudySeconds());
        hideScreen();

        System.out.println(" " + challenge.getName() + " - " + challenge.getLevelName());
        String answer = readLine(challenge.getQuestionText());

        int correct = challenge.checkAnswer(answer);
        int total = challenge.getItemCount();

        System.out.println();
        System.out.println("Correct answer: " + challenge.getCorrectAnswer());
        System.out.println("Your answer   : " + answer);
        System.out.println("You got " + correct + " out of " + total + " correct.");

        if (correct == total) {
            System.out.println("Perfect! Well done.");
        } else {
            System.out.println("Good try! Keep practicing.");
        }
        return correct;
    }

    // score দেখায়; নতুন রেকর্ড হলে high score সংরক্ষণ করে
    private void showScore(Player player, MemoryChallenge challenge, int correct) {
        int score = ScoreCalculator.calculate(correct, challenge.getLevel());

        System.out.println();
        System.out.println("Score: " + correct + " x " + challenge.getLevel()
                + " (" + challenge.getLevelName() + ") = " + score);

        if (score > player.getHighScore()) {
            player.setHighScore(score);
            try {
                playerManager.saveHighScore(player);
                System.out.println("New high score!");
            } catch (IOException e) {
                System.out.println("Could not save your high score: " + e.getMessage());
            }
        }
        System.out.println("Your high score: " + player.getHighScore());
    }

    // সেরা ৫ জনকে দেখায়
    private void showLeaderboard() {
        try {
            ArrayList<Player> players = playerManager.getAllPlayers();
            Leaderboard.show(players, 5);
        } catch (IOException e) {
            System.out.println("File problem: " + e.getMessage());
        }
        System.out.println();
        System.out.println("0. Back");
        waitForBack();
    }

    // প্রতি সেকেন্ডে একই লাইনে গণনা দেখায়
    private void countdown(int seconds) {
        for (int i = seconds; i > 0; i--) {
            System.out.print("\rHiding in " + i + " second(s)...   ");
            System.out.flush();
            try {
                Thread.sleep(1000);     // 1000 মিলিসেকেন্ড = 1 সেকেন্ড অপেক্ষা
            } catch (InterruptedException e) {
                System.out.println("Countdown was interrupted.");
            }
        }
        System.out.println();
    }

    // অনেকগুলো ফাঁকা লাইন ছেপে আগের লেখা ওপরে ঠেলে দেয়
    private void hideScreen() {
        for (int i = 0; i < 40; i++) {
            System.out.println();
        }
    }

    // ---------- Instructions ও input ----------

    private void showInstructions() {
        Instructions.show();
        System.out.println();
        System.out.println("0. Back");
        waitForBack();
    }

    // 0 না লেখা পর্যন্ত অপেক্ষা করে
    private void waitForBack() {
        String input = readLine("Enter 0 to go back: ");
        while (!input.equals("0")) {
            input = readLine("Please enter 0 to go back: ");
        }
    }

    // এক লাইন লেখা নেয়; input বন্ধ হয়ে গেলে (Ctrl+Z) সুন্দরভাবে বন্ধ করে
    private String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            System.out.println();
            System.out.println("Input closed. Goodbye.");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }

    // সংখ্যা না পাওয়া পর্যন্ত আবার জিজ্ঞেস করে
    private int readNumber(String prompt) {
        while (true) {
            String text = readLine(prompt);
            try {
                return Integer.parseInt(text);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // একই নাম, কিন্তু min-max সীমা সহ (Method Overloading)
    private int readNumber(String prompt, int min, int max) {
        while (true) {
            int number = readNumber(prompt);
            if (number >= min && number <= max) {
                return number;
            }
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }
}