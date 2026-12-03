import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.Timer;

public class GamePanel extends JPanel {

    private MainWindow window;
    private MemoryChallenge challenge;
    private Player player;

    // এই পর্দার তিনটি ধাপ একই জায়গায় জমা থাকে, একবারে একটি দেখা যায়
    private CardLayout steps = new CardLayout();
    private JPanel stepsPanel = new JPanel(steps);

    // ধাপ 1: মনে রাখার পর্দা
    private JLabel studyTitle = new JLabel("", JLabel.CENTER);
    private JLabel contentLabel = new JLabel("", JLabel.CENTER);   // লেখা দেখানোর জন্য
    private JLabel countdownLabel = new JLabel("", JLabel.CENTER);

    // তথ্যের জায়গায় দুটির একটি দেখায়: "text" (লেখা) অথবা "colors" (রঙিন বর্গ)
    private CardLayout contentCards = new CardLayout();
    private JPanel contentPanel = new JPanel(contentCards);
    private JPanel colorPanel = new JPanel();                       // রঙিন বর্গ এখানে বসে
    private JPanel colorHolder = new JPanel(new GridBagLayout());   // colorPanel-কে মাঝখানে রাখে

    // ধাপ 2: উত্তর দেওয়ার পর্দা
    private JLabel answerTitle = new JLabel("", JLabel.CENTER);
    private JLabel questionLabel = new JLabel("", JLabel.CENTER);
    private JTextField answerField = new JTextField();

    // ধাপ 3: ফলাফলের পর্দা
    private JTextArea resultArea = new JTextArea();

    private Timer timer;        // প্রতি সেকেন্ডে একটি event পাঠায়
    private int secondsLeft;    // কত সেকেন্ড বাকি

    public GamePanel(MainWindow window) {
        this.window = window;

        // ---------- ধাপ 1: মনে রাখা ----------
        JPanel studyPanel = new JPanel(new BorderLayout(10, 10));
        studyPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        studyTitle.setFont(new Font("Arial", Font.BOLD, 24));
        JLabel remember = new JLabel("Remember this:", JLabel.CENTER);
        contentLabel.setFont(new Font("Arial", Font.BOLD, 26));
        countdownLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel studyTop = new JPanel(new GridLayout(2, 1, 5, 5));
        studyTop.add(studyTitle);
        studyTop.add(remember);

        // তথ্যের জায়গায় লেখা বা রং, দুটির যেকোনোটি দেখানো যায়
        colorHolder.add(colorPanel);
        contentPanel.add(contentLabel, "text");
        contentPanel.add(colorHolder, "colors");

        JButton quitButton = new JButton("Quit round");
        JPanel quitPanel = new JPanel();
        quitPanel.add(quitButton);

        JPanel studyBottom = new JPanel(new GridLayout(2, 1, 5, 5));
        studyBottom.add(countdownLabel);
        studyBottom.add(quitPanel);

        studyPanel.add(studyTop, BorderLayout.NORTH);
        studyPanel.add(contentPanel, BorderLayout.CENTER);
        studyPanel.add(studyBottom, BorderLayout.SOUTH);

        // ---------- ধাপ 2: উত্তর ----------
        JPanel answerPanel = new JPanel(new BorderLayout(10, 10));
        answerPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        answerTitle.setFont(new Font("Arial", Font.BOLD, 24));
        questionLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel answerCenter = new JPanel(new BorderLayout(10, 10));
        answerCenter.add(questionLabel, BorderLayout.CENTER);
        answerCenter.add(answerField, BorderLayout.SOUTH);

        JButton submitButton = new JButton("Submit");
        JPanel submitPanel = new JPanel();
        submitPanel.add(submitButton);

        answerPanel.add(answerTitle, BorderLayout.NORTH);
        answerPanel.add(answerCenter, BorderLayout.CENTER);
        answerPanel.add(submitPanel, BorderLayout.SOUTH);

        // ---------- ধাপ 3: ফলাফল ----------
        JPanel resultPanel = new JPanel(new BorderLayout(10, 10));
        resultPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel resultTitle = new JLabel("Result", JLabel.CENTER);
        resultTitle.setFont(new Font("Arial", Font.BOLD, 24));

        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 15));
        resultArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton againButton = new JButton("Play Again");
        JButton dashboardButton = new JButton("Dashboard");
        JPanel resultButtons = new JPanel();
        resultButtons.add(againButton);
        resultButtons.add(dashboardButton);

        resultPanel.add(resultTitle, BorderLayout.NORTH);
        resultPanel.add(resultArea, BorderLayout.CENTER);
        resultPanel.add(resultButtons, BorderLayout.SOUTH);

        // তিনটি ধাপকে নাম দিয়ে stepsPanel-এ রাখি
        stepsPanel.add(studyPanel, "study");
        stepsPanel.add(answerPanel, "answer");
        stepsPanel.add(resultPanel, "result");

        setLayout(new BorderLayout());
        add(stepsPanel, BorderLayout.CENTER);

        // ---------- Timer ----------
        // প্রতি 1000 মিলিসেকেন্ডে tick() চলবে
        timer = new Timer(1000, e -> tick());

        // ---------- button চাপলে যা ঘটবে ----------
        quitButton.addActionListener(e -> {
            timer.stop();
            window.showScreen("dashboard");
        });
        submitButton.addActionListener(e -> submitAnswer());
        answerField.addActionListener(e -> submitAnswer());    // Enter চাপলেও জমা হবে
        againButton.addActionListener(e -> window.showScreen("select"));
        dashboardButton.addActionListener(e -> window.showScreen("dashboard"));
    }

    // নতুন round শুরু করে (পর্দা দেখানোর সময় MainWindow এটা ডাকে)
    public void startRound() {
        timer.stop();

        challenge = window.getCurrentChallenge();
        player = window.getCurrentPlayer();
        challenge.generateChallenge();

        String name = challenge.getName() + " - " + challenge.getLevelName();
        studyTitle.setText(name);
        answerTitle.setText(name);

        // instanceof = এই object কি আসলে ColorMemoryChallenge?
        if (challenge instanceof ColorMemoryChallenge) {
            // (ColorMemoryChallenge) = parent-এর variable থেকে child-এর method ডাকার জন্য cast
            ColorMemoryChallenge colorChallenge = (ColorMemoryChallenge) challenge;
            showColors(colorChallenge.getChosenColors());
        } else {
            // শব্দ ও সংখ্যা লেখায় দেখাই (HTML-এর <br> = নতুন লাইন)
            String shown = challenge.getDisplayText().replace("   ", "<br>");
            contentLabel.setText("<html><div style='text-align: center;'>" + shown + "</div></html>");
            contentCards.show(contentPanel, "text");
        }

        secondsLeft = challenge.getStudySeconds();
        countdownLabel.setText("Hiding in " + secondsLeft + " second(s)...");

        steps.show(stepsPanel, "study");
        timer.start();
    }

    // রঙের নামের তালিকা থেকে রঙিন বর্গ বানিয়ে দেখায়
    private void showColors(String[] names) {
        colorPanel.removeAll();                                    // আগের বর্গ মুছি
        colorPanel.setLayout(new GridLayout(1, names.length, 8, 8));

        for (int i = 0; i < names.length; i++) {
            JPanel box = new JPanel();
            box.setBackground(colorFromName(names[i]));
            box.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
            colorPanel.add(box);
        }

        // প্রতি বর্গ 54 চওড়া, মাঝে 8 ফাঁক, উচ্চতা 70
        int width = names.length * 54 + (names.length - 1) * 8;
        colorPanel.setPreferredSize(new Dimension(width, 70));

        colorPanel.revalidate();                                   // নতুন করে সাজাও
        colorPanel.repaint();                                      // নতুন করে আঁকো
        contentCards.show(contentPanel, "colors");
    }

    // রঙের নাম থেকে আসল রং (java.awt.Color) বানায়
    private Color colorFromName(String name) {
        if (name.equals("red")) {
            return new Color(220, 20, 60);
        } else if (name.equals("green")) {
            return new Color(0, 170, 0);
        } else if (name.equals("blue")) {
            return new Color(30, 80, 220);
        } else if (name.equals("yellow")) {
            return new Color(255, 215, 0);
        } else if (name.equals("orange")) {
            return new Color(255, 140, 0);
        } else if (name.equals("purple")) {
            return new Color(128, 0, 128);
        }
        return Color.GRAY;      // অচেনা নাম হলে ধূসর
    }

    // প্রতি সেকেন্ডে একবার চলে
    private void tick() {
        secondsLeft--;

        if (secondsLeft <= 0) {
            timer.stop();
            showAnswerStep();
        } else {
            countdownLabel.setText("Hiding in " + secondsLeft + " second(s)...");
        }
    }

    // তথ্য লুকিয়ে উত্তরের ঘর দেখায়
    private void showAnswerStep() {
        // রঙিন বর্গ ও লেখা দুটোই মুছে ফেলি, যাতে আর দেখা না যায়
        colorPanel.removeAll();
        colorPanel.revalidate();
        colorPanel.repaint();
        contentLabel.setText(" ");
        contentCards.show(contentPanel, "text");

        String question = challenge.getQuestionText().replace("\n", "<br>");
        questionLabel.setText("<html><div style='text-align: center;'>" + question + "</div></html>");

        answerField.setText("");
        steps.show(stepsPanel, "answer");
        answerField.requestFocusInWindow();    // কার্সর সরাসরি লেখার ঘরে
    }

    // উত্তর মেলায়, score হিসাব করে, high score সংরক্ষণ করে
    private void submitAnswer() {
        String answer = answerField.getText().trim();

        int correct = challenge.checkAnswer(answer);
        int total = challenge.getItemCount();
        int score = ScoreCalculator.calculate(correct, challenge.getLevel());

        String text = "Correct answer: " + challenge.getCorrectAnswer() + "\n"
                + "Your answer   : " + answer + "\n\n"
                + "You got " + correct + " out of " + total + " correct.\n";

        if (correct == total) {
            text = text + "Perfect! Well done.\n";
        } else {
            text = text + "Good try! Keep practicing.\n";
        }

        text = text + "\nScore: " + correct + " x " + challenge.getLevel()
                + " (" + challenge.getLevelName() + ") = " + score + "\n";

        if (score > player.getHighScore()) {
            player.setHighScore(score);
            try {
                window.getPlayerManager().saveHighScore(player);
                text = text + "New high score!\n";
            } catch (IOException e) {
                text = text + "Could not save your high score: " + e.getMessage() + "\n";
            }
        }
        text = text + "Your high score: " + player.getHighScore();

        resultArea.setText(text);
        steps.show(stepsPanel, "result");
    }
}