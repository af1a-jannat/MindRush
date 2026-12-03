import java.io.IOException;
import java.util.ArrayList;

public class TestScore {

    private static int passed = 0;
    private static int failed = 0;

    // আসল মান আর প্রত্যাশিত মান মেলায় এবং PASS/FAIL ছাপে
    private static void check(String label, int actual, int expected) {
        if (actual == expected) {
            passed++;
            System.out.println("PASS | " + label + " = " + actual);
        } else {
            failed++;
            System.out.println("FAIL | " + label + " expected " + expected
                    + " but got " + actual);
        }
    }

    public static void main(String[] args) {

        // ---- Score-এর সূত্র ----
        check("Easy, 3 correct", ScoreCalculator.calculate(3, 1), 3);
        check("Medium, 4 correct", ScoreCalculator.calculate(4, 2), 8);
        check("Hard, 7 correct", ScoreCalculator.calculate(7, 3), 21);
        check("Hard, 0 correct", ScoreCalculator.calculate(0, 3), 0);
        check("Easy, 0 correct", ScoreCalculator.calculate(0, 1), 0);
        check("Medium, 5 correct", ScoreCalculator.calculate(5, 2), 10);

        // ---- Leaderboard ----
        ArrayList<Player> list = new ArrayList<>();
        list.add(new Player("a", "pass12", 5));
        list.add(new Player("b", "pass12", 20));
        list.add(new Player("c", "pass12", 0));
        list.add(new Player("d", "pass12", 12));
        list.add(new Player("e", "pass12", 8));
        list.add(new Player("f", "pass12", 15));
        list.add(new Player("g", "pass12", 3));

        ArrayList<Player> top = Leaderboard.getTop(list, 5);

        check("Top list size", top.size(), 5);
        check("1st place score", top.get(0).getHighScore(), 20);
        check("2nd place score", top.get(1).getHighScore(), 15);
        check("3rd place score", top.get(2).getHighScore(), 12);
        check("4th place score", top.get(3).getHighScore(), 8);
        check("5th place score", top.get(4).getHighScore(), 5);
        check("Original list not changed", list.get(0).getHighScore(), 5);

        ArrayList<Player> empty = new ArrayList<>();
        check("Top of empty list", Leaderboard.getTop(empty, 5).size(), 0);

        ArrayList<Player> two = new ArrayList<>();
        two.add(new Player("x", "pass12", 4));
        two.add(new Player("y", "pass12", 9));
        check("Top 5 of 2 players", Leaderboard.getTop(two, 5).size(), 2);

        // ---- High score file-এ সংরক্ষণ ----
        FileHandler fh = new FileHandler("test_score_players.txt");
        PlayerManager pm = new PlayerManager(fh);

        try {
            fh.writeLines(new ArrayList<String>());
            pm.register("afia", "abc123");
            pm.register("rahim", "abc123");

            Player afia = pm.login("afia", "abc123");
            afia.setHighScore(8);
            pm.saveHighScore(afia);

            ArrayList<Player> all = pm.getAllPlayers();
            check("Players in file", all.size(), 2);

            int saved = -1;
            for (int i = 0; i < all.size(); i++) {
                if (all.get(i).getUsername().equals("afia")) {
                    saved = all.get(i).getHighScore();
                }
            }
            check("Saved high score", saved, 8);

            Player again = pm.login("afia", "abc123");
            check("High score after login", again.getHighScore(), 8);

        } catch (IllegalArgumentException e) {
            failed++;
            System.out.println("FAIL | unexpected: " + e.getMessage());
        } catch (IOException e) {
            failed++;
            System.out.println("FAIL | file problem: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Passed: " + passed + " | Failed: " + failed);
    }
}