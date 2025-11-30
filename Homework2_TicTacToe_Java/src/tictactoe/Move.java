package tictactoe;

import java.util.Objects;

/**
 * A move on the board (row, col).
 * Comparable to ensure deterministic tie-breaking (lexicographic).
 */
public final class Move implements Comparable<Move> {
    public final int row;
    public final int col;

    public Move(int row, int col) {
        this.row = row;
        this.col = col;
    }

    @Override
    public int compareTo(Move other) {
        if (this.row != other.row) return Integer.compare(this.row, other.row);
        return Integer.compare(this.col, other.col);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Move)) return false;
        Move m = (Move) o;
        return row == m.row && col == m.col;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, col);
    }

    @Override
    public String toString() {
        return "(" + row + "," + col + ")";
    }
}