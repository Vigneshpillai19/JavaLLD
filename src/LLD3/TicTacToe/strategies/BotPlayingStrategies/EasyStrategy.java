package LLD3.TicTacToe.strategies.BotPlayingStrategies;

import LLD3.TicTacToe.constants.CellState;
import LLD3.TicTacToe.models.Board;
import LLD3.TicTacToe.models.Cell;
import LLD3.TicTacToe.models.Move;
import LLD3.TicTacToe.models.Player;

public class EasyStrategy implements BotPlayingStrategy{
    @Override
    public Move makeMove(Board board, Player player) {
        System.out.println(String.format("Player %s making a move...", player.getName()));

        for (int i=0; i<board.getSize(); i++) {
            for (int j=0; j<board.getSize(); j++) {
                Cell cell = board.getGrid().get(i).get(j);
                if (cell.getCellState().equals(CellState.FREE)) {
                    cell.setPlayer(player);
                    return new Move(cell, player);
                }
            }
        }

        return null;
    }
}
