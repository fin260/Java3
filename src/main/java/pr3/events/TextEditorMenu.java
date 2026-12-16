package pr3.events;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public class TextEditorMenu {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(TextEditorMenu::createWindow);
    }

    private static void createWindow() {
        JFrame frame = new JFrame("Hello Swing — текстовый редактор");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextArea textArea = new JTextArea("Здесь можно написать текст...", 12, 45);

        JMenu fileMenu = new JMenu("Файл");
        JMenuItem saveItem = new JMenuItem("Сохранить");
        JMenuItem exitItem = new JMenuItem("Выйти");

        saveItem.addActionListener(event -> saveText(frame, textArea));
        exitItem.addActionListener(event -> frame.dispose());

        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        JMenu editMenu = new JMenu("Правка");
        JMenuItem copyItem = new JMenuItem("Копировать");
        JMenuItem cutItem = new JMenuItem("Вырезать");
        JMenuItem pasteItem = new JMenuItem("Вставить");

        copyItem.addActionListener(event -> textArea.copy());
        cutItem.addActionListener(event -> textArea.cut());
        pasteItem.addActionListener(event -> textArea.paste());

        editMenu.add(copyItem);
        editMenu.add(cutItem);
        editMenu.add(pasteItem);

        JMenu helpMenu = new JMenu("Справка");
        JMenuItem aboutItem = new JMenuItem("О программе");

        aboutItem.addActionListener(event -> JOptionPane.showMessageDialog(
                frame, "Практическая работа 3. Swing: меню и события"
        ));
        helpMenu.add(aboutItem);

        JMenuBar menuBar = new JMenuBar();
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);
        frame.setJMenuBar(menuBar);

        JButton appendButton = new JButton("Button 1");
        JButton clearButton = new JButton("Button 2");
        appendButton.addActionListener(event -> textArea.append("\nКнопка 1 нажата"));
        clearButton.addActionListener(event -> textArea.setText(""));

        JPanel actions = new JPanel(new GridLayout(1, 2, 12, 0));
        actions.add(appendButton);
        actions.add(clearButton);

        frame.add(actions, BorderLayout.NORTH);
        frame.add(new JScrollPane(textArea), BorderLayout.CENTER);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private static void saveText(JFrame frame, JTextArea textArea) {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showSaveDialog(frame) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        try {
            Files.writeString(
                    chooser.getSelectedFile().toPath(),
                    textArea.getText(),
                    StandardCharsets.UTF_8
            );
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                    frame,
                    ex.getMessage(),
                    "Ошибка сохранения",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
