public class TestNumber {
    public static void main(String[] args) {

        for (int level = 1; level <= 3; level++) {
            MemoryChallenge c = new NumberMemoryChallenge(level);
            c.generateChallenge();
            String plain = c.getDisplayText().replace(" ", "");

            System.out.println(c.getName() + " - " + c.getLevelName()
                    + " | items=" + c.getItemCount()
                    + " | digits shown=" + plain.length()
                    + " | study=" + c.getStudySeconds() + "s");
        }

        MemoryChallenge c = new NumberMemoryChallenge(2);
        c.generateChallenge();
        String correct = c.getCorrectAnswer();

        char other = (correct.charAt(0) == '0') ? '1' : '0';
        String oneWrong = other + correct.substring(1);

        System.out.println("Exact answer: " + c.checkAnswer(correct));
        System.out.println("With spaces: " + c.checkAnswer(c.getDisplayText()));
        System.out.println("One wrong digit: " + c.checkAnswer(oneWrong));
        System.out.println("Too short (3 digits): " + c.checkAnswer(correct.substring(0, 3)));
        System.out.println("Letters: " + c.checkAnswer("abcde"));
        System.out.println("Empty: " + c.checkAnswer(""));
        System.out.println("Null: " + c.checkAnswer(null));
        System.out.println("Extra digits: " + c.checkAnswer(correct + "99"));
    }
}