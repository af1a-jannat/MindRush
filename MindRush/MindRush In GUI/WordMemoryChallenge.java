import java.util.ArrayList;
import java.util.Collections;

public class WordMemoryChallenge extends MemoryChallenge {

    // এই তালিকা থেকে শব্দ বাছা হবে
    private String[] wordList = {
        "apple", "river", "chair", "tiger", "house",
        "cloud", "bread", "stone", "plant", "music",
        "light", "water", "table", "smile", "horse",
        "beach", "clock", "dream", "flame", "bottle"
    };

    // এই round-এর শব্দগুলো
    private ArrayList<String> words = new ArrayList<>();

    public WordMemoryChallenge(int level) {
        super("Word Memory", level);
    }

    @Override
    public void generateChallenge() {
        // পুরো তালিকা একটা ArrayList-এ নিয়ে এলোমেলো করি
        ArrayList<String> pool = new ArrayList<>();
        for (int i = 0; i < wordList.length; i++) {
            pool.add(wordList[i]);
        }
        Collections.shuffle(pool);

        // প্রথম কয়েকটি শব্দ নিই (এলোমেলো করা হয়েছে, তাই কোনো শব্দ দুবার আসবে না)
        words.clear();
        for (int i = 0; i < getItemCount(); i++) {
            words.add(pool.get(i));
        }
    }

    @Override
    public String getDisplayText() {
        String text = "";
        for (int i = 0; i < words.size(); i++) {
            if (i > 0) {
                text = text + "   ";
            }
            text = text + words.get(i);
        }
        return text;
    }

    @Override
    public String getQuestionText() {
        return "Enter the " + getItemCount() + " words in order, separated by spaces: ";
    }

    // প্রতিটি অবস্থানের শব্দ আলাদাভাবে মেলায়
    @Override
    public int checkAnswer(String answer) {
        if (answer == null) {
            return 0;
        }

        String clean = answer.replace(",", " ").trim();   // কমাকে স্পেস বানাই
        if (clean.isEmpty()) {
            return 0;
        }

        String[] given = clean.split("\\s+");    // এক বা একাধিক স্পেসে ভাঙি
        int correct = 0;

        for (int i = 0; i < words.size() && i < given.length; i++) {
            if (words.get(i).equalsIgnoreCase(given[i])) {
                correct++;
            }
        }
        return correct;
    }

    @Override
    public String getCorrectAnswer() {
        String text = "";
        for (int i = 0; i < words.size(); i++) {
            if (i > 0) {
                text = text + " ";
            }
            text = text + words.get(i);
        }
        return text;
    }
}