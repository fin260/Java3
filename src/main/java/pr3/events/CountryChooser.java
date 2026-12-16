package pr3.events;

import java.awt.BorderLayout;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class CountryChooser {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(CountryChooser::createWindow);
    }

    private static void createWindow() {
        JFrame frame = new JFrame("Hello Swing — страны");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JComboBox<String> countries = new JComboBox<>(
                new String[]{"Australia", "China", "England", "Russia"}
        );

        JTextArea details = new JTextArea(5, 35);
        details.setEditable(false);
        details.setLineWrap(true);
        details.setWrapStyleWord(true);

        countries.addActionListener(event -> {
            String country = (String) countries.getSelectedItem();
            details.setText(descriptionFor(country));
        });

        details.setText(descriptionFor((String) countries.getSelectedItem()));

        frame.add(countries, BorderLayout.NORTH);
        frame.add(new JScrollPane(details), BorderLayout.CENTER);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static String descriptionFor(String country) {
        return switch (country) {
            case "Australia" ->
                    "Австралия — государство и континент в Южном полушарии. Столица: Канберра.";
            case "China" ->
                    "Китай — государство в Восточной Азии. Столица: Пекин.";
            case "England" ->
                    "Англия — часть Соединённого Королевства. Главный город: Лондон.";
            default ->
                    "Россия — государство в Европе и Азии. Столица: Москва.";
        };
    }
}
