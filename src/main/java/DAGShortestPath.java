

import java.util.*;

/**
 * Shortest and longest paths in DAG
 */
public class DAGShortestPath {

    public static class Result {
        public int[] dist;
        public int[] pred;
        public int source;

        public Result(int[] dist, int[] pred, int source) {
            this.dist = dist;
            this.pred = pred;
            this.source = source;
        }

        public List<Integer> getPath(int target) {
            if (dist[target] == Integer.MAX_VALUE) return new ArrayList<>();
            List<Integer> path = new ArrayList<>();
            for (int u = target; u != source; u = pred[u]) {
                path.add(u);
            }
            path.add(source);
            Collections.reverse(path);
            return path;
        }
    }

    public static Result shortestPath(Graph graph, int source) {
        int n = graph.n;
        int[] dist = new int[n];
        int[] pred = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(pred, -1);
        dist[source] = 0;

        List<Integer> order = TopologicalSort.sort(graph);

        for (int u : order) {
            if (dist[u] != Integer.MAX_VALUE) {
                for (int[] edge : graph.adj.get(u)) {
                    int v = edge[0], w = edge[1];
                    if (dist[u] + w < dist[v]) {
                        dist[v] = dist[u] + w;
                        pred[v] = u;
                    }
                }
            }
        }

        return new Result(dist, pred, source);
    }

    public static Result longestPath(Graph graph, int source) {
        int n = graph.n;
        int[] dist = new int[n];
        int[] pred = new int[n];
        Arrays.fill(dist, Integer.MIN_VALUE);
        Arrays.fill(pred, -1);
        dist[source] = 0;

        List<Integer> order = TopologicalSort.sort(graph);

        for (int u : order) {
            if (dist[u] != Integer.MIN_VALUE) {
                for (int[] edge : graph.adj.get(u)) {
                    int v = edge[0], w = edge[1];
                    if (dist[u] + w > dist[v]) {
                        dist[v] = dist[u] + w;
                        pred[v] = u;
                    }
                }
            }
        }

        return new Result(dist, pred, source);
    }

    public static Result criticalPath(Graph graph) {
        // Find longest path from any source to any target
        int n = graph.n;
        int[] inDegree = new int[n];
        int[] dist = new int[n];
        int[] pred = new int[n];
        Arrays.fill(pred, -1);

        // Calculate in-degrees
        for (int u = 0; u < n; u++) {
            for (int[] edge : graph.adj.get(u)) {
                inDegree[edge[0]]++;
            }
        }

        // Initialize with zero in-degree nodes
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            if (inDegree[i] == 0) {
                q.add(i);
                dist[i] = 0;
            }
        }

        // Process in topological order
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int[] edge : graph.adj.get(u)) {
                int v = edge[0], w = edge[1];
                if (dist[u] + w > dist[v]) {
                    dist[v] = dist[u] + w;
                    pred[v] = u;
                }
                if (--inDegree[v] == 0) {
                    q.add(v);
                }
            }
        }

        // Find the maximum distance
        int maxDist = 0, endNode = 0;
        for (int i = 0; i < n; i++) {
            if (dist[i] > maxDist) {
                maxDist = dist[i];
                endNode = i;
            }
        }

        return new Result(dist, pred, -1); // source not needed for critical path
    }
}