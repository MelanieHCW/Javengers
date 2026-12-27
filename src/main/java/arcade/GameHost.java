package arcade;

public interface GameHost {

    void showTurn(Player player);

    void ShowInfo(String text);

    void finish(GameResult result);
}
