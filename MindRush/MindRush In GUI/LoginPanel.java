import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class LoginPanel extends JPanel {

    private MainWindow window;
    private JTextField usernameField = new JTextField();
    private JPasswordField passwordField = new JPasswordField();   // লিখলে ... দেখায়
    private JLabel messageLabel = new JLabel(" ", JLabel.CENTER);

    public LoginPanel(MainWindow window) {
        this.window = window;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        JLabel title = new JLabel("Login", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
        form.add(new JLabel("Username:"));
        form.add(usernameField);
        form.add(new JLabel("Password:"));
        form.add(passwordField);

        JPanel center = new JPanel(new BorderLayout());
        center.add(form, BorderLayout.NORTH);

        JButton loginButton = new JButton("Login");
        JButton backButton = new JButton("Back");

        JPanel buttons = new JPanel();
        buttons.add(loginButton);
        buttons.add(backButton);

        JPanel bottom = new JPanel(new GridLayout(2, 1, 5, 5));
        bottom.add(messageLabel);
        bottom.add(buttons);

        add(title, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        loginButton.addActionListener(e -> handleLogin());
        backButton.addActionListener(e -> {
            clearAll();
            window.showScreen("welcome");
        });
    }

    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        try {
            // আগের PlayerManager, একটি লাইনও না বদলে
            Player player = window.getPlayerManager().login(username, password);
            window.setCurrentPlayer(player);
            clearAll();
            window.showScreen("dashboard");
        } catch (IllegalArgumentException ex) {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText(ex.getMessage());
        } catch (IOException ex) {
            messageLabel.setForeground(Color.RED);
            messageLabel.setText("File problem: " + ex.getMessage());
        }
    }

    private void clearAll() {
        usernameField.setText("");
        passwordField.setText("");
        messageLabel.setText(" ");
    }
}