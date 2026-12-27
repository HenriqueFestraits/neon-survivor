package com.henrique.entities;

import java.util.List;

public class EnemyManager {
    private List<Enemy> enemies;
    private int spawnTimer = 0;

    public EnemyManager() {
        enemies = new java.util.ArrayList<>();
        enemies.add(new Enemy((int)(Math.random() * 800), (int)(Math.random() * 600)));
    }


    public void spawnEnemy(){
        if(enemies.size() < 8){
            enemies.add(new Enemy((int)(Math.random() * 800), (int)(Math.random() * 600)));
        }
    }

    public void update(Player player){
        for(Enemy enemy : enemies){
            enemy.update(player, enemies);
        }
        spawnTimer += Math.random() * 5; 
        if(spawnTimer >= 300){
            spawnEnemy();
            spawnTimer = 0;
        }

        checkCollisions();
        removeDeadEnemies();
        
    }

    public void render(java.awt.Graphics g){
        for(Enemy enemy : enemies){
            enemy.render(g);
        }
    }

    private void checkCollisions() {
        for (int i = 0; i < enemies.size(); i++) {
            for (int j = i + 1; j < enemies.size(); j++) {

                Enemy a = enemies.get(i);
                Enemy b = enemies.get(j);

                if (a.getBounds().intersects(b.getBounds())) {
                    System.out.println("Inimigos colidindo!");
                }
            }
        }
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public void removeDeadEnemies() {
        enemies.removeIf(Enemy::isDead);
    }
    
}


