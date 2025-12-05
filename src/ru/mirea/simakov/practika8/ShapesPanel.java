package ru.mirea.simakov.practika8;

import javax.swing.*;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;


class ShapesPanel extends JPanel {
    private final List<Shape> shapes = new ArrayList<>();

    public ShapesPanel() {
        setPreferredSize(new Dimension(600, 400));
        Random rnd = new Random();
        for (int i = 0; i < 20; i++) {
            Color c = new Color(rnd.nextInt(256), rnd.nextInt(256), rnd.nextInt(256));
            int x = rnd.nextInt(550);
            int y = rnd.nextInt(350);
            if (rnd.nextBoolean()) {
                int radius = 10 + rnd.nextInt(40);
                shapes.add(new Circle(c, x, y, radius));
            } else {
                int w = 20 + rnd.nextInt(60);
                int h = 20 + rnd.nextInt(60);
                shapes.add(new RectangleShape(c, x, y, w, h));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Shape s : shapes) {
            s.draw(g);
        }
    }
}