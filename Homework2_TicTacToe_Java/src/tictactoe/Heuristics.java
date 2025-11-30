package tictactoe;

/**
 * Domain-specific evaluation for m>3.
 *
 * Idea:
 * We slide a k-length window over every row/col/diag.
 * If a window contains both X and O -> score 0 (blocked)
 * Else score grows as 10^(count of player marks).
 */
public final class Heuristics {

    private Heuristics() {}

    public static int evaluate(Board b) {
        Character w = b.winner();
        if (w != null) return (w == 'X') ? 1_000_000 : -1_000_000;

        int m = b.size();
        int k = b.winK();
        int score = 0;

        // horizontal windows
        score += evalWindows(b, 0, 1, m, k);
        // vertical windows
        score += evalWindows(b, 1, 0, m, k);
        // diag \
        score += evalWindows(b, 1, 1, m, k);
        // diag /
        score += evalWindows(b, 1, -1, m, k);

        return score;
    }

    private static int evalWindows(Board b, int dr, int dc, int m, int k) {
        int total = 0;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < m; c++) {
                int endR = r + dr * (k - 1);
                int endC = c + dc * (k - 1);
                if (endR < 0 || endR >= m || endC < 0 || endC >= m) continue;

                int xCount = 0, oCount = 0;
                for (int t = 0; t < k; t++) {
                    char cell = b.at(r + dr * t, c + dc * t);
                    if (cell == 'X') xCount++;
                    else if (cell == 'O') oCount++;
                }

                total += windowScore(xCount, oCount);
            }
        }

        return total;
    }

    private static int windowScore(int xCount, int oCount) {
        if (xCount > 0 && oCount > 0) return 0; // blocked
        if (xCount == 0 && oCount == 0) return 0;

        int n = (xCount > 0) ? xCount : oCount;
        int base = (int) Math.pow(10, n);

        return (xCount > 0) ? base : -base;
    }
}