
package com.henrique.weapons;

import com.henrique.entities.Enemy;
import com.henrique.entities.EnemyManager;
import com.henrique.entities.Player;
import com.henrique.input.InputHandler;

import java.awt.*;
import java.awt.geom.Arc2D;
import java.util.HashSet;
import java.util.Set;

public class Sword {

    private final int damage = 25;
    private final double range = 65;
    private final double attackAngle = 100;

    private final long attackDuration = 250;
    private final long cooldown = 450;

    private boolean attacking = false;

    private long attackStartTime;
    private long lastAttackTime;

    private double directionAngle;

    private Set<Enemy> hitEnemies = new HashSet<>();

    public void update(InputHandler input, Player player,
                       EnemyManager enemyManager) {

        long currentTime = System.currentTimeMillis();

        // Inicia o ataque
        if (input.consumeAttackPressed()
                && currentTime - lastAttackTime >= cooldown) {

            attacking = true;
            attackStartTime = currentTime;
            lastAttackTime = currentTime;

            int centerX = player.getX() + 20;
            int centerY = player.getY() + 20;

            directionAngle = Math.atan2(
                    input.getMouseY() - centerY,
                    input.getMouseX() - centerX
            );

            hitEnemies.clear();
        }

        if (attacking) {

            if (currentTime - attackStartTime >= attackDuration) {
                attacking = false;
            } else {
                checkHits(player, enemyManager);
            }
        }
    }

    private void checkHits(Player player, EnemyManager enemyManager) {

        int playerCenterX = player.getX() + 20;
        int playerCenterY = player.getY() + 20;

        for (Enemy enemy : enemyManager.getEnemies()) {

            if (hitEnemies.contains(enemy)) {
                continue;
            }

            Rectangle bounds = enemy.getBounds();

            double enemyCenterX = bounds.getCenterX();
            double enemyCenterY = bounds.getCenterY();

            double dx = enemyCenterX - playerCenterX;
            double dy = enemyCenterY - playerCenterY;

            double distance = Math.sqrt(dx * dx + dy * dy);

            if (distance > range + 15) {
                continue;
            }

            double enemyAngle = Math.atan2(dy, dx);

            double angleDifference = Math.atan2(
                    Math.sin(enemyAngle - directionAngle),
                    Math.cos(enemyAngle - directionAngle)
            );

            double halfAngle = Math.toRadians(attackAngle / 2);

            if (Math.abs(angleDifference) <= halfAngle) {

                enemy.takeDamage(damage);
                hitEnemies.add(enemy);
            }
        }
    }

    public void render(Graphics2D g, Player player) {

        if (!attacking) {
            return;
        }

        long elapsed = System.currentTimeMillis() - attackStartTime;

        float progress = Math.min(1f,
                (float) elapsed / attackDuration);

        int alpha = (int) (255 * (1f - progress));

        int centerX = player.getX() + 20;
        int centerY = player.getY() + 20;

        int radius = (int) range;

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        g2.setColor(new Color(0, 230, 255, alpha));
        g2.setStroke(new BasicStroke(
                5f,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
        ));

        double angleDegrees = Math.toDegrees(directionAngle);

        Arc2D.Double slash = new Arc2D.Double(
                centerX - radius,
                centerY - radius,
                radius * 2,
                radius * 2,
                -angleDegrees - attackAngle / 2,
                attackAngle,
                Arc2D.OPEN
        );

        g2.draw(slash);

        g2.dispose();
    }
}
