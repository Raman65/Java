import java.awt.GridBagLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;

public class SwingProgram1 {
    public static void main(String[] args) {
        // Create the frame with the specified title
        JFrame frame = new JFrame("MY First Swing Program");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new GridBagLayout()); // Centers the label

        // Create and add the label
        JLabel label = new JLabel("Hello How are you");
        frame.add(label);

        // Make the frame visible
        frame.setVisible(true);
    }
}

