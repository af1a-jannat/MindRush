public class Player {

    // private = বাইরে থেকে সরাসরি বদলানো যাবে না
    private String username;
    private String password;
    private int highScore;

    // Constructor 1: নতুন player, high score 0
    public Player(String username, String password) {
        this.username = username;
        this.password = password;
        this.highScore = 0;
    }

    // Constructor 2: file থেকে পড়া player, high score সহ
    public Player(String username, String password, int highScore) {
        this.username = username;
        this.password = password;
        this.highScore = highScore;
    }

    // Getter: মান পড়ার জন্য
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getHighScore() {
        return highScore;
    }

    // Setter: মান বদলানোর জন্য (ঋণাত্মক সংখ্যা নেওয়া হবে না)
    public void setHighScore(int highScore) {
        if (highScore >= 0) {
            this.highScore = highScore;
        }
    }

    // file-এ লেখার জন্য এক লাইন: username|password|highScore
    public String toFileLine() {
        return username + "|" + password + "|" + highScore;
    }
}
