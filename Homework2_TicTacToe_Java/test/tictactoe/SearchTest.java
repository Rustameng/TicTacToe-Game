package tictactoe;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SearchTest {

    @Test
    void testABEqualsMinimax3x3() {
        Board b = new Board(3,3);
        b = b.place(0,0,'X');
        b = b.place(1,1,'O');
        b = b.place(0,1,'X');

        Search.Stats s1 = new Search.Stats();
        Search.Stats s2 = new Search.Stats();

        Move m1 = Search.minimax(b, s1);
        Move m2 = Search.minimaxAB(b, true, s2);

        assertEquals(m1, m2);
    }

    @Test
    void testImmediateBlock4x4k3() {
        Board b = new Board(4,3);

        b = b.place(1,0,'O');
        b = b.place(1,1,'O');

        b = b.place(0,0,'X');
        b = b.place(0,1,'X');

        Search.Stats stats = new Search.Stats();
        Move mv = Search.searchDepthLimited(b, 3, true, stats);

        assertEquals(new Move(0,2), mv); // X dərhal udur

    }

    @Test
    void testImmediateWin5x5k4() {
        Board b = new Board(5,4);

        b = b.place(2,0,'X');
        b = b.place(2,1,'X');
        b = b.place(2,2,'X');

        b = b.place(0,0,'O');
        b = b.place(0,1,'O');
        b = b.place(0,2,'O');

        Search.Stats stats = new Search.Stats();
        Move mv = Search.searchDepthLimited(b, 2, true, stats);

        assertEquals(new Move(2,3), mv);
    }
}