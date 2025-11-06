

import google.gson.*;
import java.io.*;
import java.util.*;

public class TestDataGenerator {

    public static void generateDataset(String filename, int nodes, List<int[]> edges, int source) throws IOException {
        JsonObject json = new JsonObject();
        json.addProperty("directed", true);
        json.addProperty("n", nodes);
        json.addProperty("source", source);
        json.addProperty("weight_model", "edge");

        JsonArray edgesArray = new JsonArray();
        for (int[] edge : edges) {
            JsonObject e = new JsonObject();
            e.addProperty("u", edge[0]);
            e.addProperty("v", edge[1]);
            e.addProperty("w", edge[2]);
            edgesArray.add(e);
        }
        json.add("edges", edgesArray);

        try (FileWriter writer = new FileWriter("data/" + filename)) {
            new Gson().toJson(json, writer);
        }
    }

    public static void main(String[] args) throws IOException {
        // Generate small test case
        List<int[]> edges1 = Arrays.asList(
                new int[]{0, 1, 2}, new int[]{1, 2, 3}, new int[]{2, 0, 1}, // cycle
                new int[]{2, 3, 4}, new int[]{3, 4, 2}
        );
        generateDataset("small1.json", 5, edges1, 0);

        // Generate DAG test case
        List<int[]> edges2 = Arrays.asList(
                new int[]{0, 1, 1}, new int[]{0, 2, 4}, new int[]{1, 3, 2},
                new int[]{2, 3, 1}, new int[]{3, 4, 3}
        );
        generateDataset("dag1.json", 5, edges2, 0);

        System.out.println("Test datasets generated in data/ folder");
    }
}