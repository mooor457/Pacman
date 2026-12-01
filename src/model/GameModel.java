package model;

import database.Database;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameModel {
    private static final int COIN_POINTS = 10;
    private static final int START_LIVES = 3;

    private final GameMap gameMap;
    private final Pacman pacman;
    private final List<Ghost> ghosts;
    private final Database database;

    private int score;
    private int lives;
    private int currentDirection = Pacman.NONE;
    private int requestedDirection = Pacman.NONE;

    public GameModel() {
        this(new Database());
    }

    public GameModel(Database database) {
        this.database = database;
        this.gameMap = new GameMap();
        this.pacman = new Pacman(1, 1);
        this.score = 0;
        this.lives = START_LIVES;

        ghosts = new ArrayList<>();
        ghosts.add(new Ghost(7, 8));
        ghosts.add(new Ghost(7, 9));
        ghosts.add(new Ghost(7, 10));
    }

    public GameMap getGameMap() {
        return gameMap;
    }

    public Pacman getPacman() {
        return pacman;
    }

    public List<Ghost> getGhosts() {
        return Collections.unmodifiableList(ghosts);
    }

    public int getScore() {
        return score;
    }

    public int getLives() {
        return lives;
    }

    public boolean isWon() {
        return !gameMap.hasCoins();
    }

    public boolean isGameOver() {
        return lives <= 0 || isWon();
    }

    public void requestDirection(int direction) {
        requestedDirection = direction;
    }

    public void stepPacman() {
        if (isGameOver()) return;

        if (canMove(requestedDirection)) currentDirection = requestedDirection;
        if (!canMove(currentDirection)) return;

        pacman.move(currentDirection);
        if (gameMap.collectCoin(pacman.getRow(), pacman.getCol())) {
            score += COIN_POINTS;
        }
        pacman.toggleMouth();

        checkCollision();
    }

    public void stepGhosts() {
        if (isGameOver()) return;

        for (Ghost ghost : ghosts) {
            ghost.move(gameMap);
        }
        checkCollision();
    }

    private boolean canMove(int direction) {
        if (direction < Pacman.RIGHT || direction > Pacman.DOWN) return false;
        return gameMap.isWalkable(
                Pacman.nextRow(pacman.getRow(), direction),
                Pacman.nextCol(pacman.getCol(), direction));
    }

    private void checkCollision() {
        for (Ghost ghost : ghosts) {
            if (pacman.getRow() == ghost.getRow() && pacman.getCol() == ghost.getCol()) {
                loseLife();
                return;
            }
        }
    }

    private void loseLife() {
        lives--;
        pacman.resetPosition();
        currentDirection = Pacman.NONE;
        requestedDirection = Pacman.NONE;
        for (Ghost ghost : ghosts) {
            ghost.resetPosition();
        }
    }

    public void saveScore(String playerName) {
        database.saveScore(playerName, score);
    }

    public List<ScoreEntry> getHighScores() {
        return database.getHighScores();
    }
}
