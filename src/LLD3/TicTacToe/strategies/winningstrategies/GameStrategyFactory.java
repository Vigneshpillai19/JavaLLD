package LLD3.TicTacToe.strategies.winningstrategies;

import LLD3.TicTacToe.constants.WinningStrategy;

public class GameStrategyFactory {
    public static GameStrategy getGameStrategy(WinningStrategy strategy) {
        return switch (strategy) {
            case ROW -> new RowStrategy();
            case COLUMN -> new ColumnStrategy();
            default -> null;
        };
    }
}
