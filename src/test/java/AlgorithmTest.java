

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class AlgorithmTest {

    @Test
    public void testSCC() {
        Graph g = new Graph(5, true);
        g.addEdge(0, 1, 1);
        g.addEdge(1, 2, 1);
        g.addEdge(2, 0, 1); // cycle: 0-1-2
        g.addEdge(1, 3, 1);
        g.addEdge(3, 4, 1);

        TarjanSCC scc = new TarjanSCC();
        scc.findSCC(g);

        assertEquals(3, scc.components.size());
        assertTrue(scc.components.get(0).size() == 3); // cycle component
    }

    @Test
    public void testTopologicalSort() {
        Graph g = new Graph(4, true);
        g.addEdge(0, 1, 1);
        g.addEdge(1, 2, 1);
        g.addEdge(2, 3, 1);

        List<Integer> order = TopologicalSort.sort(g);
        assertEquals(4, order.size());
        assertEquals(0, order.get(0)); // 0 should come first
    }

    @Test
    public void testShortestPath() {
        Graph g = new Graph(4, true);
        g.addEdge(0, 1, 2);
        g.addEdge(0, 2, 1);
        g.addEdge(1, 3, 3);
        g.addEdge(2, 3, 5);

        DAGShortestPath.Result result = DAGShortestPath.shortestPath(g, 0);
        assertEquals(5, result.dist[3]); // 0->1->3 = 2+3=5 is shorter than 0->2->3=1+5=6
    }
}