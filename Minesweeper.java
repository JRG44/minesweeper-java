import java.util.*;

public class Minesweeper {

    static Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        int size = 9;
        int numMines = 10;
        int[][] board = new int[size][size];
        boolean[][] explored = new boolean[size][size];

        setMines(board, numMines);
        countAdjacentMine(board);

        boolean gameOver = false;

        while (!gameOver) {
            showBoard(board, explored);
            int[] choice = getUserChoice(explored);
            int row = choice[0], col = choice[1];
            explored[row][col] = true;

            if (board[row][col] == -1) {
                gameOver = true;
                for (int i = 0; i < board.length; i++) {
                    for (int j = 0; j < board[i].length; j++) {
                        if (board[i][j] == -1) {
                            explored[i][j] = true;
                        }
                    }
                }
                showBoard(board, explored);
                System.out.println("YOU LOSE!");
            } else if (board[row][col] == 0) {
                floodFill(board, explored, row, col);
            }

            if (!gameOver && isGameOver(board, explored)) {
                gameOver = true;
                for (int i = 0; i < board.length; i++) {
                    for (int j = 0; j < board[i].length; j++) {
                        if (board[i][j] == -1) {
                            board[i][j] = -2;
                            explored[i][j] = true;
                        }
                    }
                }
                showBoard(board, explored);
                System.out.println("YOU WIN!");
            }
        }
    }


    public static void showBoard(int[][] board, boolean[][] explored) {
        /*Display the board throughout the game using specific characters.*/
        int spacing = 2;  // how many spaces to use for each cell in the board?

        // Print column number
        System.out.println();
        System.out.print(" ".repeat(3));
        for (int i = 0; i < board.length; i++) {
            System.out.printf("%" + spacing + "d", i);
        }

        // Print dashed line to separate header from board
        System.out.println("\n" + "-".repeat(board.length * spacing + 4));

        // Use a nested loop to show contents of board
        for (int i = 0; i < board.length; i++) {
            // Print row number
            System.out.printf("%d |", i);

            // Print contents of row
            for (int j = 0; j < board[i].length; j++) {
                if (explored[i][j]) {
                    if (board[i][j] == 0) {
                        System.out.printf("%" + spacing + "c", ' ');
                    }
                    else if (board[i][j] == -1) {
                        System.out.printf("%" + spacing + "c", 'x');
                    }
                    else if (board[i][j] == -2) {
                        System.out.printf("%" + spacing + "c", '*');
                    }
                    else {
                        System.out.printf("%" + spacing + "d", board[i][j]);
                    }
                }
                else {
                    System.out.printf("%" + spacing + "c", '.');
                }
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void floodFill(int[][] board, boolean[][] explored, int row, int col) {
        /*Recursively explore the board from a starting cell that is not adjacent to any 
        mines to find the boundary of connected cells that are adjacent to mines. This 
        method should be called when the player selects a cell that is not adjacent to 
        any mines. For any given cell at a specific row and column, there are eight 
        adjacent cells to search. Each adjacent cell will either have a value of 0, which 
        means we should recursively search from that cell, or a value of 1-8, which means
        we have found part of the boundary.
        */

        // Check upper-left cell
        if (row > 0 && col > 0 && !explored[row-1][col-1]) {
            explored[row-1][col-1] = true;
            if (board[row-1][col-1] == 0) {
                floodFill(board, explored, row-1, col-1);
            }
        }

        // Check upper cell
        if (row > 0 && !explored[row-1][col]) {
            explored[row-1][col] = true;
            if (board[row-1][col] == 0) {
                floodFill(board, explored, row-1, col);
            }
        }
        
        // Check upper-right cell
        if (row > 0 && col < board[row].length - 1 && !explored[row-1][col+1]) {
            explored[row-1][col+1] = true;
            if (board[row-1][col+1] == 0) {
                floodFill(board, explored, row-1, col+1);
            }
        }

        // Check left cell
        if (col > 0 && !explored[row][col-1]) {
            explored[row][col-1] = true;
            if (board[row][col-1] == 0) {
                floodFill(board, explored, row, col-1);
            }
        }

        // Check right cell
        if (col < board[row].length - 1 && !explored[row][col+1]) {
            explored[row][col+1] = true;
            if (board[row][col+1] == 0) {
                floodFill(board, explored, row, col+1);
            }
        }

        // Check bottom-left cell
        if (row < board.length - 1 && col > 0 && !explored[row+1][col-1]) {
            explored[row+1][col-1] = true;
            if (board[row+1][col-1] == 0) {
                floodFill(board, explored, row+1, col-1);
            }
        }

        // Check bottom cell
        if (row < board.length - 1 && !explored[row+1][col]) {
            explored[row+1][col] = true;
            if (board[row+1][col] == 0) {
                floodFill(board, explored, row+1, col);
            }
        }

        // Check bottom-right cell
        if (row < board.length - 1 && col < board[row].length - 1 && !explored[row+1][col+1]) {
            explored[row+1][col+1] = true;
            if (board[row+1][col+1] == 0) {
                floodFill(board, explored, row+1, col+1);
            }
        }
    }

    public static int[][] setMines(int[][] board, int numMines){
        int[][] mines = new int[numMines][2];
        Random rand = new Random();
        int count = 0;

        while (count < numMines) {
            int row = rand.nextInt(board.length);
            int col = rand.nextInt(board[0].length);
            if (board[row][col] != -1) {
                board[row][col] = -1;
                mines[count][0] = row;
                mines[count][1] = col;
                count++;
            }
        }
        return mines;
    }

    public static void countAdjacentMine(int[][] board){
        int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == -1) continue;
                int count = 0;
                for (int k = 0; k < 8; k++) {
                    int ni = i + dr[k];
                    int nj = j + dc[k];
                    if (ni >= 0 && ni < board.length && nj >= 0 && nj < board[0].length && board[ni][nj] == -1) {
                        count++;
                    }
                }
                board[i][j] = count;
            }
        }
    }

    public static int[] getUserChoice(boolean[][] explored) {
        int row = -1, col = -1;
        while (true) {
            System.out.print("Enter row and column (0-8) separated by space: ");
            row = in.nextInt();
            col = in.nextInt();
            if (row < 0 || row >= explored.length || col < 0 || col >= explored[0].length) {
                System.out.println("Invalid coordinates. Try again.");
            } else if (explored[row][col]) {
                System.out.println("Cell already explored. Try again.");
            } else {
                break;
            }
        }
        return new int[]{row, col};
    }

    public static boolean isGameOver(int[][] board, boolean[][] explored){
        boolean allSafeExplored = true;
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == -1 && explored[i][j]) {
                    return true;
                }
                if (board[i][j] != -1 && !explored[i][j]) {
                    allSafeExplored = false;
                }
            }
        }
        return allSafeExplored;
    }
}