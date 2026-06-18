import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JPanel;

public class SwingProgram5 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Checkbox Calculator");
        frame.setSize(350, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel topLabel = new JLabel("Arithmetic Calculation", JLabel.CENTER);
        JLabel resultLabel = new JLabel("Total Sum: 0", JLabel.CENTER);

        JPanel checkPanel = new JPanel(new GridLayout(3, 1));
        JCheckBox cb1 = new JCheckBox("10", false);
        JCheckBox cb2 = new JCheckBox("20", false);
        JCheckBox cb3 = new JCheckBox("30", false);
        
        checkPanel.add(cb1);
        checkPanel.add(cb2);
        checkPanel.add(cb3);

        // Shared item listener to recalculate sums automatically
        java.awt.event.ItemListener calcListener = e -> {
            int sum = 0;
            if (cb1.isSelected()) sum += 10;
            if (cb2.isSelected()) sum += 20;
            if (cb3.isSelected()) sum += 30;
            resultLabel.setText("Total Sum: " + sum);
        };

        cb1.addItemListener(calcListener);
        cb2.addItemListener(calcListener);
        cb3.addItemListener(calcListener);

        frame.add(topLabel, BorderLayout.NORTH);
        frame.add(checkPanel, BorderLayout.CENTER);
        frame.add(resultLabel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}