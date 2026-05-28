package com.minesweeper.model;

import java.util.*;

public class Game {

    private static final int[] DR = {-1, -1, -1, 0, 0, 1, 1, 1};
    private static final int[] DC = {-1, 0, 1, -1, 1, -1, 0, 1};

    private final String id;
    private final int rows;
    private final int cols;
    private final int totalMines;
    private final Cell[][] cells;
    private GameStatus status;
    private boolean firstClick;
    private int revealedCount;
    private int flagCount;
    private long startTime;
    private long endTime;

    public Game(String id, int rows, int cols, int totalMines) {
        this.id = id;
        this.rows = rows;
        this.cols = cols;
        this.totalMines = totalMines;
        this.cells = new Cell[rows][cols];
        this.status = GameStatus.WAITING;
        this.firstClick = true;
        this.revealedCount = 0;
        this.flagCount = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cells[r][c] = new Cell(r, c);
            }
        }
    }

    public void reveal(int row, int col) {
        if (status == GameStatus.WON || status == GameStatus.LOST) return;

        Cell cell = cells[row][col];
        if (cell.isRevealed() || cell.isFlagged()) return;

        if (firstClick) {
            initializeMines(row, col);
            status = GameStatus.PLAYING;
            startTime = System.currentTimeMillis();
            firstClick = false;
        }

        if (cell.isMine()) {
            cell.setRevealed(true);
            cell.setDetonated(true);
            status = GameStatus.LOST;
            endTime = System.currentTimeMillis();
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (cells[r][c].isMine()) cells[r][c].setRevealed(true);
                }
            }
            return;
        }

        revealSafe(row, col);
        if (cell.getAdjacentMines() == 0) floodFill(row, col);
        checkWin();
    }

    public void toggleFlag(int row, int col) {
        if (status == GameStatus.WON || status == GameStatus.LOST) return;
        Cell cell = cells[row][col];
        if (cell.isRevealed()) return;

        if (cell.isFlagged()) {
            cell.setFlagged(false);
            flagCount--;
        } else {
            cell.setFlagged(true);
            flagCount++;
        }
    }

    public void chord(int row, int col) {
        if (status == GameStatus.WON || status == GameStatus.LOST) return;
        Cell cell = cells[row][col];
        if (!cell.isRevealed() || cell.getAdjacentMines() == 0) return;

        int flagsAround = 0;
        for (int d = 0; d < 8; d++) {
            int nr = row + DR[d], nc = col + DC[d];
            if (inBounds(nr, nc) && cells[nr][nc].isFlagged()) flagsAround++;
        }

        if (flagsAround == cell.getAdjacentMines()) {
            for (int d = 0; d < 8; d++) {
                int nr = row + DR[d], nc = col + DC[d];
                if (inBounds(nr, nc)) {
                    Cell neighbor = cells[nr][nc];
                    if (!neighbor.isRevealed() && !neighbor.isFlagged()) {
                        reveal(nr, nc);
                        if (status == GameStatus.LOST) return;
                    }
                }
            }
        }
    }

    private void revealSafe(int row, int col) {
        Cell cell = cells[row][col];
        if (cell.isRevealed() || cell.isFlagged() || cell.isMine()) return;
        cell.setRevealed(true);
        revealedCount++;
    }

    private void floodFill(int row, int col) {
        for (int d = 0; d < 8; d++) {
            int nr = row + DR[d], nc = col + DC[d];
            if (!inBounds(nr, nc)) continue;
            Cell neighbor = cells[nr][nc];
            if (!neighbor.isRevealed() && !neighbor.isFlagged() && !neighbor.isMine()) {
                neighbor.setRevealed(true);
                revealedCount++;
                if (neighbor.getAdjacentMines() == 0) floodFill(nr, nc);
            }
        }
    }

    private void initializeMines(int safeRow, int safeCol) {
        Set<Integer> safeZone = new HashSet<>();
        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                int nr = safeRow + dr, nc = safeCol + dc;
                if (inBounds(nr, nc)) safeZone.add(nr * cols + nc);
            }
        }

        Random rand = new Random();
        int placed = 0;
        while (placed < totalMines) {
            int r = rand.nextInt(rows), c = rand.nextInt(cols);
            if (!cells[r][c].isMine() && !safeZone.contains(r * cols + c)) {
                cells[r][c].setMine(true);
                placed++;
            }
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (cells[r][c].isMine()) continue;
                int count = 0;
                for (int d = 0; d < 8; d++) {
                    int nr = r + DR[d], nc = c + DC[d];
                    if (inBounds(nr, nc) && cells[nr][nc].isMine()) count++;
                }
                cells[r][c].setAdjacentMines(count);
            }
        }
    }

    private void checkWin() {
        if (revealedCount == rows * cols - totalMines) {
            status = GameStatus.WON;
            endTime = System.currentTimeMillis();
            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (cells[r][c].isMine()) {
                        cells[r][c].setFlagged(true);
                        cells[r][c].setRevealed(true);
                    }
                }
            }
        }
    }

    private boolean inBounds(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    public String getId() { return id; }
    public int getRows() { return rows; }
    public int getCols() { return cols; }
    public int getTotalMines() { return totalMines; }
    public Cell[][] getCells() { return cells; }
    public GameStatus getStatus() { return status; }
    public boolean isFirstClick() { return firstClick; }
    public int getFlagCount() { return flagCount; }

    public long getElapsedTime() {
        if (status == GameStatus.WAITING || firstClick) return 0;
        long end = (status == GameStatus.PLAYING) ? System.currentTimeMillis() : endTime;
        return (end - startTime) / 1000;
    }
}
