import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class InstructionsPanel extends JPanel {

    public InstructionsPanel(MainWindow window) {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        JLabel title = new JLabel("Instructions", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));

        // JTextArea = অনেক লাইনের লেখা দেখানোর ঘর
        JTextArea text = new JTextArea();
        text.setEditable(false);          // user বদলাতে পারবে না
        text.setLineWrap(true);           // লাইন বড় হলে ভেঙে নিচে নামে
        text.setWrapStyleWord(true);      // শব্দের মাঝখানে না ভেঙে
        text.setFont(new Font("Arial", Font.PLAIN, 14));
        text.setText(
                "MindRush is a memory practice game.\n\n"
                + "1. Choose a challenge: Number, Word or Color Memory.\n"
                + "2. Choose a difficulty: Easy (3 items), Medium (5) or Hard (7).\n"
                + "3. The items are shown for a few seconds, then hidden.\n"
                + "4. Type what you remember.\n"
                + "5. Score = correct items x difficulty number\n"
                + "   (Easy = 1, Medium = 2, Hard = 3).\n"
                + "6. Your best score is saved as your high score.\n\n"
                + "Note: MindRush is only a practice game.\n"
                + "It does not prove that it improves memory.");

        JButton backButton = new JButton("Back");
        JPanel bottom = new JPanel();
        bottom.add(backButton);

        // JScrollPane = লেখা বেশি হলে scroll bar দেয়
        add(title, BorderLayout.NORTH);
        add(new JScrollPane(text), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        backButton.addActionListener(e -> window.goBack());
    }
}
