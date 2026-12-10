package games.tictactoe;

/**
 * Spielregeln für Tic-Tac-Toe, ohne JavaFX.
 *
 * Felder sind von 0 bis 8 nummeriert:
 * <pre>
 *  0 | 1 | 2
 *  3 | 4 | 5
 *  6 | 7 | 8
 * </pre>
 *
 * Regeln laut Figma (Seite "Tic-Tac-Toe"):
 * Runde 1 beginnt X, danach wechselt der Start jede Runde, auch nach Unentschieden.
 * Siege und Unentschieden werden über alle Runden gezählt.
 */
public class TicTacToeLogic {

    /** Alle 8 möglichen Gewinnreihen. */
    static final int[][] LINES = {
        {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // Zeilen
        {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // Spalten
        {0, 4, 8}, {2, 4, 6}             // Diagonalen
    };

    private final Mark[] board = new Mark[9];
    private Mark starter = Mark.X;
    private Mark current = Mark.X;
    private Mark winner;
    private int[] winningLine;
    private int round = 1;

    private int winsX;
    private int winsO;
    private int draws;

    /** Setzt das Zeichen des aktuellen Spielers auf das Feld. */
    public MoveResult place(int index) {
        if (isOver()) {
            return MoveResult.ALREADY_OVER;
        }
        if (index < 0 || index > 8) {
            return MoveResult.INVALID;
        }
        if (board[index] != null) {
            return MoveResult.OCCUPIED;
        }
        board[index] = current;
        checkWinner();
        if (winner != null) {
            if (winner == Mark.X) {
                winsX++;
            } else {
                winsO++;
            }
            return MoveResult.GAME_OVER;
        }
        if (isBoardFull()) {
            draws++;
            return MoveResult.GAME_OVER;
        }
        current = current.other();
        return MoveResult.OK;
    }

    /** Startet die nächste Runde. Der Startspieler wechselt. Punkte bleiben. */
    public void nextRound() {
        clearBoard();
        starter = starter.other();
        current = starter;
        round++;
    }

    /** Alles auf Anfang: Runde 1, X beginnt, Punkte auf 0. */
    public void reset() {
        clearBoard();
        starter = Mark.X;
        current = Mark.X;
        round = 1;
        winsX = 0;
        winsO = 0;
        draws = 0;
    }

    private void clearBoard() {
        for (int i = 0; i < board.length; i++) {
            board[i] = null;
        }
        winner = null;
        winningLine = null;
    }

    private void checkWinner() {
        for (int[] line : LINES) {
            Mark a = board[line[0]];
            if (a != null && a == board[line[1]] && a == board[line[2]]) {
                winner = a;
                winningLine = line.clone();
                return;
            }
        }
    }

    private boolean isBoardFull() {
        for (Mark m : board) {
            if (m == null) {
                return false;
            }
        }
        return true;
    }

    /** Spiel vorbei: jemand hat gewonnen oder alle Felder sind voll. */
    public boolean isOver() {
        return winner != null || isBoardFull();
    }

    /** Unentschieden: alle Felder voll, keine Reihe. */
    public boolean isDraw() {
        return winner == null && isBoardFull();
    }

    /** Gewinner oder null, wenn (noch) niemand gewonnen hat. */
    public Mark getWinner() {
        return winner;
    }

    /** Die drei Felder der Gewinnreihe oder null. Für das Aufleuchten im View. */
    public int[] getWinningLine() {
        return winningLine == null ? null : winningLine.clone();
    }

    /** Zeichen auf dem Feld oder null, wenn leer. */
    public Mark getCell(int index) {
        return board[index];
    }

    /** Kopie des Spielfelds (für Computer-Spieler und Tests). */
    public Mark[] getBoard() {
        return board.clone();
    }

    public boolean isEmpty(int index) {
        return board[index] == null;
    }

    public Mark getCurrent() {
        return current;
    }

    public Mark getStarter() {
        return starter;
    }

    public int getRound() {
        return round;
    }

    public int getWinsX() {
        return winsX;
    }

    public int getWinsO() {
        return winsO;
    }

    public int getDraws() {
        return draws;
    }
}
