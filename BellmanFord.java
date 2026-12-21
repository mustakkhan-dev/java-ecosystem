import java.util.Arrays;
import java.util.List;

public class BellmanFord {
    record Edge(int u, int v, int weight) {}

    static int[] shortestPaths(int vertices, List<Edge> edges, int source) {
        int INF = Integer.MAX_VALUE / 4;
        int[] dist = new int[vertices];
        Arrays.fill(dist, INF);
        dist[source] = 0;

        for (int i = 0; i < vertices - 1; i++) {
            boolean updated = false;
            for (Edge e : edges) {
                if (dist[e.u()] < INF && dist[e.u()] + e.weight() < dist[e.v()]) {
                    dist[e.v()] = dist[e.u()] + e.weight();
                    updated = true;
                }
            }
            if (!updated) break;
        }

        for (Edge e : edges) {
            if (dist[e.u()] < INF && dist[e.u()] + e.weight() < dist[e.v()]) {
                throw new IllegalStateException("Graph contains a negative-weight cycle!");
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        List<Edge> edges = List.of(
                new Edge(0, 1, -1),
                new Edge(0, 2, 4),
                new Edge(1, 2, 3),
                new Edge(1, 3, 2),
                new Edge(1, 4, 2),
                new Edge(3, 2, 5),
                new Edge(3, 1, 1),
                new Edge(4, 3, -3)
        );
        System.out.println("Bellman-Ford distances from 0: " + Arrays.toString(shortestPaths(5, edges, 0)));
    }
}
