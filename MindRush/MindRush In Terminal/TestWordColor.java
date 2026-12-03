public class TestWordColor {

    // array-র অংশগুলো separator দিয়ে জুড়ে একটি লেখা বানায়
    private static String join(String[] parts, String separator) {
        String result = "";
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                result = result + separator;
            }
            result = result + parts[i];
        }
        return result;
    }

    // একই ধরনের একটি নতুন array বানায় (copy)
    private static String[] copy(String[] original) {
        String[] result = new String[original.length];
        for (int i = 0; i < original.length; i++) {
            result[i] = original[i];
        }
        return result;
    }

    public static void main(String[] args) {

        // ================= Word Memory =================
        System.out.println("--- Word Memory ---");

        for (int level = 1; level <= 3; level++) {
            MemoryChallenge c = new WordMemoryChallenge(level);
            c.generateChallenge();
            String[] shown = c.getCorrectAnswer().split(" ");

            boolean unique = true;
            for (int i = 0; i < shown.length; i++) {
                for (int j = i + 1; j < shown.length; j++) {
                    if (shown[i].equals(shown[j])) {
                        unique = false;
                    }
                }
            }

            System.out.println(c.getName() + " - " + c.getLevelName()
                    + " | items=" + c.getItemCount()
                    + " | words=" + shown.length
                    + " | unique=" + unique
                    + " | study=" + c.getStudySeconds() + "s");
        }

        MemoryChallenge w = new WordMemoryChallenge(2);
        w.generateChallenge();
        String[] t = w.getCorrectAnswer().split(" ");
        String exact = join(t, " ");

        String[] changed = copy(t);
        changed[0] = "zzzz";

        System.out.println("Exact: " + w.checkAnswer(exact));
        System.out.println("Uppercase: " + w.checkAnswer(exact.toUpperCase()));
        System.out.println("With commas: " + w.checkAnswer(join(t, ", ")));
        System.out.println("Extra spaces: " + w.checkAnswer("  " + join(t, "    ") + "  "));
        System.out.println("One wrong: " + w.checkAnswer(join(changed, " ")));
        System.out.println("Too few: " + w.checkAnswer(t[0] + " " + t[1]));
        System.out.println("Extra words: " + w.checkAnswer(exact + " extra"));
        System.out.println("Empty: " + w.checkAnswer(""));
        System.out.println("Null: " + w.checkAnswer(null));
        System.out.println("Only commas: " + w.checkAnswer(",,,"));
        System.out.println("Garbage: " + w.checkAnswer("xyz abc"));

        // ================= Color Memory =================
        System.out.println();
        System.out.println("--- Color Memory ---");

        String[] allColors = {"red", "green", "blue", "yellow", "orange", "purple"};

        for (int level = 1; level <= 3; level++) {
            boolean valid = true;
            int count = 0;

            for (int round = 0; round < 200; round++) {
                MemoryChallenge c = new ColorMemoryChallenge(level);
                c.generateChallenge();
                String[] parts = c.getCorrectAnswer().split(" ");
                count = parts.length;

                if (parts.length != c.getItemCount()) {
                    valid = false;
                }
                for (int i = 0; i < parts.length; i++) {
                    boolean found = false;
                    for (int j = 0; j < allColors.length; j++) {
                        if (parts[i].equals(allColors[j])) {
                            found = true;
                        }
                    }
                    if (!found) {
                        valid = false;
                    }
                }
            }

            MemoryChallenge info = new ColorMemoryChallenge(level);
            System.out.println(info.getName() + " - " + info.getLevelName()
                    + " | items=" + info.getItemCount()
                    + " | colors=" + count
                    + " | valid(200 rounds)=" + valid
                    + " | study=" + info.getStudySeconds() + "s");
        }

        MemoryChallenge k = new ColorMemoryChallenge(2);
        k.generateChallenge();
        String[] u = k.getCorrectAnswer().split(" ");
        String exactColors = join(u, " ");

        String[] changedColors = copy(u);
        if (u[0].equals("red")) {
            changedColors[0] = "green";
        } else {
            changedColors[0] = "red";
        }

        System.out.println("Exact: " + k.checkAnswer(exactColors));
        System.out.println("Uppercase: " + k.checkAnswer(exactColors.toUpperCase()));
        System.out.println("With commas: " + k.checkAnswer(join(u, ", ")));
        System.out.println("Extra spaces: " + k.checkAnswer("  " + join(u, "    ") + "  "));
        System.out.println("One wrong: " + k.checkAnswer(join(changedColors, " ")));
        System.out.println("Too few: " + k.checkAnswer(u[0] + " " + u[1]));
        System.out.println("Extra colors: " + k.checkAnswer(exactColors + " red"));
        System.out.println("Empty: " + k.checkAnswer(""));
        System.out.println("Null: " + k.checkAnswer(null));
        System.out.println("Only commas: " + k.checkAnswer(",,,"));
        System.out.println("Garbage: " + k.checkAnswer("xyz abc"));
    }
}