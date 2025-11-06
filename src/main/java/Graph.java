

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import java.io.*;
import java.util.*;

/**
 * Simple graph representation for the scheduling problem
 */
public class Graph {
    public int n;
    public List<List<int[]>> adj; // [v, weight]
    public boolean directed;
    public int source;

    public Graph(int n, boolean directed) {
        this.n = n;
        this.directed = directed;
        this.adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
    }

    public void addEdge(int u, int v, int weight) {
        adj.get(u).add(new int[]{v, weight});
        if (!directed) {
            adj.get(v).add(new int[]{u, weight});
        }
    }

    public Graph getTranspose() {
        Graph transpose = new Graph(n, directed);
        for (int u = 0; u < n; u++) {
            for (int[] edge : adj.get(u)) {
                transpose.addEdge(edge[0], u, edge[1]);
            }
        }
        return transpose;
    }
}