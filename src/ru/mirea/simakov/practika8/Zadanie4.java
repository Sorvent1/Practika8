package ru.mirea.simakov.practika8;

import javax.swing.*;

public class Zadanie4 {
    private final ImageIcon[] frames;
    private int currentFrame = 0;

    public Zadanie4(String[] framePaths) {
        frames = new ImageIcon[framePaths.length];
        for (int i = 0; i < framePaths.length; i++) {
            frames[i] = new ImageIcon(framePaths[i]);
        }
        JFrame frame = new JFrame("Анимация");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JLabel label = new JLabel(frames[0]);
        frame.add(label);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        int delayMs = 150; // скорость анимации в миллисекундах
        Timer timer = new Timer(delayMs, e -> {
            currentFrame = (currentFrame + 1) % frames.length;
            label.setIcon(frames[currentFrame]);
        });
        timer.start();
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Открыть: java анимация <frame1> <frame2> ... <frameN>");
            System.exit(0);
        }

        SwingUtilities.invokeLater(() -> new Zadanie4(args));
    }
}

