package tictactoe;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Minimax, Alpha-Beta, Depth-limited Alpha-Beta with heuristics.
 * Deterministic tie-break and optional move ordering.
 */
public final class Search {

    private Search() {}

    /** Count expanded nodes for reporting. */
    public static class Stats {
        public long nodesExpanded = 0;
    }

    private static class Result {
        int value;
        Move bestMove;
        Result(int v, Move m) { value = v; bestMove = m; }
    }

    // -----------------------------------------------------------------------
    // PLAIN MINIMAX (used as oracle for 3x3 only)
    // -----------------------------------------------------------------------
    public static Move minimax(Board b, Stats stats) {
        char p = GameEngine.player(b);
        return minimaxValue(b, p, stats).bestMove;
    }

    private static Result minimaxValue(Board b, char playerToMove, Stats stats) {
        stats.nodesExpanded++;

        Integer util = b.utility();
        if (util != null) return new Result(util, null);

        List<Move> moves = b.actions();
        Move best = null;

        if (playerToMove == 'X') {
            int bestVal = Integer.MIN_VALUE;
            for (Move mv : moves) {
                Board nb = b.place(mv.row, mv.col, 'X');
                int val = minimaxValue(nb, 'O', stats).value;

                if (val > bestVal || (val == bestVal && mv.compareTo(best) < 0)) {
                    bestVal = val;
                    best = mv;
                }
            }
            return new Result(bestVal, best);

        } else {
            int bestVal = Integer.MAX_VALUE;
            for (Move mv : moves) {
                Board nb = b.place(mv.row, mv.col, 'O');
                int val = minimaxValue(nb, 'X', stats).value;

                if (val < bestVal || (val == bestVal && mv.compareTo(best) < 0)) {
                    bestVal = val;
                    best = mv;
                }
            }
            return new Result(bestVal, best);
        }
    }

    // -----------------------------------------------------------------------
    // ALPHA-BETA (full search for 3x3)
    // -----------------------------------------------------------------------
    public static Move minimaxAB(Board b, boolean useMoveOrdering, Stats stats) {
        char p = GameEngine.player(b);
        return alphabeta(b, p, Integer.MIN_VALUE, Integer.MAX_VALUE, useMoveOrdering, stats).bestMove;
    }

    private static Result alphabeta(
            Board b,
            char playerToMove,
            int alpha,
            int beta,
            boolean useMoveOrdering,
            Stats stats
    ) {
        stats.nodesExpanded++;

        Integer util = b.utility();
        if (util != null) return new Result(util, null);

        List<Move> moves = b.actions();
        if (useMoveOrdering) moves = orderMoves(b, moves);

        Move best = null;

        if (playerToMove == 'X') {
            int bestVal = Integer.MIN_VALUE;

            for (Move mv : moves) {
                Board nb = b.place(mv.row, mv.col, 'X');
                int val = alphabeta(nb, 'O', alpha, beta, useMoveOrdering, stats).value;

                if (val > bestVal || (val == bestVal && mv.compareTo(best) < 0)) {
                    bestVal = val;
                    best = mv;
                }

                alpha = Math.max(alpha, bestVal);
                if (alpha >= beta) break; // prune
            }

            return new Result(bestVal, best);

        } else {
            int bestVal = Integer.MAX_VALUE;

            for (Move mv : moves) {
                Board nb = b.place(mv.row, mv.col, 'O');
                int val = alphabeta(nb, 'X', alpha, beta, useMoveOrdering, stats).value;

                if (val < bestVal || (val == bestVal && mv.compareTo(best) < 0)) {
                    bestVal = val;
                    best = mv;
                }

                beta = Math.min(beta, bestVal);
                if (alpha >= beta) break;
            }

            return new Result(bestVal, best);
        }
    }

    // -----------------------------------------------------------------------
    // DEPTH-LIMITED ALPHA-BETA for m>3
    // -----------------------------------------------------------------------
    public static Move searchDepthLimited(Board b, int depth, boolean useMoveOrdering, Stats stats) {
        char p = GameEngine.player(b);
        return alphabetaDepth(b, p, depth, Integer.MIN_VALUE, Integer.MAX_VALUE, useMoveOrdering, stats).bestMove;
    }

    private static Result alphabetaDepth(
            Board b,
            char playerToMove,
            int depth,
            int alpha,
            int beta,
            boolean useMoveOrdering,
            Stats stats
    ) {
        stats.nodesExpanded++;

        Integer util = b.utility();
        if (util != null) return new Result(util * 1_000_000, null);

        if (depth == 0) {
            return new Result(Heuristics.evaluate(b), null);
        }

        List<Move> moves = b.actions();
        if (useMoveOrdering) moves = orderMoves(b, moves);

        Move best = null;

        if (playerToMove == 'X') {
            int bestVal = Integer.MIN_VALUE;

            for (Move mv : moves) {
                Board nb = b.place(mv.row, mv.col, 'X');
                int val = alphabetaDepth(nb, 'O', depth - 1, alpha, beta, useMoveOrdering, stats).value;

                if (val > bestVal || (val == bestVal && mv.compareTo(best) < 0)) {
                    bestVal = val;
                    best = mv;
                }

                alpha = Math.max(alpha, bestVal);
                if (alpha >= beta) break;
            }

            return new Result(bestVal, best);

        } else {
            int bestVal = Integer.MAX_VALUE;

            for (Move mv : moves) {
                Board nb = b.place(mv.row, mv.col, 'O');
                int val = alphabetaDepth(nb, 'X', depth - 1, alpha, beta, useMoveOrdering, stats).value;

                if (val < bestVal || (val == bestVal && mv.compareTo(best) < 0)) {
                    bestVal = val;
                    best = mv;
                }

                beta = Math.min(beta, bestVal);
                if (alpha >= beta) break;
            }

            return new Result(bestVal, best);
        }
    }

    // -----------------------------------------------------------------------
    // MOVE ORDERING (center-first)
    // -----------------------------------------------------------------------
    private static List<Move> orderMoves(Board b, List<Move> moves) {
        int m = b.size();
        int center = m / 2;

        List<Move> ordered = new ArrayList<>(moves);
        ordered.sort(
                Comparator
                        .comparingInt((Move mv) -> Math.abs(mv.row - center) + Math.abs(mv.col - center))
                        .thenComparing(mv -> mv)
        );
        return ordered;
    }
}