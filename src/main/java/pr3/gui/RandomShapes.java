package pr3.gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class RandomShapes extends JPanel {
    private abstract static class Shape {
        protected final Color color;
        protected final int x;
        protected final int y;
        protected final int size;

        Shape(Color color, int x, int y, int size) {
            this.color = color;
            this.x = x;
            this.y = y;
            this.size = size;
        }

        abstract void draw(Graphics2D graphics);
    }

    private static class Circle extends Shape {
        Circle(Color color, int x, int y, int size) {
            super(color, x, y, size);
        }

        @Override
        void draw(Graphics2D graphics) {
            graphics.setColor(color);
            graphics.fillOval(x, y, size, size);
        }
    }

    private static class Square extends Shape {
        Square(Color color, int x, int y, int size) {
            super(color, x, y, size);
        }

        @Override
        void draw(Graphics2D graphics) {
            graphics.setColor(color);
            graphics.fillRect(x, y, size, size);
        }
    }

    private static class Triangle extends Shape {
        Triangle(Color color, int x, int y, int size) {
            super(color, x, y, size);
        }

        @Override
        void draw(Graphics2D graphics) {
            graphics.setColor(color);
            int[] xPoints = {x + size / 2, x, x + size};
            int[] yPoints = {y, y + size, y + size};
            graphics.fillPolygon(xPoints, yPoints, 3);
        }
    }

    private final List<Shape> shapes = new ArrayList<>();

    public RandomShapes() {
        setPreferredSize(new Dimension(740, 480));
        setBackground(Color.WHITE);

        Random random = new Random(15);

        for (int i = 0; i < 20; i++) {
            int size = 25 + random.nextInt(65);
            int x = random.nextInt(740 - size);
            int y = random.nextInt(480 - size);

            Color color = new Color(
                    random.nextInt(200) + 30,
                    random.nextInt(200) + 30,
                    random.nextInt(200) + 30
            );

            shapes.add(switch (random.nextInt(3)) {
                case 0 -> new Circle(color, x, y, size);
                case 1 -> new Square(color, x, y, size);
                default -> new Triangle(color, x, y, size);
            });
        }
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

            for (Shape shape : shapes) {
                shape.draw(graphics);
            }
        } finally {
            graphics.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("20 случайных фигур");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new RandomShapes());

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
