package tictactoe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    @Test
    void testHorizontalWin3x3() {
        Board b = new Board(3,3);
        b = b.place(0,0,'X');
        b = b.place(0,1,'X');
        b = b.place(0,2,'X');
        assertEquals('X', b.winner());
        assertTrue(b.terminal());
        assertEquals(1, b.utility());
    }

    @Test
    void testVerticalWin4x4k3() {
        Board b = new Board(4,3);
        b = b.place(0,1,'O');
        b = b.place(1,1,'O');
        b = b.place(2,1,'O');
        assertEquals('O', b.winner());
        assertEquals(-1, b.utility());
    }

    @Test
    void testDiagonalWin5x5k4() {
        Board b = new Board(5,4);
        b = b.place(0,0,'O');
        b = b.place(1,1,'O');
        b = b.place(2,2,'O');
        b = b.place(3,3,'O');
        assertEquals('O', b.winner());
    }
}