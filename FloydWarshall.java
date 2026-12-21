import java.util.Arrays;

public class FloydWarshall {
    static final int INF = 1_000_000;

    static int[][] allPairsShortestPaths(int[][] graph) {
        int n = graph.length;
        int[][] dist = new int[n][n];
        for (int i = 0; i < n; i++) dist[i] = Arrays.copyOf(graph[i], n);

        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][k] + dist[k][j] < dist[i][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        int[][] graph = {
                {0, 5, INF, 10},
                {INF, 0, 3, INF},
                {INF, INF, 0, 1},
                {INF, INF, INF, 0}
        };
        int[][] dist = allPairsShortestPaths(graph);
        System.out.println("All-Pairs Shortest Paths:");
        for (int[] row : dist) {
            System.out.println("  " + Arrays.toString(row));
        }
    }
}
