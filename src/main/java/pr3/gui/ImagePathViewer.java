package pr3.gui;

import java.awt.BorderLayout;
import java.awt.Image;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class ImagePathViewer {
    public static void main(String[] args) {
        String initialPath = args.length > 0 ? args[0] : "";
        SwingUtilities.invokeLater(() -> createWindow(initialPath));
    }

    private static void createWindow(String initialPath) {
        JFrame frame = new JFrame("Просмотр изображения");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField pathField = new JTextField(initialPath, 30);
        JLabel imageLabel = new JLabel("Укажите путь к PNG/JPG/GIF", SwingConstants.CENTER);
        JButton openButton = new JButton("Показать");
        JButton chooseButton = new JButton("Выбрать файл...");

        Runnable showImage = () -> loadImage(frame, pathField.getText().trim(), imageLabel);
        openButton.addActionListener(event -> showImage.run());
        pathField.addActionListener(event -> showImage.run());

        chooseButton.addActionListener(event -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                pathField.setText(chooser.getSelectedFile().getAbsolutePath());
                showImage.run();
            }
        });

        JPanel actions = new JPanel();
        actions.add(chooseButton);
        actions.add(openButton);

        JPanel top = new JPanel(new BorderLayout(6, 6));
        top.add(pathField, BorderLayout.CENTER);
        top.add(actions, BorderLayout.EAST);

        frame.add(top, BorderLayout.NORTH);
        frame.add(new JScrollPane(imageLabel), BorderLayout.CENTER);

        frame.setSize(900, 640);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        if (!initialPath.isBlank()) {
            showImage.run();
        }
    }

    private static void loadImage(JFrame frame, String path, JLabel imageLabel) {
        File file = new File(path);
        ImageIcon icon = file.isFile() ? new ImageIcon(file.getAbsolutePath()) : null;

        if (icon == null || icon.getIconWidth() <= 0) {
            JOptionPane.showMessageDialog(
                    frame,
                    "Изображение не найдено или формат не поддерживается",
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        double widthRatio = 780.0 / icon.getIconWidth();
        double heightRatio = 520.0 / icon.getIconHeight();
        double scale = Math.min(1.0, Math.min(widthRatio, heightRatio));
        int width = Math.max(1, (int) (icon.getIconWidth() * scale));
        int height = Math.max(1, (int) (icon.getIconHeight() * scale));

        Image scaledImage = icon.getImage().getScaledInstance(
                width, height, Image.SCALE_SMOOTH
        );

        imageLabel.setText(null);
        imageLabel.setIcon(new ImageIcon(scaledImage));
    }
}
