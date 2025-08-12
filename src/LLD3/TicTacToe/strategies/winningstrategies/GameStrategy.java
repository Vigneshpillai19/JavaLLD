package LLD3.TicTacToe.strategies.winningstrategies;

import LLD3.TicTacToe.models.Board;
import LLD3.TicTacToe.models.Move;

public interface GameStrategy {
    public Boolean checkWinner(Board board, Move move);
}
