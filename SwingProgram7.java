import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import javax.swing.JPanel;

public class SwingProgram7 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Grid Layout Window");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JPanel gridPanel = new JPanel(new GridLayout(1, 3, 5, 5));
        JButton btn1 = new JButton("Left");
        JButton btn2 = new JButton("Center");
        JButton btn3 = new JButton("Right");

        gridPanel.add(btn1);
        gridPanel.add(btn2);
        gridPanel.add(btn3);

        JLabel msgLabel = new JLabel(" ", JLabel.CENTER);

        // Action attached specifically to the middle button
        btn2.addActionListener(e -> msgLabel.setText("Welcome"));

        frame.add(gridPanel, BorderLayout.CENTER);
        frame.add(msgLabel, BorderLayout.SOUTH);
        
        frame.setVisible(true);
    }
}
