// abstract class = এর থেকে সরাসরি object বানানো যায় না।
// এটা শুধু বলে দেয়: প্রতিটি challenge-এ কী কী থাকতেই হবে।
public abstract class MemoryChallenge {

    private String name;
    private int level;      // 1 = Easy, 2 = Medium, 3 = Hard

    public MemoryChallenge(String name, int level) {
        if (level < 1 || level > 3) {
            throw new IllegalArgumentException("Level must be 1, 2 or 3.");
        }
        this.name = name;
        this.level = level;
    }

    // ---- abstract method: শরীর নেই, child class নিজে লিখবে ----

    // নতুন challenge তৈরি করে
    public abstract void generateChallenge();

    // player-কে যা দেখানো হবে
    public abstract String getDisplayText();

    // লুকানোর পর যে প্রশ্ন করা হবে
    public abstract String getQuestionText();

    // কয়টি item ঠিক হলো তা ফেরত দেয়
    public abstract int checkAnswer(String answer);

    // সঠিক উত্তর (ফলাফলে দেখানোর জন্য)
    public abstract String getCorrectAnswer();

    // ---- সাধারণ method: সব child class এগুলো সরাসরি পায় ----

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public String getLevelName() {
        if (level == 1) {
            return "Easy";
        } else if (level == 2) {
            return "Medium";
        } else {
            return "Hard";
        }
    }

    // Easy 3, Medium 5, Hard 7
    public int getItemCount() {
        return 1 + level * 2;
    }

    // প্রতি item-এর জন্য 2 সেকেন্ড: Easy 6, Medium 10, Hard 14
    public int getStudySeconds() {
        return getItemCount() * 2;
    }
}