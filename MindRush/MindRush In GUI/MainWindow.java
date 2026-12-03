import java.awt.CardLayout;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class MainWindow extends JFrame {

    private CardLayout cards = new CardLayout();
    private JPanel container = new JPanel(cards);

    private PlayerManager playerManager;
    private Player currentPlayer;
    private MemoryChallenge currentChallenge;     // যে challenge খেলা হবে

    private DashboardPanel dashboardPanel;
    private LeaderboardPanel leaderboardPanel;
    private GamePanel gamePanel;

    private String currentScreen = "welcome";
    private String previousScreen = "welcome";

    public MainWindow(PlayerManager playerManager) {
        super("MindRush");
        this.playerManager = playerManager;

        dashboardPanel = new DashboardPanel(this);
        leaderboardPanel = new LeaderboardPanel(this);
        gamePanel = new GamePanel(this);

        container.add(new WelcomePanel(this), "welcome");
        container.add(new LoginPanel(this), "login");
        container.add(new RegisterPanel(this), "register");
        container.add(dashboardPanel, "dashboard");
        container.add(new InstructionsPanel(this), "instructions");
        container.add(leaderboardPanel, "leaderboard");
        container.add(new SelectPanel(this), "select");
        container.add(gamePanel, "game");

        add(container);
        setSize(520, 480);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        showScreen("welcome");
    }

    // নামে নামে পর্দা বদলায় এবং আগের পর্দার নাম মনে রাখে
    public void showScreen(String name) {
        previousScreen = currentScreen;
        currentScreen = name;

        if (name.equals("dashboard")) {
            dashboardPanel.refresh();
        }
        if (name.equals("leaderboard")) {
            leaderboardPanel.refresh();
        }
        if (name.equals("game")) {
            gamePanel.startRound();
        }
        cards.show(container, name);
    }

    // আগের পর্দায় ফেরে
    public void goBack() {
        showScreen(previousScreen);
    }

    public PlayerManager getPlayerManager() {
        return playerManager;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public void setCurrentPlayer(Player player) {
        this.currentPlayer = player;
    }

    public MemoryChallenge getCurrentChallenge() {
        return currentChallenge;
    }

    public void setCurrentChallenge(MemoryChallenge challenge) {
        this.currentChallenge = challenge;
    }
}