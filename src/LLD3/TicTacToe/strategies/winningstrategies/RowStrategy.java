package LLD3.TicTacToe.strategies.winningstrategies;

import LLD3.TicTacToe.models.Board;
import LLD3.TicTacToe.models.Move;
import LLD3.TicTacToe.models.Player;

import java.util.HashMap;
import java.util.Map;

public class RowStrategy implements GameStrategy {
    private final Map<Integer, Map<Character, Integer>> rowCount;

    public RowStrategy() {
        rowCount = new HashMap<>();
    }

    @Override
    public Boolean checkWinner(Board board, Move move) {
        int row = move.getCell().getRow();

        // Updating the row and column count
        rowCount.putIfAbsent(row, new HashMap<>());

        Player player = move.getPlayer();
        char symbol = player.getSymbol().getSymbol();;

        Map<Character, Integer> rowValues = rowCount.get(row);
        rowValues.putIfAbsent(symbol, 0);

        rowValues.put(symbol, rowValues.get(symbol) + 1);

        return rowValues.get(symbol) == board.getSize();

    }
}
