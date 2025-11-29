package com.Agib.frontend.commands;

import com.Agib.frontend.GameManager;
import com.Agib.frontend.Player;

/**
 * Concrete command for restarting the game
 */
public class RestartCommand implements Command {
    private Player player;
    private GameManager gameManager;

    public RestartCommand(Player player, GameManager gameManager) {
        this.player = player;
        this.gameManager = gameManager;
    }

    @Override
    public void execute() {
        player.reset();
        gameManager.setScore(0);
    }
}