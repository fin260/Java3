package pr3.events;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class ButtonCalculator extends JFrame {
    private final JTextField display = new JTextField("0");
    private double leftOperand;
    private String operation;
    private boolean startNewNumber = true;

    public ButtonCalculator() {
        super("Simple Calculator");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        display.setEditable(false);
        display.setHorizontalAlignment(SwingConstants.RIGHT);
        display.setFont(new Font("SansSerif", Font.BOLD, 25));
        add(display, BorderLayout.NORTH);

        JPanel keys = new JPanel(new GridLayout(4, 4, 5, 5));
        String[] labels = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+"
        };

        for (String label : labels) {
            JButton button = new JButton(label);
            button.setFont(new Font("SansSerif", Font.PLAIN, 19));
            button.addActionListener(event -> press(label));
            keys.add(button);
        }

        add(keys, BorderLayout.CENTER);

        JButton clear = new JButton("C — Очистить");
        clear.addActionListener(event -> reset());
        add(clear, BorderLayout.SOUTH);

        setSize(350, 350);
        setLocationRelativeTo(null);
    }

    private void reset() {
        leftOperand = 0;
        operation = null;
        startNewNumber = true;
        display.setText("0");
    }

    private void press(String key) {
        try {
            if ("0123456789.".contains(key)) {
                enterDigit(key);
                return;
            }

            if ("=".equals(key)) {
                showResult();
                return;
            }

            if (operation != null && !startNewNumber) {
                leftOperand = OperationsCalculator.calculate(
                        leftOperand,
                        Double.parseDouble(display.getText()),
                        operation
                );
                display.setText(format(leftOperand));
            } else {
                leftOperand = Double.parseDouble(display.getText());
            }

            operation = key;
            startNewNumber = true;
        } catch (ArithmeticException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ошибка: " + ex.getMessage());
            reset();
        }
    }

    private void enterDigit(String digit) {
        if (".".equals(digit) && !startNewNumber && display.getText().contains(".")) {
            return;
        }
        if (startNewNumber) {
            display.setText(".".equals(digit) ? "0." : digit);
        } else {
            display.setText(display.getText() + digit);
        }
        startNewNumber = false;
    }

    private void showResult() {
        if (operation == null) {
            return;
        }

        double result = OperationsCalculator.calculate(
                leftOperand,
                Double.parseDouble(display.getText()),
                operation
        );
        display.setText(format(result));
        operation = null;
        startNewNumber = true;
    }

    private String format(double value) {
        return value == (long) value ? Long.toString((long) value) : Double.toString(value);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ButtonCalculator().setVisible(true));
    }
}
