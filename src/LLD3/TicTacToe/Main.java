package LLD3.TicTacToe;

import LLD3.TicTacToe.models.Game;

public class Main {
    public static void main(String[] args) {
        System.out.println("Tic Tac Toe Main Method....");
        Game gameObject = Game.builder().build();

        gameObject.initGame();
        gameObject.startGame();

        System.out.println("Game Finished...");
    }
}
