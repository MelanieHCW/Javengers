package games.tictactoe;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Computer-Gegner, Version 1 (eine Stufe).
 *
 * Reihenfolge:
 * 1. gewinnen, wenn möglich
 * 2. sonst den Sieg des Gegners blocken
 * 3. sonst Mitte, dann eine freie Ecke, dann zufällig
 *
 * Ein stärkerer Gegner kommt laut MVP erst später.
 */
public class ComputerPlayer {

    private static final int CENTER = 4;
    private static final int[] CORNERS = {0, 2, 6, 8};

    private final Mark me;
    private final Random random;

    public ComputerPlayer(Mark me) {
        this(me, new Random());
    }

    /** Mit eigenem Random, damit Tests immer gleich laufen. */
    public ComputerPlayer(Mark me, Random random) {
        this.me = me;
        this.random = random;
    }

    /** Wählt ein freies Feld (0 bis 8) oder -1, wenn keins frei ist. */
    public int chooseMove(Mark[] board) {
        int move = findWinningMove(board, me);
        if (move >= 0) {
            return move;
        }
        move = findWinningMove(board, me.other());
        if (move >= 0) {
            return move;
        }
        if (board[CENTER] == null) {
            return CENTER;
        }
        List<Integer> freeCorners = new ArrayList<>();
        for (int c : CORNERS) {
            if (board[c] == null) {
                freeCorners.add(c);
            }
        }
        if (!freeCorners.isEmpty()) {
            return freeCorners.get(random.nextInt(freeCorners.size()));
        }
        List<Integer> free = new ArrayList<>();
        for (int i = 0; i < board.length; i++) {
            if (board[i] == null) {
                free.add(i);
            }
        }
        return free.isEmpty() ? -1 : free.get(random.nextInt(free.size()));
    }

    /** Feld, mit dem `who` sofort eine Reihe schließt, sonst -1. */
    static int findWinningMove(Mark[] board, Mark who) {
        for (int[] line : TicTacToeLogic.LINES) {
            int count = 0;
            int empty = -1;
            for (int i : line) {
                if (board[i] == who) {
                    count++;
                } else if (board[i] == null) {
                    empty = i;
                }
            }
            if (count == 2 && empty >= 0) {
                return empty;
            }
        }
        return -1;
    }

    public Mark getMark() {
        return me;
    }
}
