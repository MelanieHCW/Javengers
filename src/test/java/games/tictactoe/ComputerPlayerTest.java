package games.tictactoe;

import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class ComputerPlayerTest {

    private final ComputerPlayer cpu = new ComputerPlayer(Mark.O, new Random(42));

    private static Mark[] board(String s) {
        // "XO.X....." -> X, O, leer, ...
        Mark[] b = new Mark[9];
        for (int i = 0; i < 9; i++) {
            char c = s.charAt(i);
            b[i] = c == 'X' ? Mark.X : c == 'O' ? Mark.O : null;
        }
        return b;
    }

    @Test
    void winsWhenPossible() {
        assertEquals(2, cpu.chooseMove(board("OO.XX....")));
    }

    @Test
    void blocksOpponent() {
        assertEquals(2, cpu.chooseMove(board("XX..O....")));
    }

    @Test
    void takesCenterIfFree() {
        assertEquals(4, cpu.chooseMove(board("X........")));
    }

    @Test
    void takesCornerWhenCenterTaken() {
        int move = cpu.chooseMove(board("....X...."));
        assertTrue(move == 0 || move == 2 || move == 6 || move == 8);
    }

    @Test
    void returnsMinusOneWhenBoardFull() {
        assertEquals(-1, cpu.chooseMove(board("XOXXOOOXX")));
    }
}
