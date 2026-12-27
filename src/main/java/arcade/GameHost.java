package arcade;

public interface GameHost {

    void showTurn(Player player);

    void showInfo(String text);

    void finish(GameResult result);
}
