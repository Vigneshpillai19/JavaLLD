package LLD3.TicTacToe.models;

import LLD3.TicTacToe.constants.GameLevel;
import LLD3.TicTacToe.constants.GameState;
import LLD3.TicTacToe.constants.WinningStrategy;
import LLD3.TicTacToe.strategies.winningstrategies.GameStrategy;
import LLD3.TicTacToe.strategies.winningstrategies.GameStrategyFactory;

import java.util.*;

public class Game {
    private int boardSize;
    private Board board;
    private int numberOfPlayers;
    private List<Player> players;
    private Player winner;
    private GameLevel gameLevel;
    private GameState gameState;
    private List<Move> moves;
    private int currentPlayerIndex;
    private List<WinningStrategy> strategies;
    private Map<Integer, Map<Character, Integer>> colCount;

    private Game() {}

    private Game(Builder obj) {
        // assign values
        boardSize = obj.boardSize;
        numberOfPlayers = obj.numberOfPlayers;
        players = new ArrayList<>();
        moves = new ArrayList<>();
        gameState = GameState.YET_TO_START;
        gameLevel = GameLevel.EASY;
        currentPlayerIndex = 0;
        strategies = new ArrayList<>();
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public static class Builder {
        int numberOfPlayers;
        int boardSize;

        public Builder numberOfPlayers(int numberOfPlayers) {
            this.numberOfPlayers = numberOfPlayers;
            return this;
        }

        public Builder boardSize(int boardSize) {
            this.boardSize = boardSize;
            return this;
        }
        public Game build() {
            return new Game(this);
        }
    }

    public static Builder builder() {return new Builder();}

    public void initGame() {
        Scanner sc = new Scanner(System.in);
        // Enter Board Size
        System.out.print("Enter Board Size: ");
        this.boardSize = sc.nextInt();

        // Enter Number of Players
        this.numberOfPlayers = 2;

        // Create Board of entered size
        this.board = new Board(this.boardSize);

        // Create Players
        Player humanPlayer = new HumanPlayer("Vicky", new Symbol('X'));
        Player botPlayer = new BotPlayer("Chitti", new Symbol('0'), GameLevel.EASY);

        this.players.add(humanPlayer);
        this.players.add(botPlayer);

        // Enter Winning Strategy
        this.strategies.add(WinningStrategy.ROW);
    }

    public void startGame() {
        Scanner sc = new Scanner(System.in);
        this.gameState = GameState.IN_PROGRESS;
        GameStrategy gameStrategy = GameStrategyFactory.getGameStrategy(this.strategies.get(0));

        do {
            board.display();
            Player currPlayer = this.players.get(currentPlayerIndex);

            Move move = currPlayer.makeMove(board);
            this.board.updateCell(move, currPlayer);
            this.moves.add(move);
            boolean isWinner = gameStrategy.checkWinner(board, move);

            if (isWinner) {
                System.out.println(String.format("%s Player Won...", currPlayer.getName()));
                board.display();
                this.gameState = GameState.WIN;
            }

            currentPlayerIndex = (currentPlayerIndex + 1 + this.players.size()) % this.players.size();
//            System.out.println("Current Player Index: " + currentPlayerIndex);
        } while(this.gameState.equals(GameState.IN_PROGRESS));
    }
}
