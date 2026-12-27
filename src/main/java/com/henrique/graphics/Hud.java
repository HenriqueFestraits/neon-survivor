package com.henrique.graphics;

import com.henrique.entities.Player;
import com.henrique.input.InputHandler;
import java.awt.*;

public class Hud {
    private static final Color CYAN = new Color(0, 225, 255);
    private static final Color PANEL = new Color(5, 12, 30, 220);

    public void render(Graphics2D g, Player player, InputHandler input) {
        drawPanel(g);
        drawHealthBar(g, player);
        drawLives(g, player);
        drawScore(g, player);
        drawCrosshair(g, input.getMouseX(), input.getMouseY());
    }

    private void drawPanel(Graphics2D g) {
        g.setColor(PANEL);
        g.fillRoundRect(20, 18, 300, 116, 16, 16);
        g.setColor(new Color(0, 210, 255, 150));
        g.setStroke(new BasicStroke(1.5f));
        g.drawRoundRect(20, 18, 300, 116, 16, 16);
        g.setColor(new Color(255, 45, 145, 130));
        g.drawLine(34, 26, 100, 26);
    }

    private void drawHealthBar(Graphics2D g, Player player) {
        int x = 38, y = 42, width = 250, height = 18;
        float percentage = Math.max(0f, Math.min(1f, player.getHealth() / 100f));
        g.setColor(new Color(18, 28, 52));
        g.fillRoundRect(x, y, width, height, 8, 8);
        g.setColor(new Color(0, 225, 255, 45));
        g.fillRoundRect(x - 2, y - 2, (int) (width * percentage) + 4, height + 4, 9, 9);
        g.setColor(percentage > .3f ? CYAN : new Color(255, 55, 105));
        g.fillRoundRect(x, y, (int) (width * percentage), height, 7, 7);
        g.setColor(new Color(105, 150, 185));
        g.drawRoundRect(x, y, width, height, 8, 8);
        g.setFont(new Font("Monospaced", Font.BOLD, 13));
        g.setColor(Color.WHITE);
        g.drawString("HP  " + player.getHealth() + " / 100", x, y - 8);
    }

    private void drawLives(Graphics2D g, Player player) {
        g.setFont(new Font("Monospaced", Font.BOLD, 12));
        g.setColor(CYAN);
        g.drawString("LIVES", 38, 91);
        for (int i = 0; i < 3; i++) {
            g.setColor(i < player.getLives() ? new Color(255, 55, 145) : new Color(55, 65, 90));
            int x = 96 + i * 28;
            Polygon heart = new Polygon(new int[]{x, x + 6, x + 12, x + 18, x + 24, x + 12},
                    new int[]{96, 89, 89, 96, 102, 115}, 6);
            g.fillPolygon(heart);
        }
    }

    private void drawScore(Graphics2D g, Player player) {
        g.setColor(PANEL);
        g.fillRoundRect(1100, 18, 155, 58, 12, 12);
        g.setColor(new Color(0, 210, 255, 150));
        g.drawRoundRect(1100, 18, 155, 58, 12, 12);
        g.setFont(new Font("Monospaced", Font.BOLD, 11));
        g.setColor(CYAN);
        g.drawString("SCORE", 1115, 39);
        g.setFont(new Font("Monospaced", Font.BOLD, 18));
        g.setColor(Color.WHITE);
        g.drawString(String.format("%06d", player.getScore()), 1115, 61);
    }

    private void drawCrosshair(Graphics2D g, int x, int y) {
        g.setColor(new Color(0, 235, 255, 220));
        g.setStroke(new BasicStroke(1.5f));
        g.drawOval(x - 7, y - 7, 14, 14);
        g.drawLine(x - 12, y, x - 4, y);
        g.drawLine(x + 4, y, x + 12, y);
        g.drawLine(x, y - 12, x, y - 4);
        g.drawLine(x, y + 4, x, y + 12);
        g.setColor(Color.WHITE);
        g.fillOval(x - 1, y - 1, 2, 2);
    }
}
