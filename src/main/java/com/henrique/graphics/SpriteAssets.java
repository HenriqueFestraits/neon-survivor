package com.henrique.graphics;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;

/** Atlas de sprites do Neon Survivor. */
public final class SpriteAssets {
    private static final BufferedImage[] IDLE = new BufferedImage[4];
    private static final BufferedImage[] MOVE = new BufferedImage[4];
    public static BufferedImage DRONE, RUNNER, TANK, SLASH;

    static {
        try {
            BufferedImage atlas = ImageIO.read(SpriteAssets.class.getResourceAsStream("/neon_atlas.png"));
            for (int i = 0; i < 4; i++) {
                IDLE[i] = atlas.getSubimage(i * 32, 0, 32, 32);
                MOVE[i] = atlas.getSubimage(i * 32, 32, 32, 32);
            }
            DRONE = atlas.getSubimage(0, 64, 32, 32);
            RUNNER = atlas.getSubimage(32, 64, 32, 32);
            TANK = atlas.getSubimage(64, 64, 32, 32);
            SLASH = atlas.getSubimage(96, 64, 32, 32);
        } catch (IOException | NullPointerException e) {
            System.err.println("Falha ao carregar neon_atlas.png: " + e.getMessage());
        }
    }

    private SpriteAssets() {}

    public static BufferedImage playerFrame(boolean moving, long time) {
        BufferedImage[] frames = moving ? MOVE : IDLE;
        return frames[(int) ((time / (moving ? 110 : 220)) % frames.length)];
    }
}
