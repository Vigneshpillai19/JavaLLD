package LLD3.TicTacToe.models;

import LLD3.TicTacToe.constants.CellState;
import LLD3.TicTacToe.constants.PlayerType;

import java.util.Scanner;

public class HumanPlayer extends Player{
    public HumanPlayer(String name, Symbol symbol) {
        super(name, PlayerType.HUMAN, symbol);
    }

    public Move makeMove(Board board) {
        Scanner sc = new Scanner(System.in);

        do {
            int row, col;
            System.out.println(String.format("Player %s, Enter Coordinates to make a Move...", this.getName()));
            System.out.print("Enter Row Number: ");
            row = sc.nextInt();
            System.out.print("Enter Col Number: ");
            col = sc.nextInt();

            Cell cell = board.getGrid().get(row).get(col);

            if (cell.getCellState().equals(CellState.FREE)) {
                return  new Move(cell, this);
            }
            System.out.println("Invalid Move\nPlease Try again");
        } while(true);

    }
}
