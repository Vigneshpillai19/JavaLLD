package LLD3.TicTacToe.models;

import LLD3.TicTacToe.constants.CellState;

import java.util.ArrayList;
import java.util.List;

public class Board {
    private int size;
    private List<List<Cell>> grid;

    public Board(int size) {
        this.size = size;
        this.grid = this.createGrid(size);
    }


    private List<List<Cell>> createGrid(int size) {
        List<List<Cell>> grid = new ArrayList<>(size);

        // Initializing Rows
        for (int i=0; i<size; i++) {
            grid.add(new ArrayList<>());
        }

        // Initializing Columns
        for (int i=0; i<size; i++) {
            List<Cell> row = grid.get(i);
            for (int j=0; j<size; j++) {
                row.add(new Cell(i, j));
            }
        }

        return grid;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public List<List<Cell>> getGrid() {
        return grid;
    }

    public void setGrid(List<List<Cell>> grid) {
        this.grid = grid;
    }

    public void updateCell(Move move, Player player) {
        int row = move.getCell().getRow();
        int col = move.getCell().getCol();

        Cell cell = this.grid.get(row).get(col);
        cell.setCellState(CellState.OCCUPIED);
        cell.setPlayer(player);
    }

    public void display() {
        System.out.println("Displaying Grid....");
        for (List<Cell> row: grid) {
            for (Cell cell : row) {
                Player pl = cell.getPlayer();
                System.out.print("| " + (pl != null ? pl.getSymbol().getSymbol() : " ") + " ");
            }
            System.out.println("|");
        }
    }
}
