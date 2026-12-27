package com.henrique.entities;

import com.henrique.graphics.SpriteAssets;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.List;

public class Enemy {
    private int x, y;
    private final int width = 30, height = 30;
    private int speed = 2, health = 50;
    private int facingDirection;

    public Enemy(int x, int y) { this.x = x; this.y = y; }

    public void update(Player player, List<Enemy> enemies) {
        int dx = player.getX() - x;
        int dy = player.getY() - y;
        facingDirection = SpriteAssets.directionTo(dx, dy);
        followPlayer(player);
        separate(enemies);
    }

    private void followPlayer(Player player) {
        if (player.getX() > x) x += speed;
        else if (player.getX() < x) x -= speed;
        if (player.getY() > y) y += speed;
        else if (player.getY() < y) y -= speed;
    }

    public void render(Graphics g) {
        g.setColor(new java.awt.Color(255, 35, 135, 45));
        g.fillOval(x - 5, y + 19, width + 10, 13);
        BufferedImage sprite = SpriteAssets.droneFrame(facingDirection, System.currentTimeMillis());
        if (sprite != null) g.drawImage(sprite, x - 6, y - 6, 42, 42, null);
        else {
            g.setColor(new java.awt.Color(255, 45, 135));
            g.fillOval(x, y, width, height);
        }
    }

    public Rectangle getBounds() { return new Rectangle(x, y, width, height); }

    private void separate(List<Enemy> enemies) {
        int separationDistance = 35;
        for (Enemy other : enemies) {
            if (other == this) continue;
            double dx = x - other.x, dy = y - other.y;
            double distance = Math.sqrt(dx * dx + dy * dy);
            if (distance > 0 && distance < separationDistance) {
                x += (int) (dx / distance * speed);
                y += (int) (dy / distance * speed);
            }
        }
    }

    public void takeDamage(int damage) { health = Math.max(0, health - damage); }
    public boolean isDead() { return health <= 0; }
    public int getHealth() { return health; }
}
