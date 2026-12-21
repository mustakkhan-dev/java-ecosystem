import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class PrimMst {
    record Edge(int to, int weight) {}

    static int primMstWeight(int vertices, List<List<Edge>> adj) {
        boolean[] visited = new boolean[vertices];
        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(Edge::weight));
        pq.offer(new Edge(0, 0));

        int totalWeight = 0;
        while (!pq.isEmpty()) {
            Edge curr = pq.poll();
            if (visited[curr.to()]) continue;
            visited[curr.to()] = true;
            totalWeight += curr.weight();

            for (Edge next : adj.get(curr.to())) {
                if (!visited[next.to()]) pq.offer(next);
            }
        }
        return totalWeight;
    }

    public static void main(String[] args) {
        int n = 4;
        List<List<Edge>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) adj.add(new ArrayList<>());

        int[][] raw = {{0, 1, 10}, {0, 2, 6}, {0, 3, 5}, {1, 3, 15}, {2, 3, 4}};
        for (int[] e : raw) {
            adj.get(e[0]).add(new Edge(e[1], e[2]));
            adj.get(e[1]).add(new Edge(e[0], e[2]));
        }
        System.out.println("Prim MST total weight: " + primMstWeight(n, adj));
    }
}
