package com.minesweeper.model;

public class Cell {
    private final int row;
    private final int col;
    private boolean mine;
    private boolean revealed;
    private boolean flagged;
    private boolean detonated;
    private int adjacentMines;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public boolean isMine() { return mine; }
    public boolean isRevealed() { return revealed; }
    public boolean isFlagged() { return flagged; }
    public boolean isDetonated() { return detonated; }
    public int getAdjacentMines() { return adjacentMines; }

    public void setMine(boolean mine) { this.mine = mine; }
    public void setRevealed(boolean revealed) { this.revealed = revealed; }
    public void setFlagged(boolean flagged) { this.flagged = flagged; }
    public void setDetonated(boolean detonated) { this.detonated = detonated; }
    public void setAdjacentMines(int adjacentMines) { this.adjacentMines = adjacentMines; }
}
