package com.henrique.entities;

import com.henrique.graphics.SpriteAssets;
import com.henrique.input.InputHandler;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Player {
    private int x = 600, y = 320;
    private final int width = 40, height = 40, speed = 5;
    private int health = 100, score = 0, lives = 3;
    private boolean moving;

    public void render(java.awt.Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        BufferedImage sprite = SpriteAssets.playerFrame(moving, System.currentTimeMillis());
        if (sprite != null) {
            g2.setColor(new java.awt.Color(0, 220, 255, 45));
            g2.fillOval(x - 5, y + 27, width + 10, 18);
            g2.drawImage(sprite, x - 8, y - 12, 56, 56, null);
        } else {
            g2.setColor(new java.awt.Color(0, 220, 255));
            g2.fillRoundRect(x, y, width, height, 12, 12);
        }
        g2.dispose();
    }

    public void update(InputHandler input, EnemyManager enemyManager) {
        int oldX = x, oldY = y;
        if (input.up) y -= speed;
        if (input.down) y += speed;
        if (input.left) x -= speed;
        if (input.right) x += speed;
        x = Math.max(0, Math.min(x, 1280 - width));
        y = Math.max(0, Math.min(y, 720 - height));
        moving = oldX != x || oldY != y;

        for (Enemy enemy : enemyManager.getEnemies()) {
            if (getBounds().intersects(enemy.getBounds())) {
                health -= 1;
                if (health <= 0) {
                    lives = Math.max(0, lives - 1);
                    health = 100;
                }
            }
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getHealth() { return health; }
    public int getScore() { return score; }
    public int getLives() { return lives; }

    private Rectangle getBounds() { return new Rectangle(x, y, width, height); }
}
