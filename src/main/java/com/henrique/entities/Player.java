package com.henrique.entities;

import com.henrique.graphics.SpriteAssets;
import com.henrique.input.InputHandler;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Player {
    private int x = 600, y = 320;
    private final int width = 40, height = 40, speed = 5;
    private int health = 100, score = 0, lives = 3;
    private boolean moving;
    private int facingDirection = 0;

    public void render(Graphics g) {
        BufferedImage sprite = SpriteAssets.playerFrame(moving, facingDirection, System.currentTimeMillis());
        g.setColor(new java.awt.Color(0, 220, 255, 45));
        g.fillOval(x - 5, y + 27, width + 10, 18);
        if (sprite != null) g.drawImage(sprite, x - 4, y - 4, 48, 48, null);
        else {
            g.setColor(new java.awt.Color(0, 220, 255));
            g.fillRoundRect(x, y, width, height, 12, 12);
        }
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

        facingDirection = SpriteAssets.directionTo(
                input.getMouseX() - (x + width / 2.0),
                input.getMouseY() - (y + height / 2.0));

        for (Enemy enemy : enemyManager.getEnemies()) {
            if (getBounds().intersects(enemy.getBounds())) {
                health--;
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
