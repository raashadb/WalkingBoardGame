package walking.game;

import walking.game.enums.Direction;
import java.util.Arrays;

public class WalkingBoard {
    private int[][] tiles;
    private int x;
    private int y;
    public final static int BASE_TILE_SCORE = 3;

    public WalkingBoard(int size) {
        this.x = 0;
        this.y = 0;
        this.tiles = new int[size][size];
        for (int[] row : this.tiles) {
            Arrays.fill(row, BASE_TILE_SCORE);
        }
    }

    public WalkingBoard(int[][] tiles) {
        this.tiles = new int[tiles.length][];
        for (int i = 0; i < tiles.length; i++) {
            this.tiles[i] = Arrays.copyOf(tiles[i], tiles[i].length);
            for (int j = 0; j < this.tiles[i].length; j++) {
                this.tiles[i][j] = Math.max(this.tiles[i][j], BASE_TILE_SCORE);
            }
        }
    }

    public int[] getPosition() {
        return new int[] { x, y };
    }

    public boolean isValidPosition(int x, int y) {
        boolean isValidPos = x >= 0 && x < tiles.length && y >= 0 && y < tiles[0].length;
        return isValidPos;
    }

    public int[][] getTiles() {
        int[][] copy = new int[tiles.length][];
        for (int i = 0; i < tiles.length; i++) {
            copy[i] = new int[tiles[i].length];
            for (int j = 0; j < tiles[i].length; j++) {
                copy[i][j] = tiles[i][j];
            }
        }
        return copy;
    }

    public int getTile(int x, int y) {
        if (isValidPosition(x, y)) {
            return tiles[x][y];
        } else {
            throw new IllegalArgumentException("Invalid position");
        }
    }

    public static int getXStep(Direction direction) {
        switch (direction) {
            case RIGHT:
                return 1;
            case LEFT:
                return -1;
            default:
                return 0;
        }
    }

    public static int getYStep(Direction direction) {
        switch (direction) {
            case UP:
                return 1;
            case DOWN:
                return -1;
            default:
                return 0;
        }
    }

    public int moveAndSet(Direction direction, int value) {
        int newX = this.x + getXStep(direction);
        int newY = this.y + getYStep(direction);
        if (isValidPosition(newX, newY)) {
            int oldValue = this.tiles[newX][newY];
            this.x = newX;
            this.y = newY;
            if (value > oldValue) {
                this.tiles[this.x][this.y] = value;
            }
            return oldValue;
        } else {
            return 0;
        }
    }
}
