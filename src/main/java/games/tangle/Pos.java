package games.tangle;

/** Feld im Raster (x = Spalte, y = Zeile). */
public record Pos(int x, int y) {

    /** Gibt das Nachbarfeld in Richtung d zurück. */
    public Pos step(Direction d) {
        return new Pos(x + d.dx, y + d.dy);
    }
}
