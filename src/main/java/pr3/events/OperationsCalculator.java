package pr3.events;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class OperationsCalculator {
    public static double calculate(double a, double b, String op) {
        return switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) {
                    throw new ArithmeticException("Деление на ноль");
                }

                yield a / b;
            }
            default -> throw new IllegalArgumentException("Неизвестная операция");
        };
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(OperationsCalculator::createWindow);
    }

    private static void createWindow() {
        JFrame frame = new JFrame("Калькулятор двух чисел");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField firstNumber = new JTextField(12);
        JTextField secondNumber = new JTextField(12);

        JPanel form = new JPanel(new GridLayout(2, 2, 8, 8));
        form.add(new JLabel("Первое число"));
        form.add(firstNumber);
        form.add(new JLabel("Второе число"));
        form.add(secondNumber);

        JPanel buttons = new JPanel(new GridLayout(1, 4, 8, 8));

        for (String operation : new String[]{"+", "-", "*", "/"}) {
            JButton button = new JButton(operation);
            button.addActionListener(event -> {
                try {
                    double first = parseNumber(firstNumber);
                    double second = parseNumber(secondNumber);
                    double result = calculate(first, second, operation);
                    JOptionPane.showMessageDialog(frame, "Результат = " + result);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(
                            frame,
                            "Введите два корректных числа",
                            "Ошибка",
                            JOptionPane.ERROR_MESSAGE
                    );
                } catch (ArithmeticException ex) {
                    JOptionPane.showMessageDialog(
                            frame,
                            ex.getMessage(),
                            "Ошибка",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            });
            buttons.add(button);
        }

        frame.add(form, BorderLayout.CENTER);
        frame.add(buttons, BorderLayout.SOUTH);

        frame.setSize(410, 190);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static double parseNumber(JTextField field) {
        return Double.parseDouble(field.getText().trim().replace(',', '.'));
    }
}
