/* 5.  Design n-Queens matrix having first Queen placed. Use backtracking to place remaining 
Queens to generate the final n-queen‘s matrix. */

import java.util.Scanner;
import java.util.Arrays;

public class NQueensSolver2 {

    public static void printBoard(int[][] board, int N) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean isSafe(int[][] board, int row, int col, int N) {
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 1) {
                return false;
            }
        }

        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }

        for (int i = row - 1, j = col + 1; i >= 0 && j < N; i--, j++) {
            if (board[i][j] == 1) {
                return false;
            }
        }

        return true;
    }

    public static boolean solveNQueens(int[][] board, int row, int N) {
        if (row >= N) {
            return true;
        }

        boolean queenInRow = false;
        for (int c = 0; c < N; c++) {
            if (board[row][c] == 1) {
                queenInRow = true;
                break;
            }
        }
        if (queenInRow) {
            return solveNQueens(board, row + 1, N);
        }


        for (int col = 0; col < N; col++) {
            if (isSafe(board, row, col, N)) {
                board[row][col] = 1;

                if (solveNQueens(board, row + 1, N)) {
                    return true;
                }

                board[row][col] = 0;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter size of board (N): ");
        int N = scanner.nextInt();

        int[][] board = new int[N][N];

        System.out.print("Enter position of first queen (row and column, 0-based index): ");
        int firstRow = scanner.nextInt();
        int firstCol = scanner.nextInt();

        if (firstRow >= N || firstCol >= N || firstRow < 0 || firstCol < 0) {
            System.out.println("Invalid position!");
            scanner.close();
            return;
        }

        board[firstRow][firstCol] = 1;

        if (solveNQueens(board, 0, N)) {
            System.out.println("\nN-Queens solution:");
            printBoard(board, N);
        } else {
            System.out.println("No solution exists with the first queen at the given position.");
        }

        scanner.close();
    }
}