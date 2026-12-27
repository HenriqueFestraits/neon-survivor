
package com.henrique.core;

import com.henrique.entities.EnemyManager;
import com.henrique.entities.Player;
import com.henrique.graphics.GamePanel;
import com.henrique.input.InputHandler;
import com.henrique.weapons.Sword;


public class Game implements Runnable {

    private Thread gameThread;
    private boolean isRunning;

    private Player player;
    private GamePanel gamePanel;
    private InputHandler inputHandler;
    private EnemyManager enemyManager;

    private Sword sword;

    public Game() {
        player = new Player();
        enemyManager = new EnemyManager();
        sword = new Sword();


        inputHandler = new InputHandler();
        gamePanel = new GamePanel(player, enemyManager, inputHandler, sword);

        gamePanel.addKeyListener(inputHandler);
        gamePanel.addMouseListener(inputHandler);
        gamePanel.addMouseMotionListener(inputHandler);

        gamePanel.setFocusable(true);


        start();
    }

    private void start() {
        isRunning = true;
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        while (isRunning) {
            update();
            render();

            try {
                Thread.sleep(16);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void update() {
        player.update(inputHandler, enemyManager);
        enemyManager.update(player);
        sword.update(inputHandler, player, enemyManager);
    }

    private void render() {
        gamePanel.render();
        
    }

    public GamePanel getPanel() {
        return gamePanel;
    }
}
