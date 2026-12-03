// extends = MemoryChallenge-এর সব সাধারণ জিনিস পায় (Inheritance)
public class NumberMemoryChallenge extends MemoryChallenge {

    private String digits = "";

    public NumberMemoryChallenge(int level) {
        super("Number Memory", level);   // parent-এর constructor ডাকে
    }

    // @Override = parent-এর abstract method-এর নিজের রূপ লিখছি
    @Override
    public void generateChallenge() {
        digits = "";
        for (int i = 0; i < getItemCount(); i++) {
            int number = (int) (Math.random() * 10);   // 0 থেকে 9
            digits = digits + number;
        }
    }

    // "729" দেখানো হবে "7 2 9" আকারে
    @Override
    public String getDisplayText() {
        String spaced = "";
        for (int i = 0; i < digits.length(); i++) {
            spaced = spaced + digits.charAt(i) + " ";
        }
        return spaced.trim();
    }

    @Override
    public String getQuestionText() {
        return "Enter the " + getItemCount() + " digits you saw (example: 7 2 9): ";
    }

    // প্রতিটি অবস্থানের digit আলাদাভাবে মেলায়
    @Override
    public int checkAnswer(String answer) {
        if (answer == null) {
            return 0;
        }
        String clean = answer.replace(" ", "");   // স্পেস বাদ
        int correct = 0;

        for (int i = 0; i < digits.length() && i < clean.length(); i++) {
            if (digits.charAt(i) == clean.charAt(i)) {
                correct++;
            }
        }
        return correct;
    }

    @Override
    public String getCorrectAnswer() {
        return digits;
    }
}