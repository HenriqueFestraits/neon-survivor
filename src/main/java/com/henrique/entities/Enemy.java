package com.henrique.entities;

import com.henrique.graphics.SpriteAssets;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.util.List;

public class Enemy {
    private int x, y;
    private final int width = 30, height = 30;
    private int speed = 2, health = 50;

    public Enemy(int x, int y) { this.x = x; this.y = y; }

    public void update(Player player, List<Enemy> enemies) {
        followPlayer(player);
        separate(enemies);
    }

    private void followPlayer(Player player) {
        if (player.getX() > x) x += speed;
        else if (player.getX() < x) x -= speed;
        if (player.getY() > y) y += speed;
        else if (player.getY() < y) y -= speed;
    }

    public void render(java.awt.Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(new java.awt.Color(255, 35, 135, 45));
        g2.fillOval(x - 5, y + 19, width + 10, 13);
        if (SpriteAssets.DRONE != null) g2.drawImage(SpriteAssets.DRONE, x - 6, y - 6, 42, 42, null);
        else {
            g2.setColor(new java.awt.Color(255, 45, 135));
            g2.fillOval(x, y, width, height);
        }
        g2.dispose();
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
