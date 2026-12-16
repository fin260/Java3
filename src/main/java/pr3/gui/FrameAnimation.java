package pr3.gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class FrameAnimation extends JPanel {
    private int frameNumber;

    public FrameAnimation() {
        setPreferredSize(new Dimension(650, 420));
        setBackground(new Color(240, 247, 255));

        new Timer(65, event -> {
            frameNumber = (frameNumber + 1) % 240;
            repaint();
        }).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D graphics = (Graphics2D) g.create();

        try {
            graphics.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            graphics.setColor(new Color(90, 170, 90));
            graphics.fillRect(0, 350, getWidth(), 70);

            int x = (frameNumber * 3) % (getWidth() + 100) - 50;
            int bounce = (int) (22 * Math.abs(Math.sin(frameNumber * 0.14)));

            graphics.setColor(new Color(230, 65, 60));
            graphics.fillOval(x, 275 - bounce, 75, 75);

            graphics.setColor(Color.WHITE);
            graphics.fillOval(x + 16, 290 - bounce, 14, 14);
            graphics.fillOval(x + 46, 290 - bounce, 14, 14);

            graphics.setColor(Color.BLACK);
            graphics.fillOval(x + 21, 296 - bounce, 5, 5);
            graphics.fillOval(x + 51, 296 - bounce, 5, 5);
            graphics.drawArc(x + 25, 308 - bounce, 25, 19, 190, 160);
        } finally {
            graphics.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Покадровая анимация");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new FrameAnimation());

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
