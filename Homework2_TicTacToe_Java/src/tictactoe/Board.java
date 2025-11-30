package tictactoe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Immutable generalized Tic-Tac-Toe board (m x m, k-in-a-row).
 * '.' denotes empty.
 */
public final class Board {
    private final int m;
    private final int k;
    private final char[][] grid;

    public Board(int m, int k) {
        if (m < 3) throw new IllegalArgumentException("m must be >= 3");
        if (k < 3 || k > m) throw new IllegalArgumentException("k must be in [3, m]");
        this.m = m;
        this.k = k;
        this.grid = new char[m][m];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < m; c++) {
                grid[r][c] = '.';
            }
        }
    }

    /** Copy constructor */
    public Board(Board other) {
        this.m = other.m;
        this.k = other.k;
        this.grid = new char[m][m];
        for (int r = 0; r < m; r++) {
            System.arraycopy(other.grid[r], 0, this.grid[r], 0, m);
        }
    }

    public int size() { return m; }
    public int winK() { return k; }
    public char at(int r, int c) { return grid[r][c]; }

    public boolean isEmpty(int r, int c) {
        return grid[r][c] == '.';
    }

    /** Returns a NEW board with the player placed. */
    public Board place(int r, int c, char player) {
        if (player != 'X' && player != 'O')
            throw new IllegalArgumentException("player must be X or O");
        if (!inBounds(r, c))
            throw new IllegalArgumentException("out of bounds");
        if (!isEmpty(r, c))
            throw new IllegalArgumentException("cell not empty");

        Board nb = new Board(this);
        nb.grid[r][c] = player;
        return nb;
    }

    /** Deterministically returns all legal moves (sorted lexicographically). */
    public List<Move> actions() {
        List<Move> moves = new ArrayList<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < m; c++) {
                if (grid[r][c] == '.') moves.add(new Move(r, c));
            }
        }
        Collections.sort(moves);
        return moves;
    }

    public boolean isFull() {
        for (int r = 0; r < m; r++)
            for (int c = 0; c < m; c++)
                if (grid[r][c] == '.') return false;
        return true;
    }

    /**
     * Returns 'X' if X wins, 'O' if O wins, else null.
     * Checks k-in-a-row over rows, cols, diagonals.
     */
    public Character winner() {
        int[][] dirs = {
                {0, 1},   // horizontal
                {1, 0},   // vertical
                {1, 1},   // diag \
                {1, -1}   // diag /
        };

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < m; c++) {
                char p = grid[r][c];
                if (p == '.') continue;

                for (int[] d : dirs) {
                    int dr = d[0], dc = d[1];
                    int count = 1;
                    int rr = r + dr, cc = c + dc;
                    while (inBounds(rr, cc) && grid[rr][cc] == p) {
                        count++;
                        if (count >= k) return p;
                        rr += dr;
                        cc += dc;
                    }
                }
            }
        }
        return null;
    }

    /** Terminal if win OR draw. */
    public boolean terminal() {
        return winner() != null || isFull();
    }

    /**
     * Utility:
     * +1 if X wins
     * -1 if O wins
     *  0 if draw
     * null otherwise
     */
    public Integer utility() {
        Character w = winner();
        if (w != null) return w == 'X' ? 1 : -1;
        if (isFull()) return 0;
        return null;
    }

    private boolean inBounds(int r, int c) {
        return r >= 0 && r < m && c >= 0 && c < m;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < m; c++) {
                sb.append(grid[r][c]).append(' ');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}