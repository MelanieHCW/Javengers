package games.tangle;

/** Spielregeln von Tangle (aus meinem GameJam, aus Python übersetzt und überarbeitet), ohne JavaFX. */
public final class TangleLogic {
    static final int POINTS_PER_TILE = 1; // +1 Punkt für jeden Zug
    static final int STUCK_PENALTY = 5; // -5 Punkte, für den, der nicht mehr drangekommen ist
    static final int LAST_MOVE_BONUS = 5; // +5 Punkte, für den, der das Spiel beendet

    private final int playerCount;
    private final int size;
    private final Tile[][] board; // [y][x]
    private final int[][] playerAtPosition; // Spielernummer pro Feld, -1 = niemand
    private final int[] scores; // Punkte pro Spielernummer

    private Pos head; // Das feld von wo aus der nächste zug gemacht wird, also der "head"
    private int current = 0; // Spielernummer am Zug
    private int lastPlacer = -1; // -1 = noch niemand
    private int stuckPlayer = -1;
    private boolean over = false;


    /** Feld aus Text: '.' frei, '#' Hindernis, 'S' Start. */
    public TangleLogic(int playerCount, String... rows) { // rows = das Anfangsfeld als String[], mit Strings in der Länge vom Array selber
        if (playerCount < 2 || playerCount > 4) {
            throw new IllegalArgumentException("2 bis 4 Spieler (Bots mitgezählt)");
        }
        this.playerCount = playerCount;
        this.size = rows.length;
        this.board = new Tile[size][size];
        this.playerAtPosition = new int[size][size];
        this.scores = new int[playerCount];   // startet automatisch mit lauter 0

        for (int y = 0; y < size; y++) {
            if (rows[y].length() != size) {
                throw new IllegalArgumentException("Feld muss quadratisch sein");
            }
            for (int x = 0; x < size; x++) {
                char c = rows[y].charAt(x);
                playerAtPosition[y][x] = -1; // wir starten das positionsarray komplett ohne Spieler
                if (c == '#') {
                    board[y][x] = Tile.OBSTACLE; // wenn in unserem rows[] im String an der position x ein '#' steht -> Obstacle
                } else if (c == 'S') {
                    board[y][x] = Tile.LINE; // wenn in unserem rows[] im String an der position x ein 'S' steht -> LINE
                    head = new Pos(x, y); // im Setup ist diese x,y Position der Startwert, wo die Spieler anfangen werden
                } else {
                    board[y][x] = Tile.EMPTY; // wenn in unserem rows[] im String an der position x etwas anderes steht -> EMPTY
                }
            }
        }
        if (head == null) {
            throw new IllegalArgumentException("Startfeld S fehlt");
        }
        checkStuck(); // falls der Start schon eingesperrt ist
    }


    //gamelogic



    /** Der Spieler der am Zug ist, versucht einen move in Richtung d zu machen */
    public MoveResult move(Direction d){
        if (over) { // kontrollieren ob das Spiel schon vorbei ist
            return MoveResult.ALREADY_OVER;
        }

        Pos target = head.step(d); // das ist die Position wo der Spieler hinwill, als nächstes kontrollieren wir, ob er das darf

        if (!isInside(target)) { 
            return MoveResult.OUTSIDE; // wenn die target-location außerhalb des boards liegt, ist das MoveResult OUTSIDE
        }
        
        if (board[target.y()][target.x()] != Tile.EMPTY) {
            return MoveResult.BLOCKED; // wenn die target-location nicht Tile.Empty (Also OBSTACKLE oder LINE ist), ist das MoveResult BLOCKED
        }

        board[target.y()][target.x()] = Tile.LINE; // unsere "target" Position wird wird zu einer "line" Position (dort ist oder war einmal ein Spieler)
        playerAtPosition[target.y()][target.x()] = current; // der Spieler an der "target" Position wird unser aktueller Spieler
        scores[current] += POINTS_PER_TILE;
        head = target; // das Feld wo wir hinwollen wird zu dem Feld wo wir nächstes mal wegstarten
        lastPlacer = current;
        current = (current + 1) % this.playerCount; // nächster Spieler, nach dem letzten wieder 0

        checkStuck(); // nach dem Zug kontrollieren ob das Spiel vorbei ist
        if (over) {
            return MoveResult.GAME_OVER;
        }
        return MoveResult.OK; // wenn das Spiel nicht vorbei ist, ist unser MoveResult OK
    }

    /** Beendet das Spiel, wenn der Spieler, der am Zug ist nicht mehr ziehen kann */
    private void checkStuck() {
        if (canMove()) {
            return;
        }
        over = true;
        stuckPlayer = current;
        scores[stuckPlayer] -= STUCK_PENALTY;
        if (lastPlacer != -1) {
            scores[lastPlacer] += LAST_MOVE_BONUS;
        }
    }

    /** Prüft, ob neben dem Head noch ein Feld frei ist, also ob es noch einen legalen Zug gibt */
    public boolean canMove() {
        for (Direction d : Direction.values()) {
            if (isFree(head.step(d))) { // wir gehen alle möglichen legalen Richtungen durch, und schauen, ob eine davon Frei ist
                return true;
            }
        }
        return false;
    }

    /** Prüft, ob p im Feld liegt und frei ist. */
    public boolean isFree(Pos p) {
        return isInside(p) && board[p.y()][p.x()] == Tile.EMPTY; // return true, wenn die Position p innerhalb des rasters liegt, und gleichzeitig auch frei ist
    }

    private boolean isInside(Pos p) {
        return p.x() >= 0 && p.y() >= 0 && p.x() < size && p.y() < size; // return true, wenn die Position p innerhalb des Rasters liegt, false, wenn sie außerhalb liegt
    }




    // Getter


    /** Inhalt des Feldes p. */
    public Tile getTile(Pos p) {
        return board[p.y()][p.x()];
    }

    /** Spielernummer, die das Feld p gesetzt hat, sonst -1. */
    public int getPlayerAt(Pos p) {
        return playerAtPosition[p.y()][p.x()];
    }

    public int getCurrentPlayer() {
        return current;
    }

    public int getPlayerCount() {
        return playerCount;
    }

    public Pos getHead() {
        return head;
    }

    public int getSize() {
        return size;
    }

    public boolean isOver() {
        return over;
    }

    /** Spielernummer, die festsaß, sonst -1. */
    public int getStuckPlayer() {
        return stuckPlayer;
    }

    public int getScore(int player) {
        return scores[player];
    }



    // wincheck



    /** Hat der Spieler gewonnen? Wer die meisten Punkte hat, gewinnt. Bei Gleichstand mehrere. */
    public boolean isWinner(int player) {
        if (!over) {
            return false;
        }
        for (int score : scores) {
            if (score > scores[player]) { // geht alle scores von allen Spielern durch und schaut, ob einer davon größer ist -> wenn ja ist unser player nicht der winner
                return false;
            }
        }
        return true;
    }
}
