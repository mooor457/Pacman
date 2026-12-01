package model;

public class Pacman {
    public static final int RIGHT = 0;
    public static final int LEFT = 1;
    public static final int UP = 2;
    public static final int DOWN = 3;
    public static final int NONE = -1;

    private final int startRow;
    private final int startCol;
    private int row;
    private int col;
    private int direction = RIGHT;
    private boolean mouthOpen = true;

    public Pacman(int startRow, int startCol) {
        this.startRow = startRow;
        this.startCol = startCol;
        this.row = startRow;
        this.col = startCol;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public int getDirection() {
        return direction;
    }

    public static int nextRow(int row, int direction) {
        return switch (direction) {
            case UP -> row - 1;
            case DOWN -> row + 1;
            default -> row;
        };
    }

    public static int nextCol(int col, int direction) {
        return switch (direction) {
            case RIGHT -> col + 1;
            case LEFT -> col - 1;
            default -> col;
        };
    }

    public void move(int direction) {
        this.direction = direction;
        row = nextRow(row, direction);
        col = nextCol(col, direction);
    }

    public void resetPosition() {
        row = startRow;
        col = startCol;
    }

    public boolean isMouthOpen() {
        return mouthOpen;
    }

    public void toggleMouth() {
        mouthOpen = !mouthOpen;
    }
}
