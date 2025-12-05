package ru.mirea.simakov.practika8;

import javax.swing.*;
import java.awt.*;

public class Zadanie1 {
    private int milanScore = 0;
    private int madridScore = 0;
    private JLabel resultLabel;
    private JLabel lastScorerLabel;
    private JLabel winnerLabel;

    public Zadanie1() {
        JFrame frame = new JFrame("Match results");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLayout(new BorderLayout());
        JPanel buttonsPanel = new JPanel();
        JButton milanButton = new JButton("AC Milan");
        JButton madridButton = new JButton("Real Madrid");
        buttonsPanel.add(milanButton);
        buttonsPanel.add(madridButton);
        JPanel infoPanel = new JPanel(new GridLayout(3, 1));
        resultLabel = new JLabel("Result: 0 X 0", SwingConstants.CENTER);
        lastScorerLabel = new JLabel("Last Scorer: N/A", SwingConstants.CENTER);
        winnerLabel = new JLabel("Winner: DRAW", SwingConstants.CENTER);
        infoPanel.add(resultLabel);
        infoPanel.add(lastScorerLabel);
        infoPanel.add(winnerLabel);
        frame.add(infoPanel, BorderLayout.CENTER);
        frame.add(buttonsPanel, BorderLayout.SOUTH);
        milanButton.addActionListener(e -> score("AC Milan"));
        madridButton.addActionListener(e -> score("Real Madrid"));
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void score(String team) {
        if ("AC Milan".equals(team)) {
            milanScore++;
        } else {
            madridScore++;
        }
        resultLabel.setText("Result: " + milanScore + " X " + madridScore);
        lastScorerLabel.setText("Last Scorer: " + team);
        if (milanScore > madridScore) {
            winnerLabel.setText("Winner: AC Milan");
        } else if (madridScore > milanScore) {
            winnerLabel.setText("Winner: Real Madrid");
        } else {
            winnerLabel.setText("Winner: DRAW");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Zadanie1::new);
    }
}