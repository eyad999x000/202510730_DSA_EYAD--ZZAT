import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    JTextField text1, text2, result;
    JButton add, sub, mul, div;

    public Calculator() {
        setTitle("Calculator");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        add(new JLabel("First Number:"));
        text1 = new JTextField(15);
        add(text1);

        add(new JLabel("Second Number:"));
        text2 = new JTextField(15);
        add(text2);

        add = new JButton("+");
        sub = new JButton("-");
        mul = new JButton("*");
        div = new JButton("/");

        add(add);
        add(sub);
        add(mul);
        add(div);

        add.addActionListener(this);
        sub.addActionListener(this);
        mul.addActionListener(this);
        div.addActionListener(this);

        add(new JLabel("Result:"));
        result = new JTextField(15);
        result.setEditable(false);
        add(result);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        double n1 = Double.parseDouble(text1.getText());
        double n2 = Double.parseDouble(text2.getText());
        double res = 0;

        if (e.getSource() == add)
            res = n1 + n2;
        else if (e.getSource() == sub)
            res = n1 - n2;
        else if (e.getSource() == mul)
            res = n1 * n2;
        else if (e.getSource() == div) {
            if (n2 == 0) {
                result.setText("Cannot divide by zero");
                return;
            }
            res = n1 / n2;
        }

        result.setText(String.valueOf(res));
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
