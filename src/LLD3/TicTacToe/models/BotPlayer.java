package LLD3.TicTacToe.models;

import LLD3.TicTacToe.constants.GameLevel;
import LLD3.TicTacToe.constants.PlayerType;
import LLD3.TicTacToe.strategies.BotPlayingStrategies.BotPlayingStrategy;
import LLD3.TicTacToe.strategies.BotPlayingStrategies.PlayingStrategyFactory;

public class BotPlayer extends Player{
    private GameLevel gameLevel;
    private BotPlayingStrategy playingStrategy;
    public BotPlayer(String name, Symbol symbol, GameLevel gameLevel) {
        super(name, PlayerType.BOT, symbol);
        this.gameLevel = gameLevel;
        this.playingStrategy = PlayingStrategyFactory.getBotPlayingStrategy(gameLevel);
    }

    @Override
    public Move makeMove(Board board) {
        return this.playingStrategy.makeMove(board, this);
    }
}
