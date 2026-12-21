import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class KruskalMst {
    record Edge(int u, int v, int weight) {}

    static int find(int[] parent, int x) {
        if (parent[x] != x) parent[x] = find(parent, parent[x]);
        return parent[x];
    }

    static List<Edge> mst(int vertices, List<Edge> edges) {
        edges.sort(Comparator.comparingInt(Edge::weight));
        int[] parent = new int[vertices];
        for (int i = 0; i < vertices; i++) parent[i] = i;

        List<Edge> result = new ArrayList<>();
        for (Edge e : edges) {
            int ru = find(parent, e.u());
            int rv = find(parent, e.v());
            if (ru != rv) {
                parent[ru] = rv;
                result.add(e);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        List<Edge> edges = new ArrayList<>(List.of(
                new Edge(0, 1, 10),
                new Edge(0, 2, 6),
                new Edge(0, 3, 5),
                new Edge(1, 3, 15),
                new Edge(2, 3, 4)
        ));
        List<Edge> tree = mst(4, edges);
        int totalWeight = tree.stream().mapToInt(Edge::weight).sum();
        System.out.println("Kruskal MST edges: " + tree);
        System.out.println("Total MST weight: " + totalWeight);
    }
}
