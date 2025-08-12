package LLD3.TicTacToe.models;

import LLD3.TicTacToe.constants.CellState;

public class Cell {
    int row;
    int col;
    private CellState cellState;
    private Player player;

    public Cell(int row, int col) {
        this.cellState = CellState.FREE;
        this.row = row;
        this.col = col;
    }

    public CellState getCellState() {
        return cellState;
    }

    public void setCellState(CellState cellState) {
        this.cellState = cellState;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getCol() {
        return col;
    }

    public void setCol(int col) {
        this.col = col;
    }
}
