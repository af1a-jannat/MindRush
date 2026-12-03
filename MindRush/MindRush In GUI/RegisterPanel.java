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

public class RegisterPanel extends JPanel {

    private MainWindow window;
    private JTextField usernameField = new JTextField();
    private JPasswordField passwordField = new JPasswordField();
    private JPasswordField confirmField = new JPasswordField();
    private JLabel messageLabel = new JLabel(" ", JLabel.CENTER);

    public RegisterPanel(MainWindow window) {
        this.window = window;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));

        JLabel title = new JLabel("Register", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        JLabel hint1 = new JLabel("Password: at least 6 characters, with a letter and a digit.", JLabel.CENTER);
        JLabel hint2 = new JLabel("Symbols like @ # $ are allowed.", JLabel.CENTER);

        JPanel top = new JPanel(new GridLayout(3, 1, 5, 5));
        top.add(title);
        top.add(hint1);
        top.add(hint2);

        JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));
        form.add(new JLabel("Username:"));
        form.add(usernameField);
        form.add(new JLabel("Password:"));
        form.add(passwordField);
        form.add(new JLabel("Confirm password:"));
        form.add(confirmField);

        JPanel center = new JPanel(new BorderLayout());
        center.add(form, BorderLayout.NORTH);

        JButton registerButton = new JButton("Register");
        JButton backButton = new JButton("Back");

        JPanel buttons = new JPanel();
        buttons.add(registerButton);
        buttons.add(backButton);

        JPanel bottom = new JPanel(new GridLayout(2, 1, 5, 5));
        bottom.add(messageLabel);
        bottom.add(buttons);

        add(top, BorderLayout.NORTH);
        add(center, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        registerButton.addActionListener(e -> handleRegister());
        backButton.addActionListener(e -> {
            clearFields();
            messageLabel.setText(" ");
            window.showScreen("welcome");
        });
    }

    private void handleRegister() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirm = new String(confirmField.getPassword());

        if (!password.equals(confirm)) {
            showError("Passwords do not match.");
            return;
        }

        try {
            window.getPlayerManager().register(username, password);
            clearFields();
            messageLabel.setForeground(new Color(0, 130, 0));    // সবুজ
            messageLabel.setText("Account created! You can now log in.");
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage());
        } catch (IOException ex) {
            showError("File problem: " + ex.getMessage());
        }
    }

    private void showError(String message) {
        messageLabel.setForeground(Color.RED);
        messageLabel.setText(message);
    }

    private void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
        confirmField.setText("");
    }
}