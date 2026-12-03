import java.awt.BorderLayout;
import java.awt.Font;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class LeaderboardPanel extends JPanel {

    private MainWindow window;
    private JTextArea listArea = new JTextArea();

    public LeaderboardPanel(MainWindow window) {
        this.window = window;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 60, 20, 60));

        JLabel title = new JLabel("Leaderboard (Top 5)", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        listArea.setEditable(false);
        listArea.setFont(new Font("Monospaced", Font.PLAIN, 18));
        listArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton backButton = new JButton("Back");
        JPanel bottom = new JPanel();
        bottom.add(backButton);

        add(title, BorderLayout.NORTH);
        add(listArea, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        backButton.addActionListener(e -> window.showScreen("dashboard"));
    }

    // এই পর্দা দেখানোর আগে file থেকে নতুন করে সাজিয়ে নেয়
    public void refresh() {
        try {
            ArrayList<Player> players = window.getPlayerManager().getAllPlayers();
            ArrayList<Player> top = Leaderboard.getTop(players, 5);   // আগের Leaderboard class

            String text = "";
            int shown = 0;
            for (int i = 0; i < top.size(); i++) {
                Player p = top.get(i);
                if (p.getHighScore() > 0) {
                    shown++;
                    text = text + shown + ". " + p.getUsername() + " - " + p.getHighScore() + "\n";
                }
            }

            if (shown == 0) {
                text = "No scores yet. Be the first!";
            }
            listArea.setText(text);

        } catch (IOException e) {
            listArea.setText("File problem: " + e.getMessage());
        }
    }
}