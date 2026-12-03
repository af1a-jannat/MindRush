import java.util.ArrayList;

public class Leaderboard {

    // সবচেয়ে বেশি high score-ওয়ালা কয়েকজনকে বেছে দেয় (বেশি থেকে কম ক্রমে)
    public static ArrayList<Player> getTop(ArrayList<Player> players, int count) {

        // আসল তালিকা না বদলে একটি কপির ওপর কাজ করি
        ArrayList<Player> sorted = new ArrayList<>(players);

        // Bubble sort: পাশাপাশি দুজনকে তুলনা করে, ছোটটি পেছনে পাঠায়
        for (int i = 0; i < sorted.size() - 1; i++) {
            for (int j = 0; j < sorted.size() - 1 - i; j++) {
                Player first = sorted.get(j);
                Player second = sorted.get(j + 1);

                if (first.getHighScore() < second.getHighScore()) {
                    sorted.set(j, second);
                    sorted.set(j + 1, first);
                }
            }
        }

        // প্রথম 'count' জনকে নিই
        ArrayList<Player> top = new ArrayList<>();
        for (int i = 0; i < sorted.size() && i < count; i++) {
            top.add(sorted.get(i));
        }
        return top;
    }

    // সেরা কয়েকজনকে পর্দায় দেখায় (যার score 0, তাকে দেখায় না)
    public static void show(ArrayList<Player> players, int count) {
        ArrayList<Player> top = getTop(players, count);

        System.out.println();
        System.out.println("--- Leaderboard (Top " + count + ") ---");

        int shown = 0;
        for (int i = 0; i < top.size(); i++) {
            Player p = top.get(i);
            if (p.getHighScore() > 0) {
                shown++;
                System.out.println(shown + ". " + p.getUsername() + " - " + p.getHighScore());
            }
        }

        if (shown == 0) {
            System.out.println("No scores yet. Be the first!");
        }
    }
}