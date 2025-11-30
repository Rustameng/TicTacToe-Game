package tictactoe;

import java.util.Scanner;

/**
 * Console runner:
 * AI plays X, user plays O.
 */
public final class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int m = 3, k = 3;
        int depth = 6;
        boolean ordering = true;

        System.out.print("Board size m (default 3): ");
        String ms = sc.nextLine().trim();
        if (!ms.isEmpty()) m = Integer.parseInt(ms);

        System.out.print("Win length k (default 3): ");
        String ks = sc.nextLine().trim();
        if (!ks.isEmpty()) k = Integer.parseInt(ks);

        if (m > 3) {
            System.out.print("Search depth (default 6): ");
            String ds = sc.nextLine().trim();
            if (!ds.isEmpty()) depth = Integer.parseInt(ds);

            System.out.print("Use move ordering? (true/false, default true): ");
            String os = sc.nextLine().trim();
            if (!os.isEmpty()) ordering = Boolean.parseBoolean(os);
        }

        Board b = GameEngine.initialState(m, k);

        while (!b.terminal()) {
            char p = GameEngine.player(b);
            System.out.println("\nCurrent board:\n" + b);

            if (p == 'X') {
                Search.Stats stats = new Search.Stats();
                Move mv;

                if (m == 3) {
                    mv = Search.minimax(b, stats);
                } else {
                    mv = Search.searchDepthLimited(b, depth, ordering, stats);
                }

                System.out.println("AI (X) plays: " + mv + " | nodes expanded=" + stats.nodesExpanded);
                b = b.place(mv.row, mv.col, 'X');

            } else {
                System.out.print("Your move (row col): ");
                int r = sc.nextInt();
                int c = sc.nextInt();
                b = b.place(r, c, 'O');
            }
        }

        System.out.println("\nFinal board:\n" + b);
        Character w = b.winner();
        if (w == null) System.out.println("Draw!");
        else System.out.println("Winner: " + w);
    }
}