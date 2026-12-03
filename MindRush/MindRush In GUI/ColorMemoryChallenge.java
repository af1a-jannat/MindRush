public class ColorMemoryChallenge extends MemoryChallenge {

    private String[] colorList = {"red", "green", "blue", "yellow", "orange", "purple"};

    // এই round-এর রংগুলো
    private String[] chosen = new String[0];

    public ColorMemoryChallenge(int level) {
        super("Color Memory", level);
    }

    @Override
    public void generateChallenge() {
        chosen = new String[getItemCount()];

        for (int i = 0; i < chosen.length; i++) {
            // 0 থেকে (রঙের সংখ্যা - 1) এর মধ্যে এলোমেলো নম্বর; রং আবার আসতে পারে
            int index = (int) (Math.random() * colorList.length);
            chosen[i] = colorList[index];
        }
    }

    // "red" দেখানো হবে "RED" আকারে
    @Override
    public String getDisplayText() {
        String text = "";
        for (int i = 0; i < chosen.length; i++) {
            if (i > 0) {
                text = text + "   ";
            }
            text = text + chosen[i].toUpperCase();
        }
        return text;
    }

    @Override
    public String getQuestionText() {
        return "Enter the " + getItemCount() + " colors in order, separated by spaces\n"
                + "(red, green, blue, yellow, orange, purple): ";
    }

    // প্রতিটি অবস্থানের রং আলাদাভাবে মেলায়
    @Override
    public int checkAnswer(String answer) {
        if (answer == null) {
            return 0;
        }

        String clean = answer.replace(",", " ").trim();
        if (clean.isEmpty()) {
            return 0;
        }

        String[] given = clean.split("\\s+");
        int correct = 0;

        for (int i = 0; i < chosen.length && i < given.length; i++) {
            if (chosen[i].equalsIgnoreCase(given[i])) {
                correct++;
            }
        }
        return correct;
    }

    @Override
    public String getCorrectAnswer() {
        String text = "";
        for (int i = 0; i < chosen.length; i++) {
            if (i > 0) {
                text = text + " ";
            }
            text = text + chosen[i];
        }
        return text;
    }

        // GUI-র জন্য: এই round-এর রঙের নামগুলো দেয় (ছোট হাতের অক্ষরে)
    public String[] getChosenColors() {
        return chosen;
    }
}

