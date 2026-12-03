import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class DashboardPanel extends JPanel {

    private MainWindow window;
    private JLabel welcomeLabel = new JLabel("", JLabel.CENTER);
    private JLabel scoreLabel = new JLabel("", JLabel.CENTER);

    public DashboardPanel(MainWindow window) {
        this.window = window;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));

        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel top = new JPanel(new GridLayout(2, 1, 5, 5));
        top.add(welcomeLabel);
        top.add(scoreLabel);

        JButton playButton = new JButton("Play a Challenge");
        JButton leaderboardButton = new JButton("Leaderboard");
        JButton instructionsButton = new JButton("Instructions");
        JButton logoutButton = new JButton("Logout");

        JPanel buttons = new JPanel(new GridLayout(4, 1, 10, 10));
        buttons.add(playButton);
        buttons.add(leaderboardButton);
        buttons.add(instructionsButton);
        buttons.add(logoutButton);

        JPanel center = new JPanel(new BorderLayout());
        center.add(buttons, BorderLayout.NORTH);

        add(top, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);

        // JOptionPane = ছোট বার্তার বাক্স (dialog)
                playButton.addActionListener(e -> window.showScreen("select"));
        leaderboardButton.addActionListener(e -> window.showScreen("leaderboard"));
        instructionsButton.addActionListener(e -> window.showScreen("instructions"));
        logoutButton.addActionListener(e -> {
            window.setCurrentPlayer(null);
            window.showScreen("welcome");
        });
    }

    // এই পর্দা দেখানোর আগে নাম ও high score আপডেট করে
    public void refresh() {
        Player player = window.getCurrentPlayer();
        if (player != null) {
            welcomeLabel.setText("Dashboard - Welcome, " + player.getUsername());
            scoreLabel.setText("Your high score: " + player.getHighScore());
        }
    }
}