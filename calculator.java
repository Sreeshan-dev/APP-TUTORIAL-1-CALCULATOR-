    import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class calculator extends JFrame implements ActionListener {
    JTextField display;
    String operator = "", first = "", second = "";

    public calculator() {
        setTitle("Calculator");
        setSize(350, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        display = new JTextField();
        display.setBounds(30, 40, 270, 50);
        display.setFont(new Font("Arial", Font.PLAIN, 24));
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        add(display);

        String[] buttons = {
            "7","8","9","/","C",
            "4","5","6","*","←",
            "1","2","3","-","√",
            "0",".","=","+","%"
        };

        int x = 30, y = 120;
        for (int i = 0; i < buttons.length; i++) {
            JButton b = new JButton(buttons[i]);
            b.setBounds(x, y, 50, 50);
            b.setFont(new Font("Arial", Font.BOLD, 18));
            b.addActionListener(this);
            add(b);
            x += 55;
            if ((i + 1) % 5 == 0) {
                x = 30;
                y += 55;
            }
        }

        getContentPane().setBackground(Color.white);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();

        if ((s.charAt(0) >= '0' && s.charAt(0) <= '9') || s.equals(".")) {
            display.setText(display.getText() + s);
        } else if (s.equals("C")) {
            display.setText("");
            first = second = operator = "";
        } else if (s.equals("←")) {
            String str = display.getText();
            if (!str.isEmpty()) display.setText(str.substring(0, str.length() - 1));
        } else if (s.equals("√")) {
            try {
                double val = Math.sqrt(Double.parseDouble(display.getText()));
                display.setText(Double.toString(val));
            } catch (Exception ex) { display.setText("Error"); }
        } else if (s.equals("=")) {
            try {
                second = display.getText();
                double a = Double.parseDouble(first);
                double b = Double.parseDouble(second);
                double result = 0;
                switch (operator) {
                    case "+": result = a + b; break;
                    case "-": result = a - b; break;
                    case "*": result = a * b; break;
                    case "/": result = b != 0 ? a / b : 0; break;
                    case "%": result = a % b; break;
                }
                display.setText(Double.toString(result));
                first = Double.toString(result);
                operator = "";
            } catch (Exception ex) { display.setText("Error"); }
        } else {
            if (!display.getText().isEmpty()) {
                first = display.getText();
                operator = s;
                display.setText("");
            }
        }
    }

    public static void main(String[] args) {
        new calculator();
    }
}
