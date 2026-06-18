import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwingProgram4 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Multiplication Calculator");
        frame.setSize(400, 150);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JTextField num1Field = new JTextField(5);
        JLabel signLabel = new JLabel(" ");
        JTextField num2Field = new JTextField(5);
        JButton plusBtn = new JButton("+");
        JButton equalBtn = new JButton("=");
        JTextField resultField = new JTextField(8);
        resultField.setEditable(false); // Make result read-only

        // Logic for setting the visual operational sign
        plusBtn.addActionListener(e -> signLabel.setText("×"));

        // Logic to calculate multiplication when '=' is clicked
        equalBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    double num1 = Double.parseDouble(num1Field.getText());
                    double num2 = Double.parseDouble(num2Field.getText());
                    double result = num1 * num2;
                    resultField.setText(String.valueOf(result));
                } catch (NumberFormatException ex) {
                    resultField.setText("Invalid Input");
                }
            }
        });

        // Add components sequentially
        frame.add(num1Field);
        frame.add(signLabel);
        frame.add(num2Field);
        frame.add(plusBtn);
        frame.add(equalBtn);
        frame.add(resultField);

        frame.setVisible(true);
    }
}