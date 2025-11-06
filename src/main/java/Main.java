

import java.io.IOException;
import java.util.*;

/**
 * Main class that runs all algorithms and demonstrates the complete workflow
 */
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("=== Smart Campus Scheduling ===");

            // Load the graph
            Graph graph = GraphLoader.loadFromJson("data/tasks.json");
            System.out.println("Loaded graph with " + graph.n + " nodes");

            // 1. SCC Computation
            System.out.println("\n1. STRONGLY CONNECTED COMPONENTS");
            TarjanSCC scc = new TarjanSCC();
            scc.findSCC(graph);

            System.out.println("Found " + scc.components.size() + " components:");
            for (int i = 0; i < scc.components.size(); i++) {
                System.out.println("  Component " + i + ": " + scc.components.get(i));
            }

            // 2. Topological Sort on Condensation Graph
            System.out.println("\n2. TOPOLOGICAL SORT");
            List<Integer> topoOrder = TopologicalSort.sort(scc.condensation);
            System.out.println("Topological order of components: " + topoOrder);

            // 3. Shortest Paths in DAG
            System.out.println("\n3. SHORTEST PATHS IN DAG");
            DAGShortestPath.Result shortest = DAGShortestPath.shortestPath(graph, graph.source);
            System.out.println("Shortest distances from node " + graph.source + ":");
            for (int i = 0; i < graph.n; i++) {
                System.out.println("  to " + i + ": " +
                        (shortest.dist[i] == Integer.MAX_VALUE ? "∞" : shortest.dist[i]));
            }

            // 4. Longest Path (Critical Path)
            System.out.println("\n4. CRITICAL PATH (LONGEST PATH)");
            DAGShortestPath.Result longest = DAGShortestPath.criticalPath(graph);

            // Find the actual critical path
            int maxDist = 0, endNode = 0;
            for (int i = 0; i < graph.n; i++) {
                if (longest.dist[i] > maxDist) {
                    maxDist = longest.dist[i];
                    endNode = i;
                }
            }

            List<Integer> criticalPath = new ArrayList<>();
            for (int u = endNode; u != -1; u = longest.pred[u]) {
                criticalPath.add(u);
            }
            Collections.reverse(criticalPath);

            System.out.println("Critical path length: " + maxDist);
            System.out.println("Critical path: " + criticalPath);

        } catch (IOException e) {
            System.out.println("Error loading graph: " + e.getMessage());
        }
    }
}