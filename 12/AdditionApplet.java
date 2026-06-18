import java.applet.Applet;
import java.awt.Button;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/* <applet code="AdditionApplet.class" width="300" height="200">
</applet>
*/

public class AdditionApplet extends Applet implements ActionListener {
    TextField txtNum1, txtNum2, txtResult;
    Label lblNum1, lblNum2, lblResult;
    Button btnAdd;

    @Override
    public void init() {
        lblNum1 = new Label("Enter First Number:");
        txtNum1 = new TextField(10);
        
        lblNum2 = new Label("Enter Second Number:");
        txtNum2 = new TextField(10);
        
        lblResult = new Label("Result:");
        txtResult = new TextField(10);
        txtResult.setEditable(false);
        
        btnAdd = new Button("Add");
        
        // Adding components to the applet
        add(lblNum1);
        add(txtNum1);
        add(lblNum2);
        add(txtNum2);
        add(btnAdd);
        add(lblResult);
        add(txtResult);
        
        // Registering listener
        btnAdd.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            int num1 = Integer.parseInt(txtNum1.getText());
            int num2 = Integer.parseInt(txtNum2.getText());
            int sum = num1 + num2;
            txtResult.setText(String.valueOf(sum));
        } catch (NumberFormatException ex) {
            txtResult.setText("Invalid Input");
        }
    }
}