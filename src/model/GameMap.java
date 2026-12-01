package model;

public class GameMap {
    public static final int EMPTY = 0;
    public static final int WALL = 1;
    public static final int COIN = 2;

    private static final int TILE_SIZE = 30;
    private static final int ROWS = 15;
    private static final int COLS = 19;

    private final int[][] map = {
            {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1},
            {1,2,2,2,2,2,2,2,1,2,2,2,2,2,2,2,2,2,1},
            {1,2,1,1,1,2,1,2,1,2,1,2,1,1,1,2,1,2,1},
            {1,2,2,2,1,2,1,2,2,2,1,2,1,2,2,2,1,2,1},
            {1,1,1,2,1,2,1,1,1,2,1,2,1,2,1,1,1,2,1},
            {1,2,2,2,2,2,2,2,1,2,2,2,1,2,2,2,2,2,1},
            {1,2,1,1,1,1,1,2,1,1,1,2,1,2,1,1,1,2,1},
            {1,2,2,2,2,2,1,2,2,2,2,2,2,2,1,2,2,2,1},
            {1,1,1,1,1,2,1,1,1,2,1,1,1,2,1,1,1,2,1},
            {1,2,2,2,1,2,2,2,1,2,2,2,1,2,2,2,1,2,1},
            {1,2,1,2,1,1,1,2,1,1,1,2,1,1,1,2,1,2,1},
            {1,2,1,2,2,2,2,2,2,2,2,2,2,2,2,2,1,2,1},
            {1,2,1,1,1,1,1,1,1,2,1,1,1,1,1,1,1,2,1},
            {1,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,2,1},
            {1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,1}
    };

    public boolean collectCoin(int row, int col) {
        if (map[row][col] == COIN) {
            map[row][col] = EMPTY;
            return true;
        }
        return false;
    }

    public boolean hasCoins() {
        for (int[] row : map) {
            for (int tile : row) {
                if (tile == COIN) return true;
            }
        }
        return false;
    }

    public boolean isWalkable(int row, int col) {
        return row >= 0 && row < ROWS && col >= 0 && col < COLS && map[row][col] != WALL;
    }

    public int getTile(int row, int col) {
        return map[row][col];
    }

    public int getTileSize() {
        return TILE_SIZE;
    }

    public int getRows() {
        return ROWS;
    }

    public int getCols() {
        return COLS;
    }
}
