
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.io.*;

public class GraphLoader {
    public static Graph loadFromJson(String filename) throws IOException {
        JsonObject json = new Gson().fromJson(new FileReader(filename), JsonObject.class);

        boolean directed = json.get("directed").getAsBoolean();
        int n = json.get("n").getAsInt();
        int source = json.has("source") ? json.get("source").getAsInt() : 0;

        Graph graph = new Graph(n, directed);
        graph.source = source;

        JsonArray edges = json.getAsJsonArray("edges");
        for (JsonElement e : edges) {
            JsonObject edge = e.getAsJsonObject();
            int u = edge.get("u").getAsInt();
            int v = edge.get("v").getAsInt();
            int w = edge.get("w").getAsInt();
            graph.addEdge(u, v, w);
        }

        return graph;
    }
}