package com.henrique.entities;

import java.awt.Rectangle;
import java.util.List;

public class Enemy {
    
    private int x, y;
    private final int width = 30;
    private final int height= 30;
    private int speed = 2;
    
    private int health = 50;
    private final int maxHealth = 50;

    public Enemy(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update(Player player, List<Enemy> enemies) {
        followPlayer(player);
        separate(enemies);
    }

    public void followPlayer(Player player) {
        if (player.getX() > x) {
            x += speed;
        } else if (player.getX() < x) {
            x -= speed;
        }

        if (player.getY() > y) {
            y += speed;
        } else if (player.getY() < y) {
            y -= speed;
        }
    }

    public void render(java.awt.Graphics g){
        g.setColor(java.awt.Color.RED);
        g.fillRect(x, y, width, height);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    private void separate(List<Enemy> enemies) {
        int separationDistance = 35;

        for (Enemy other : enemies) {
            if (other == this) {
                continue;
            }

            double dx = x - other.x;
            double dy = y - other.y;

            double distance = Math.sqrt(dx * dx + dy * dy);

            if (distance > 0 && distance < separationDistance) {
                x += (int) (dx / distance * speed);
                y += (int) (dy / distance * speed);
            }
        }
    }

    public void takeDamage(int damage) {
        health -= damage;
        health = Math.max(0, health);
    }

    public boolean isDead() {
        return health <= 0;
    }

    public int getHealth() {
        return health;
    }
}
