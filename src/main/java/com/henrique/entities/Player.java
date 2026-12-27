package com.henrique.entities;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

import com.henrique.input.InputHandler;

public class Player {

    private int x;
    private int y;

    private final int width = 40;
    private final int height = 40;

    private final int speed = 5;

    private int health = 100;
    private int score = 0;
    private int lives = 3;

    public Player(){
        this.x = 600;
        this.y = 320;
    }

    public void render(Graphics g){
        g.setColor(Color.BLUE);
        g.fillRect(x, y, width, height);
    }

    public void update(InputHandler input, EnemyManager enemyManager){ 
        if (input.up) y -= speed;
        if (input.down) y += speed;
        if (input.left) x -= speed;
        if (input.right) x += speed;


        x = Math.max(0, Math.min(x, 1280 - width));
        y = Math.max(0, Math.min(y, 720 - height));

        for (Enemy enemy : enemyManager.getEnemies()) {
            if (getBounds().intersects(enemy.getBounds())) {
                health -= 1;
                if(health <= 0){
                    lives--;
                    health = 100;
                }
            }
        }
    }


    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    
    public int getHealth() {
        return health;
    }

    private Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }
    
    
}
