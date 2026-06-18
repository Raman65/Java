import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import java.awt.GridLayout;

public class SwingProgram6 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Stream Selection");
        frame.setSize(300, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(5, 1));

        JLabel headerLabel = new JLabel(" Select your educational stream:", JLabel.CENTER);
        JLabel statusLabel = new JLabel("Stream Selected: None", JLabel.CENTER);

        JRadioButton rb1 = new JRadioButton("MSC");
        JRadioButton rb2 = new JRadioButton("MCA");
        JRadioButton rb3 = new JRadioButton("UG");

        // Grouping buttons enforces mutually exclusive selection
        ButtonGroup group = new ButtonGroup();
        group.add(rb1);
        group.add(rb2);
        group.add(rb3);

        // Action listeners to change text on selection
        rb1.addActionListener(e -> statusLabel.setText("Stream Selected: MSC"));
        rb2.addActionListener(e -> statusLabel.setText("Stream Selected: MCA"));
        rb3.addActionListener(e -> statusLabel.setText("Stream Selected: UG"));

        frame.add(headerLabel);
        frame.add(rb1);
        frame.add(rb2);
        frame.add(rb3);
        frame.add(statusLabel);

        frame.setVisible(true);
    }
}