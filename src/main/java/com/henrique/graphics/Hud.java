
package com.henrique.graphics;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Polygon;

import com.henrique.entities.Player;
import com.henrique.input.InputHandler;

public class Hud {

    public void render(Graphics2D g, Player player, InputHandler input) {
        drawHealthBar(g, player);
        drawLives(g, player);
        drawCrosshair(g, input.getMouseX(), input.getMouseY());
    }

    private void drawHealthBar(Graphics2D g, Player player) {
        int x = 30;
        int y = 30;
        int width = 250;
        int height = 22;

        int health = player.getHealth();
        int maxHealth = 100;

        float percentage = Math.max(0f,
                Math.min(1f, (float) health / maxHealth));

        // Background
        g.setColor(new Color(20, 25, 35));
        g.fillRoundRect(x, y, width, height, 12, 12);

        // Health fill
        int fillWidth = (int) (width * percentage);

        Color healthColor;

        if (percentage > 0.6f) {
            healthColor = new Color(0, 255, 170);
        } else if (percentage > 0.3f) {
            healthColor = new Color(255, 190, 40);
        } else {
            healthColor = new Color(255, 55, 80);
        }

        g.setColor(healthColor);

        if (fillWidth > 0) {
            g.fillRoundRect(x, y, fillWidth, height, 12, 12);
        }

        // Border
        g.setColor(new Color(100, 120, 140));
        g.drawRoundRect(x, y, width, height, 12, 12);

        // Text
        g.setFont(new Font("Arial", Font.BOLD, 14));
        g.setColor(Color.WHITE);

        g.drawString("HP  " + health + " / " + maxHealth,
                x, y + 45);
    }


    private void drawLives(Graphics2D g, Player player) {
        int x = 30;
        int y = 100;
        int size = 24;
        int spacing = 12;

        int lives = player.getLives();
        int maxLives = 3;

        g.setFont(new Font("Arial", Font.BOLD, 13));
        g.setColor(Color.WHITE);
        g.drawString("LIVES", x, y - 12);

        for (int i = 0; i < maxLives; i++) {
            int heartX = x + i * (size + spacing);

            if (i < lives) {
                // Vida disponível
                g.setColor(new Color(255, 55, 90));
            } else {
                // Vida perdida
                g.setColor(new Color(55, 60, 75));
            }

            drawHeart(g, heartX, y, size);
        }
    }


    private void drawHeart(Graphics2D g, int x, int y, int size) {
        int[] xPoints = {
            x + size / 2,
            x + size,
            x + size,
            x + size / 2,
            x,
            x
        };

        int[] yPoints = {
            y + size / 3,
            y + size / 3,
            y + size * 2 / 3,
            y + size,
            y + size * 2 / 3,
            y + size / 3
        };

        Polygon heart = new Polygon(xPoints, yPoints, 6);

        g.fillPolygon(heart);
    }


    private void drawCrosshair(Graphics2D g, int mouseX, int mouseY) {
        g.setColor(Color.WHITE);

        int cx = mouseX;
        int cy = mouseY;

        // Pontas diagonais
        g.fillPolygon(
            new int[]{cx - 8, cx - 3, cx - 5},
            new int[]{cy - 8, cy - 5, cy - 3}, 3
        );

        g.fillPolygon(
            new int[]{cx + 8, cx + 3, cx + 5},
            new int[]{cy - 8, cy - 5, cy - 3}, 3
        );

        g.fillPolygon(
            new int[]{cx - 8, cx - 3, cx - 5},
            new int[]{cy + 8, cy + 5, cy + 3}, 3
        );

        g.fillPolygon(
            new int[]{cx + 8, cx + 3, cx + 5},
            new int[]{cy + 8, cy + 5, cy + 3}, 3
        );

        // Losango central
        Polygon center = new Polygon(
            new int[]{cx, cx + 2, cx, cx - 2},
            new int[]{cy - 2, cy, cy + 2, cy},
            4
        );

        g.drawPolygon(center);
    }

}
