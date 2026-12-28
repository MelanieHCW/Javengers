package arcade;

import java.util.List;

public record GameResult(

        List<Player> winners, // Gewinner, bei Gleichstand mehrere
        List<Integer> scores, // Punkte, gleiche Reihenfolge wie die Spieler
        String headline) {

}
