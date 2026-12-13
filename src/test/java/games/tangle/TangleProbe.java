package games.tangle;

import java.util.Scanner;

/** Tangle in der Konsole ausprobieren */
public class TangleProbe {

    private static final String SYMBOLS = "RBYG";   // Spieler 0 bis 3: Rot, Blau, Gelb, Grün

    public static void main(String[] args) {
        TangleLogic logic = new TangleLogic(2,
                "........",
                "..#.....",
                "..#..##.",
                "....S...",
                ".##.....",
                "......#.",
                ".#......",
                "........");
        Scanner in = new Scanner(System.in);

        while (!logic.isOver()) {
            print(logic);
            System.out.print("Spieler " + logic.getCurrentPlayer() + " (w a s d): ");
            String line = in.nextLine().trim();
            Direction d = null;
            if (line.equals("w")) {
                d = Direction.UP;
            } else if (line.equals("a")) {
                d = Direction.LEFT;
            } else if (line.equals("s")) {
                d = Direction.DOWN;
            } else if (line.equals("d")) {
                d = Direction.RIGHT;
            }
            if (d == null) {
                System.out.println("Nur w, a, s oder d.");
                continue;
            }
            System.out.println("-> " + logic.move(d));
        }

        print(logic);
        System.out.println("Vorbei. Fest saß Spieler " + logic.getStuckPlayer());
        for (int p = 0; p < logic.getPlayerCount(); p++) {
            String win = logic.isWinner(p) ? "  GEWINNT" : "";
            System.out.println("Spieler " + p + ": " + logic.getScore(p) + " Punkte" + win);
        }
    }

    /** Zeichnet das Feld: . frei, # Hindernis, S Start, @ Spitze, R B Y B Linie. */
    private static void print(TangleLogic logic) {
        System.out.println();
        for (int y = 0; y < logic.getSize(); y++) {
            String row = "";
            for (int x = 0; x < logic.getSize(); x++) {
                Pos p = new Pos(x, y);
                char c;
                if (p.equals(logic.getHead())) {
                    c = '@';
                } else if (logic.getTile(p) == Tile.OBSTACLE) {
                    c = '#';
                } else if (logic.getTile(p) == Tile.EMPTY) {
                    c = '.';
                } else if (logic.getPlayerAt(p) == -1) {
                    c = 'S';
                } else {
                    c = SYMBOLS.charAt(logic.getPlayerAt(p));
                }
                row = row + c + " ";
            }
            System.out.println(row);
        }
    }
}