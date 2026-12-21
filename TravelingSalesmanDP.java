import java.util.Arrays;

public class TravelingSalesmanDP {
    // Held-Karp Bitmask DP: O(n^2 * 2^n) time
    static int tspMinCost(int[][] dist) {
        int n = dist.length;
        int fullMask = (1 << n) - 1;
        int INF = Integer.MAX_VALUE / 4;
        int[][] dp = new int[1 << n][n];
        for (int[] row : dp) Arrays.fill(row, INF);
        dp[1][0] = 0; // start at city 0

        for (int mask = 1; mask <= fullMask; mask++) {
            for (int u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0 || dp[mask][u] >= INF) continue;
                for (int v = 0; v < n; v++) {
                    if ((mask & (1 << v)) != 0) continue;
                    int nextMask = mask | (1 << v);
                    dp[nextMask][v] = Math.min(dp[nextMask][v], dp[mask][u] + dist[u][v]);
                }
            }
        }

        int best = INF;
        for (int u = 1; u < n; u++) {
            best = Math.min(best, dp[fullMask][u] + dist[u][0]);
        }
        return best;
    }

    public static void main(String[] args) {
        int[][] dist = {
                {0, 10, 15, 20},
                {10, 0, 35, 25},
                {15, 35, 0, 30},
                {20, 25, 30, 0}
        };
        System.out.println("Minimum TSP tour cost: " + tspMinCost(dist));
    }
}
