package com.henrique.graphics;

import java.awt.Cursor;
import java.awt.Point;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;

import javax.swing.JFrame;

public class GameWindow extends JFrame {

    public GameWindow(GamePanel gamePanel) {
        setTitle("Neon Survivor");
        setSize(1280, 720);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        add(gamePanel);

        BufferedImage cursorImage = new BufferedImage(
            16, 16, BufferedImage.TYPE_INT_ARGB
            );

        Cursor invisibleCursor = Toolkit.getDefaultToolkit()
            .createCustomCursor(
            cursorImage,
            new Point(0, 0),
            "invisible"
        );

        gamePanel.setCursor(invisibleCursor);

        setVisible(true);

        gamePanel.requestFocusInWindow();
    }
}