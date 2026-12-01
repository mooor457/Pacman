package model;

import java.util.Random;

public class Ghost {
    private static final int[][] DIRECTIONS = {{0, 1}, {0, -1}, {-1, 0}, {1, 0}};

    private final int startRow, startCol;
    private final Random random = new Random();
    private int row, col;
    private boolean animationFrame = false;

    public Ghost(int row, int col) {
        this.row = row;
        this.col = col;
        this.startRow = row;
        this.startCol = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean getAnimationFrame() {
        return animationFrame;
    }

    public void move(GameMap gameMap) {
        int[] validDirections = new int[DIRECTIONS.length];
        int count = 0;

        for (int i = 0; i < DIRECTIONS.length; i++) {
            if (gameMap.isWalkable(row + DIRECTIONS[i][0], col + DIRECTIONS[i][1])) {
                validDirections[count++] = i;
            }
        }

        if (count == 0) {
            return;
        }

        int selected = validDirections[random.nextInt(count)];
        row += DIRECTIONS[selected][0];
        col += DIRECTIONS[selected][1];

        animationFrame = !animationFrame;
    }

    public void resetPosition() {
        row = startRow;
        col = startCol;
    }
}
