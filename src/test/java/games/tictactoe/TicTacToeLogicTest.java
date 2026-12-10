package games.tictactoe;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TicTacToeLogicTest {

    private TicTacToeLogic game;

    @BeforeEach
    void setUp() {
        game = new TicTacToeLogic();
    }

    @Test
    void xStartsFirstRound() {
        assertEquals(Mark.X, game.getCurrent());
        assertEquals(1, game.getRound());
    }

    @Test
    void playersAlternate() {
        assertEquals(MoveResult.OK, game.place(0));
        assertEquals(Mark.O, game.getCurrent());
    }

    @Test
    void occupiedFieldIsRejectedAndSamePlayerStays() {
        game.place(4);
        assertEquals(MoveResult.OCCUPIED, game.place(4));
        assertEquals(Mark.O, game.getCurrent());
    }

    @Test
    void invalidIndexIsRejected() {
        assertEquals(MoveResult.INVALID, game.place(9));
        assertEquals(MoveResult.INVALID, game.place(-1));
    }

    @Test
    void detectsDiagonalWin() {
        game.place(0); game.place(1); // X O
        game.place(4); game.place(2); // X O
        assertEquals(MoveResult.GAME_OVER, game.place(8)); // X
        assertEquals(Mark.X, game.getWinner());
        assertArrayEquals(new int[]{0, 4, 8}, game.getWinningLine());
        assertEquals(1, game.getWinsX());
        assertEquals(MoveResult.ALREADY_OVER, game.place(3));
    }

    @Test
    void detectsDraw() {
        // X O X / X O O / O X X
        int[] moves = {0, 1, 2, 4, 3, 5, 7, 6, 8};
        for (int m : moves) {
            game.place(m);
        }
        assertTrue(game.isDraw());
        assertNull(game.getWinner());
        assertEquals(1, game.getDraws());
    }

    @Test
    void starterAlternatesEachRound() {
        game.nextRound();
        assertEquals(Mark.O, game.getCurrent());
        assertEquals(2, game.getRound());
        game.nextRound();
        assertEquals(Mark.X, game.getCurrent());
    }

    @Test
    void scoresStayAfterNextRound() {
        game.place(0); game.place(3);
        game.place(1); game.place(4);
        game.place(2); // X gewinnt
        game.nextRound();
        assertEquals(1, game.getWinsX());
        assertNull(game.getCell(0));
    }
}
