import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class DijkstraShortestPath {
    record Edge(int to, int weight) {}
    record NodeDist(int node, int dist) {}

    static int[] shortestPaths(int vertices, List<List<Edge>> graph, int source) {
        int[] dist = new int[vertices];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        PriorityQueue<NodeDist> pq = new PriorityQueue<>(Comparator.comparingInt(NodeDist::dist));
        pq.offer(new NodeDist(source, 0));

        while (!pq.isEmpty()) {
            NodeDist curr = pq.poll();
            if (curr.dist() > dist[curr.node()]) continue;

            for (Edge edge : graph.get(curr.node())) {
                int newDist = curr.dist() + edge.weight();
                if (newDist < dist[edge.to()]) {
                    dist[edge.to()] = newDist;
                    pq.offer(new NodeDist(edge.to(), newDist));
                }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        int vertices = 5;
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < vertices; i++) graph.add(new ArrayList<>());

        graph.get(0).add(new Edge(1, 4));
        graph.get(0).add(new Edge(2, 1));
        graph.get(2).add(new Edge(1, 2));
        graph.get(1).add(new Edge(3, 1));
        graph.get(2).add(new Edge(3, 5));
        graph.get(3).add(new Edge(4, 3));

        int[] dist = shortestPaths(vertices, graph, 0);
        System.out.println("Shortest distances from node 0: " + Arrays.toString(dist));
    }
}
