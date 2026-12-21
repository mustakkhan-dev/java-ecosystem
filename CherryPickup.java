import java.util.Arrays;

/**
 * Cherry Pickup (Classic 3D DP Problem):
 * Start at (0,0), reach (n-1,n-1) moving right/down, then return to (0,0) moving left/up.
 * Modeled as two people starting simultaneously at (0,0) and moving right/down to (n-1,n-1).
 * Value -1 represents a thorn (impassable cell).
 */
public class CherryPickup {
    public static int maxCherries(int[][] grid) {
        int n = grid.length;
        Integer[][][] memo = new Integer[n][n][n];
        int result = dfs(grid, 0, 0, 0, n, memo);
        return Math.max(0, result);
    }

    private static int dfs(int[][] grid, int r1, int c1, int r2, int n, Integer[][][] memo) {
        int c2 = r1 + c1 - r2;
        if (r1 >= n || c1 >= n || r2 >= n || c2 >= n
                || grid[r1][c1] == -1 || grid[r2][c2] == -1) {
            return Integer.MIN_VALUE / 4;
        }
        if (r1 == n - 1 && c1 == n - 1) {
            return grid[r1][c1];
        }
        if (memo[r1][c1][r2] != null) {
            return memo[r1][c1][r2];
        }

        int cherries = grid[r1][c1];
        if (r1 != r2 || c1 != c2) {
            cherries += grid[r2][c2];
        }

        int bestNext = Math.max(
                Math.max(dfs(grid, r1 + 1, c1, r2 + 1, n, memo), dfs(grid, r1 + 1, c1, r2, n, memo)),
                Math.max(dfs(grid, r1, c1 + 1, r2 + 1, n, memo), dfs(grid, r1, c1 + 1, r2, n, memo))
        );

        memo[r1][c1][r2] = cherries + bestNext;
        return memo[r1][c1][r2];
    }

    public static void main(String[] args) {
        int[][] grid = {
                {0, 1, -1},
                {1, 0, -1},
                {1, 1,  1}
        };
        System.out.println("Grid:");
        for (int[] row : grid) {
            System.out.println("  " + Arrays.toString(row));
        }
        System.out.println("Maximum cherries collected: " + maxCherries(grid));
    }
}
