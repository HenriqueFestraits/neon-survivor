package com.henrique.graphics;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;

/** Carrega e prepara os sprites usados pelo jogo. */
public final class SpriteAssets {
    // Ordem: S, SE, E, NE, N, NW, W, SW.
    private static final BufferedImage[][] PLAYER_IDLE = new BufferedImage[8][4];
    private static final BufferedImage[][] PLAYER_MOVE = new BufferedImage[8][4];
    private static final BufferedImage[][] DRONE_FRAMES = new BufferedImage[8][4];
    public static BufferedImage RUNNER, TANK, SLASH;

    static {
        try {
            BufferedImage atlas = ImageIO.read(SpriteAssets.class.getResourceAsStream("/neon_atlas.png"));
            BufferedImage[] idle = new BufferedImage[4];
            BufferedImage[] move = new BufferedImage[4];

            for (int frame = 0; frame < 4; frame++) {
                idle[frame] = atlas.getSubimage(frame * 32, 0, 32, 32);
                move[frame] = atlas.getSubimage(frame * 32, 32, 32, 32);
            }

            BufferedImage drone = atlas.getSubimage(0, 64, 32, 32);
            RUNNER = atlas.getSubimage(32, 64, 32, 32);
            TANK = atlas.getSubimage(64, 64, 32, 32);
            SLASH = atlas.getSubimage(96, 64, 32, 32);

            for (int direction = 0; direction < 8; direction++) {
                double angle = direction * Math.PI / 4.0;
                for (int frame = 0; frame < 4; frame++) {
                    PLAYER_IDLE[direction][frame] = orient(idle[frame], angle);
                    PLAYER_MOVE[direction][frame] = orient(move[frame], angle);
                    DRONE_FRAMES[direction][frame] = orient(drone, angle);
                }
            }
        } catch (IOException | NullPointerException e) {
            System.err.println("Falha ao carregar neon_atlas.png: " + e.getMessage());
        }
    }

    private SpriteAssets() {}

    /*
     * O atlas atual possui arte frontal. Preparamos oito imagens direcionais
     * uma única vez no carregamento; entidades apenas selecionam um frame.
     * Assim não há rotação contínua durante o render do jogo.
     */
    private static BufferedImage orient(BufferedImage source, double angle) {
        if (source == null) return null;
        BufferedImage result = new BufferedImage(32, 32, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = result.createGraphics();
        AffineTransform transform = new AffineTransform();
        transform.translate(16, 16);
        transform.rotate(angle);
        transform.translate(-16, -16);
        g.drawImage(source, transform, null);
        g.dispose();
        return result;
    }

    public static BufferedImage playerFrame(boolean moving, int direction, long time) {
        BufferedImage[][] animation = moving ? PLAYER_MOVE : PLAYER_IDLE;
        int frame = (int) ((time / (moving ? 110 : 220)) % 4);
        return animation[direction][frame];
    }

    public static BufferedImage droneFrame(int direction, long time) {
        return DRONE_FRAMES[direction][(int) ((time / 150) % 4)];
    }

    public static int directionTo(double dx, double dy) {
        if (dx == 0 && dy == 0) return 0;
        int direction = (int) Math.round(Math.atan2(dy, dx) / (Math.PI / 4.0));
        // atan2: direita=0; converte para nossa ordem, que começa em baixo.
        return Math.floorMod(direction + 2, 8);
    }
}
