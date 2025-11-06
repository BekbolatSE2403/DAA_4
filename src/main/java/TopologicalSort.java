

import java.util.*;

/**
 * Kahn's algorithm for topological sorting
 */
public class TopologicalSort {
    public static List<Integer> sort(Graph graph) {
        int n = graph.n;
        int[] inDegree = new int[n];

        // Calculate in-degrees
        for (int u = 0; u < n; u++) {
            for (int[] edge : graph.adj.get(u)) {
                inDegree[edge[0]]++;
            }
        }

        // Queue for zero in-degree nodes
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) q.add(i);
        }

        List<Integer> order = new ArrayList<>();
        while (!q.isEmpty()) {
            int u = q.poll();
            order.add(u);

            for (int[] edge : graph.adj.get(u)) {
                int v = edge[0];
                if (--inDegree[v] == 0) {
                    q.add(v);
                }
            }
        }

        return order;
    }

    public static boolean isDAG(Graph graph) {
        return sort(graph).size() == graph.n;
    }
}