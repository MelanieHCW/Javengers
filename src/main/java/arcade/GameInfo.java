package arcade;

// Karte des Spiels für die Jeton-Wahl
public record GameInfo(String title, String image,
        int minPlayers, int maxPlayers,
        boolean computer, ScoreRule scoreRule) {
}