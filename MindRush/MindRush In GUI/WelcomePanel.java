import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class WelcomePanel extends JPanel {

    public WelcomePanel(MainWindow window) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));

        JLabel title = new JLabel("Welcome to MindRush", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        JLabel tagline = new JLabel("Train Your Memory. Challenge Your Mind.", JLabel.CENTER);

        JPanel top = new JPanel(new GridLayout(2, 1, 5, 5));
        top.add(title);
        top.add(tagline);

        JButton loginButton = new JButton("Login");
        JButton registerButton = new JButton("Register");
        JButton instructionsButton = new JButton("Instructions");
        JButton exitButton = new JButton("Exit");

        JPanel buttons = new JPanel(new GridLayout(4, 1, 10, 10));
        buttons.add(loginButton);
        buttons.add(registerButton);
        buttons.add(instructionsButton);
        buttons.add(exitButton);

        JPanel center = new JPanel(new BorderLayout());
        center.add(buttons, BorderLayout.NORTH);

        add(top, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);

        loginButton.addActionListener(e -> window.showScreen("login"));
        registerButton.addActionListener(e -> window.showScreen("register"));
        instructionsButton.addActionListener(e -> window.showScreen("instructions"));
        exitButton.addActionListener(e -> System.exit(0));
    }
}