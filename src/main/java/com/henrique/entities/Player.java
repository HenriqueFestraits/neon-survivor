package com.henrique.entities;

import com.henrique.graphics.SpriteAssets;
import com.henrique.input.InputHandler;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;

public class Player {
    private int x = 600, y = 320;
    private final int width = 40, height = 40, speed = 5;
    private int health = 100, score = 0, lives = 3;
    private boolean moving;

    // Ângulo para o qual o personagem está olhando. 0 = direita; PI/2 = baixo.
    private double facingAngle = Math.PI / 2;

    public void render(java.awt.Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        BufferedImage sprite = SpriteAssets.playerFrame(moving, System.currentTimeMillis());

        if (sprite != null) {
            g2.setColor(new java.awt.Color(0, 220, 255, 45));
            g2.fillOval(x - 5, y + 27, width + 10, 18);

            // Rotaciona o frame para uma das oito direções, mantendo o centro no lugar.
            AffineTransform transform = new AffineTransform();
            transform.translate(x + width / 2.0, y + height / 2.0);
            transform.rotate(facingAngle - Math.PI / 2);
            transform.scale(56.0 / 32.0, 56.0 / 32.0);
            transform.translate(-16, -16);
            g2.drawImage(sprite, transform, null);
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

        updateFacingDirection(input.getMouseX(), input.getMouseY());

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

    private void updateFacingDirection(int mouseX, int mouseY) {
        double playerCenterX = x + width / 2.0;
        double playerCenterY = y + height / 2.0;
        double dx = mouseX - playerCenterX;
        double dy = mouseY - playerCenterY;

        if (dx == 0 && dy == 0) return;

        // Divide o círculo em oito setores de 45 graus.
        double angle = Math.atan2(dy, dx);
        double step = Math.PI / 4;
        facingAngle = Math.round(angle / step) * step;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getHealth() { return health; }
    public int getScore() { return score; }
    public int getLives() { return lives; }

    private Rectangle getBounds() { return new Rectangle(x, y, width, height); }
}
