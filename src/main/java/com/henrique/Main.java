package com.henrique;

import com.henrique.core.Game;
import com.henrique.graphics.GameWindow;

public class Main {
    public static void main(String[] args) {
        Game game = new Game();
        GameWindow gameWindow = new GameWindow(game.getPanel());
    }
}