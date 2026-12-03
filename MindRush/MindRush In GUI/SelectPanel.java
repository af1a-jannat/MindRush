import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class SelectPanel extends JPanel {

    private MainWindow window;

    // true = শুরুতে এটি বাছা থাকবে
    private JRadioButton numberButton = new JRadioButton("Number Memory", true);
    private JRadioButton wordButton = new JRadioButton("Word Memory");
    private JRadioButton colorButton = new JRadioButton("Color Memory");

    private JRadioButton easyButton = new JRadioButton("Easy (3 items)", true);
    private JRadioButton mediumButton = new JRadioButton("Medium (5 items)");
    private JRadioButton hardButton = new JRadioButton("Hard (7 items)");

    public SelectPanel(MainWindow window) {
        this.window = window;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 80, 20, 80));

        JLabel title = new JLabel("Select a Challenge", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        // একই group-এ থাকলে একবারে একটিই বাছা যায়
        ButtonGroup challengeGroup = new ButtonGroup();
        challengeGroup.add(numberButton);
        challengeGroup.add(wordButton);
        challengeGroup.add(colorButton);

        ButtonGroup levelGroup = new ButtonGroup();
        levelGroup.add(easyButton);
        levelGroup.add(mediumButton);
        levelGroup.add(hardButton);

        JPanel challengePanel = new JPanel(new GridLayout(3, 1, 5, 5));
        challengePanel.setBorder(BorderFactory.createTitledBorder("Challenge"));
        challengePanel.add(numberButton);
        challengePanel.add(wordButton);
        challengePanel.add(colorButton);

        JPanel levelPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        levelPanel.setBorder(BorderFactory.createTitledBorder("Difficulty"));
        levelPanel.add(easyButton);
        levelPanel.add(mediumButton);
        levelPanel.add(hardButton);

        JPanel center = new JPanel(new GridLayout(2, 1, 10, 10));
        center.add(challengePanel);
        center.add(levelPanel);

        JButton startButton = new JButton("Start");
        JButton backButton = new JButton("Back");
        JPanel bottom = new JPanel();
        bottom.add(startButton);
        bottom.add(backButton);

        add(title, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        startButton.addActionListener(e -> handleStart());
        backButton.addActionListener(e -> window.showScreen("dashboard"));
    }

       // বাছাই অনুযায়ী challenge বানিয়ে খেলার পর্দা খোলে
    private void handleStart() {
        int level = 1;                       // Easy
        if (mediumButton.isSelected()) {
            level = 2;
        } else if (hardButton.isSelected()) {
            level = 3;
        }

        // variable-এর type parent (MemoryChallenge), কিন্তু ভেতরে child object (Polymorphism)
        MemoryChallenge challenge;
        if (wordButton.isSelected()) {
            challenge = new WordMemoryChallenge(level);
        } else if (colorButton.isSelected()) {
            challenge = new ColorMemoryChallenge(level);
        } else {
            challenge = new NumberMemoryChallenge(level);
        }

        window.setCurrentChallenge(challenge);
        window.showScreen("game");
    } 
}