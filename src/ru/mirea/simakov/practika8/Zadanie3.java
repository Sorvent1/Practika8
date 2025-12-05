package ru.mirea.simakov.practika8;

import javax.swing.*;

public class Zadanie3 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Открыть: java просмотр картинок <image_path>");
            System.exit(0);
        }

        String path = args[0];

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Картинкоосматриватель");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ImageIcon icon = new ImageIcon(path);
            JLabel label = new JLabel(icon);
            frame.add(label);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
