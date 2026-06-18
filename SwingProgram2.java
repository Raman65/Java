import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwingProgram2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Button Click Action");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new FlowLayout());

        JButton button = new JButton("Click");
        JLabel resultLabel = new JLabel("");

        // Action listener to handle button clicks
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Uses your name from context and a placeholder roll number
                resultLabel.setText("Name: Ram | Roll No: 12345");
            }
        });

        frame.add(button);
        frame.add(resultLabel);
        frame.setVisible(true);
    }
}
