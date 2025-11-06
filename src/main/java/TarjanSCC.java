
import java.util.*;

/**
 * Tarjan's algorithm for Strongly Connected Components
 */
public class TarjanSCC {
    private int index;
    private int[] ids, low;
    private boolean[] onStack;
    private Stack<Integer> stack;
    public List<List<Integer>> components;
    public int[] compId;
    public Graph condensation;

    public void findSCC(Graph graph) {
        int n = graph.n;
        ids = new int[n]; Arrays.fill(ids, -1);
        low = new int[n];
        onStack = new boolean[n];
        stack = new Stack<>();
        components = new ArrayList<>();
        compId = new int[n];
        index = 0;

        for (int i = 0; i < n; i++) {
            if (ids[i] == -1) dfs(graph, i);
        }
        buildCondensation(graph);
    }

    private void dfs(Graph graph, int u) {
        ids[u] = low[u] = index++;
        stack.push(u);
        onStack[u] = true;

        for (int[] edge : graph.adj.get(u)) {
            int v = edge[0];
            if (ids[v] == -1) {
                dfs(graph, v);
                low[u] = Math.min(low[u], low[v]);
            } else if (onStack[v]) {
                low[u] = Math.min(low[u], ids[v]);
            }
        }

        if (ids[u] == low[u]) {
            List<Integer> comp = new ArrayList<>();
            int v;
            do {
                v = stack.pop();
                onStack[v] = false;
                comp.add(v);
                compId[v] = components.size();
            } while (v != u);
            components.add(comp);
        }
    }

    private void buildCondensation(Graph graph) {
        condensation = new Graph(components.size(), true);
        Set<String> edges = new HashSet<>();

        for (int u = 0; u < graph.n; u++) {
            for (int[] edge : graph.adj.get(u)) {
                int v = edge[0];
                int cu = compId[u], cv = compId[v];
                if (cu != cv && !edges.contains(cu + "-" + cv)) {
                    condensation.addEdge(cu, cv, 0);
                    edges.add(cu + "-" + cv);
                }
            }
        }
    }
}