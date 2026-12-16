package pr3.gui;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

public class FootballScore {
    private int milanScore;
    private int madridScore;

    private final JLabel scoreLabel =
            new JLabel("Result: 0 X 0", SwingConstants.CENTER);
    private final JLabel lastScorerLabel =
            new JLabel("Last Scorer: N/A", SwingConstants.CENTER);
    private final JLabel winnerLabel =
            new JLabel("Winner: DRAW", SwingConstants.CENTER);

    private void createWindow() {
        JFrame frame = new JFrame("AC Milan vs Real Madrid");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel buttons = new JPanel(new GridLayout(1, 2, 12, 0));
        JButton milanButton = new JButton("AC Milan");
        JButton madridButton = new JButton("Real Madrid");
        buttons.add(milanButton);
        buttons.add(madridButton);

        JPanel results = new JPanel(new GridLayout(3, 1, 0, 8));

        for (JLabel label : new JLabel[]{scoreLabel, lastScorerLabel, winnerLabel}) {
            label.setFont(new Font("SansSerif", Font.BOLD, 18));
            results.add(label);
        }

        milanButton.addActionListener(event -> {
            milanScore++;
            updateScore("AC Milan");
        });
        madridButton.addActionListener(event -> {
            madridScore++;
            updateScore("Real Madrid");
        });

        frame.add(buttons, BorderLayout.NORTH);
        frame.add(results, BorderLayout.CENTER);

        frame.setSize(470, 250);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void updateScore(String scorer) {
        scoreLabel.setText("Result: " + milanScore + " X " + madridScore);
        lastScorerLabel.setText("Last Scorer: " + scorer);

        String winner = "DRAW";
        if (milanScore > madridScore) {
            winner = "AC Milan";
        } else if (madridScore > milanScore) {
            winner = "Real Madrid";
        }

        winnerLabel.setText("Winner: " + winner);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FootballScore().createWindow());
    }
}
