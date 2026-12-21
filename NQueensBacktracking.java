import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NQueensBacktracking {
    static List<List<String>> solveNQueens(int n) {
        List<List<String>> solutions = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) Arrays.fill(row, '.');
        backtrack(0, n, board, new boolean[n], new boolean[2 * n], new boolean[2 * n], solutions);
        return solutions;
    }

    private static void backtrack(int row, int n, char[][] board, boolean[] cols,
                                  boolean[] diag1, boolean[] diag2, List<List<String>> solutions) {
        if (row == n) {
            List<String> copy = new ArrayList<>();
            for (char[] r : board) copy.add(new String(r));
            solutions.add(copy);
            return;
        }
        for (int col = 0; col < n; col++) {
            int d1 = row - col + n;
            int d2 = row + col;
            if (cols[col] || diag1[d1] || diag2[d2]) continue;

            board[row][col] = 'Q';
            cols[col] = diag1[d1] = diag2[d2] = true;
            backtrack(row + 1, n, board, cols, diag1, diag2, solutions);
            board[row][col] = '.';
            cols[col] = diag1[d1] = diag2[d2] = false;
        }
    }

    public static void main(String[] args) {
        int n = 4;
        List<List<String>> sols = solveNQueens(n);
        System.out.println("Total solutions for " + n + "-Queens: " + sols.size());
        for (int i = 0; i < sols.size(); i++) {
            System.out.println("Solution " + (i + 1) + ":");
            for (String row : sols.get(i)) System.out.println("  " + row);
        }
    }
}
