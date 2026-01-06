package walking.game;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import walking.game.enums.Direction;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class WalkingBoardTest {

    @Test
    public void testSimpleInit() {
        WalkingBoard walkingboard = new WalkingBoard(3);
        for (int i = 0; i < walkingboard.getTiles().length; i++) {
            for (int j = 0; j < walkingboard.getTiles()[i].length; j++) {
                assertEquals(WalkingBoard.BASE_TILE_SCORE, walkingboard.getTiles()[i][j]);
            }
        }
    }

    @Test
    public void testCustomInit() {
        int[][] board = new int[][]{{1, 2, 3, 4}, {1, 2, 3}, {1, 2, 3, 4, 5}};
        WalkingBoard WB = new WalkingBoard(board);

        assertArrayEquals(new int[]{3, 3, 3, 4}, WB.getTiles()[0]);
        assertArrayEquals(new int[]{3, 3, 3}, WB.getTiles()[1]);
        assertArrayEquals(new int[]{3, 3, 3, 4, 5}, WB.getTiles()[2]);

        board[1][2] = 5;
        assertEquals(3, WB.getTiles()[1][2]);

        int a = WB.getTiles()[1][2];
        int b = WB.getTiles()[1][2];
        b = 1;
        assertEquals(a, WB.getTiles()[1][2]);
    }

    @Test
    public void testMoves() {
        WalkingBoard walkingboard = new WalkingBoard(4);
        assertEquals(3, walkingboard.moveAndSet(Direction.UP, 5));
        assertEquals(5, walkingboard.getTiles()[0][1]);

        assertEquals(3, walkingboard.moveAndSet(Direction.RIGHT, 2));
        assertEquals(3, walkingboard.getTiles()[1][1]);

        assertEquals(3, walkingboard.moveAndSet(Direction.UP, 6));
        assertEquals(6, walkingboard.getTiles()[1][2]);

        assertEquals(3, walkingboard.moveAndSet(Direction.LEFT, 9));
        assertEquals(9, walkingboard.getTiles()[0][2]);

        assertEquals(0, walkingboard.moveAndSet(Direction.LEFT, 5));
        assertEquals(9, walkingboard.getTiles()[0][2]);

        assertArrayEquals(new int[]{0, 2}, walkingboard.getPosition());
    }
}
