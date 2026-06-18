import javax.swing.*;
import java.awt.*;

public class SwingProgram3 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Profile Details");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(2, 2, 10, 10));

        JLabel nameLabel = new JLabel(" Name:");
        JTextField nameField = new JTextField("Ram");
        nameField.setEditable(false); // Read-only

        JLabel addressLabel = new JLabel(" Address:");
        JTextArea addressArea = new JTextArea("Sambalpur,\nOdisha,\nIndia");
        addressArea.setEditable(false); // Read-only

        frame.add(nameLabel);
        frame.add(nameField);
        frame.add(addressLabel);
        frame.add(new JScrollPane(addressArea)); // Scroll pane for text area

        frame.setVisible(true);
    }
}