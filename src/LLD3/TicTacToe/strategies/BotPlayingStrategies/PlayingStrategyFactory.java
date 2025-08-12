package LLD3.TicTacToe.strategies.BotPlayingStrategies;

import LLD3.TicTacToe.constants.GameLevel;

public class PlayingStrategyFactory {
    public static BotPlayingStrategy getBotPlayingStrategy(GameLevel gameLevel) {
        return switch (gameLevel) {
            case EASY -> new EasyStrategy();
            case MEDIUM -> new MediumStrategy();
            case HARD -> new HardStrategy();
        };
    }
}
