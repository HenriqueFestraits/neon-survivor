
package com.henrique.graphics;

import com.henrique.entities.Enemy;
import com.henrique.entities.EnemyManager;
import com.henrique.entities.Player;
import com.henrique.input.InputHandler;
import com.henrique.weapons.Sword;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;

public class GamePanel extends JPanel {

    private Player player;
    private EnemyManager enemyManager;
    private Hud hud;
    private InputHandler input;

    private Sword sword;

    public GamePanel(Player player, EnemyManager enemies, InputHandler input, Sword sword) {
        this.player = player;
        this.enemyManager = enemies;
        this.hud = new Hud();
        this.input = input;
        this.sword = sword;
        setBackground(Color.BLACK);
    }

    public void render() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        player.render(g);
        enemyManager.render(g);

        Graphics2D g2 = (Graphics2D) g;

        hud.render(g2, player, input);

        sword.render(g2, player);
    }
}
