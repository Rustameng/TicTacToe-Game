package tictactoe;

/**
 * Pure game rules utilities.
 */
public final class GameEngine {

    private GameEngine() {}

    public static Board initialState(int m, int k) {
        return new Board(m, k);
    }

    /**
     * Player to move:
     * X first. If X count == O count -> X else O.
     */
    public static char player(Board b) {
        int x = 0, o = 0;
        for (int r = 0; r < b.size(); r++) {
            for (int c = 0; c < b.size(); c++) {
                if (b.at(r, c) == 'X') x++;
                else if (b.at(r, c) == 'O') o++;
            }
        }
        return (x == o) ? 'X' : 'O';
    }

    public static Board result(Board b, Move a) {
        char p = player(b);
        return b.place(a.row, a.col, p);
    }
}