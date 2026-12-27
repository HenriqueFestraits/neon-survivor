package com.henrique.graphics;

import com.henrique.entities.EnemyManager;
import com.henrique.entities.Player;
import com.henrique.input.InputHandler;
import com.henrique.weapons.Sword;

import javax.swing.JPanel;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class GamePanel extends JPanel {
    private final Player player;
    private final EnemyManager enemyManager;
    private final Hud hud;
    private final InputHandler input;
    private final Sword sword;

    private static final Color BACKGROUND = new Color(7, 10, 24);
    private static final Color GRID = new Color(20, 34, 62, 115);
    private static final Color CYAN = new Color(0, 220, 255, 150);
    private static final Color MAGENTA = new Color(255, 45, 145, 110);

    public GamePanel(Player player, EnemyManager enemies, InputHandler input, Sword sword) {
        this.player = player;
        this.enemyManager = enemies;
        this.hud = new Hud();
        this.input = input;
        this.sword = sword;
        setBackground(BACKGROUND);
        setDoubleBuffered(true);
    }

    public void render() { repaint(); }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        drawArena(g2);
        enemyManager.render(g2);
        player.render(g2);
        sword.render(g2, player);
        hud.render(g2, player, input);
        g2.dispose();
    }

    private void drawArena(Graphics2D g) {
        int w = getWidth(), h = getHeight();
        g.setColor(BACKGROUND);
        g.fillRect(0, 0, w, h);
        g.setStroke(new BasicStroke(1f));
        g.setColor(GRID);
        for (int x = 0; x < w; x += 32) g.drawLine(x, 0, x, h);
        for (int y = 0; y < h; y += 32) g.drawLine(0, y, w, y);

        g.setColor(new Color(0, 190, 230, 75));
        for (int x = 16; x < w; x += 128)
            for (int y = 16; y < h; y += 128) g.fillOval(x - 1, y - 1, 3, 3);

        g.setStroke(new BasicStroke(2f));
        g.setColor(CYAN);
        g.draw(new RoundRectangle2D.Double(8, 8, w - 16, h - 16, 18, 18));
        g.setColor(MAGENTA);
        g.drawLine(28, h - 24, 110, h - 24);
        g.drawLine(w - 110, 24, w - 28, 24);
        g.setColor(new Color(0, 220, 255, 90));
        g.fillRoundRect(22, 22, 48, 4, 4, 4);
        g.setColor(new Color(255, 45, 145, 90));
        g.fillRoundRect(w - 70, h - 26, 48, 4, 4, 4);
    }
}
