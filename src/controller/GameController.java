package controller;

import model.GameModel;
import model.Pacman;
import view.GameView;

import javax.swing.Timer;

public class GameController {
    private static final int PACMAN_DELAY = 140;
    private static final int GHOST_DELAY = 350;

    private final GameModel gameModel;
    private final GameView gameView;
    private final Timer pacmanTimer;
    private final Timer ghostTimer;
    private boolean gameEnded = false;

    public GameController(GameModel gameModel, GameView gameView) {
        this.gameModel = gameModel;
        this.gameView = gameView;

        pacmanTimer = new Timer(PACMAN_DELAY, e -> tick(gameModel::stepPacman));
        ghostTimer = new Timer(GHOST_DELAY, e -> tick(gameModel::stepGhosts));

        gameView.addScoreboardListener(e -> openScoreboard());
        setupControls();

        pacmanTimer.start();
        ghostTimer.start();
    }

    private void setupControls() {
        gameView.bindKey("RIGHT", () -> gameModel.requestDirection(Pacman.RIGHT));
        gameView.bindKey("LEFT", () -> gameModel.requestDirection(Pacman.LEFT));
        gameView.bindKey("UP", () -> gameModel.requestDirection(Pacman.UP));
        gameView.bindKey("DOWN", () -> gameModel.requestDirection(Pacman.DOWN));
    }

    private void tick(Runnable step) {
        if (gameEnded) return;

        step.run();
        gameView.refresh();

        if (gameModel.isGameOver()) {
            endGame();
        }
    }

    private void endGame() {
        gameEnded = true;
        stopTimers();

        String playerName = gameView.askPlayerName();
        if (playerName != null && !playerName.isBlank()) {
            gameModel.saveScore(playerName.trim());
        }

        gameView.showGameOver(gameModel.getScore(), gameModel.isWon());
        openScoreboard();
    }

    private void openScoreboard() {
        boolean wasRunning = pacmanTimer.isRunning();
        stopTimers();

        gameView.showScoreboard(gameModel.getHighScores());

        if (wasRunning && !gameEnded) {
            pacmanTimer.start();
            ghostTimer.start();
        }
    }

    private void stopTimers() {
        pacmanTimer.stop();
        ghostTimer.stop();
    }
}
