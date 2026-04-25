import org.json.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class JsonReader {
    public static Graph durakBilgileriniOku(String filePath) {
        Graph graph = new Graph();
        try {
            String content = new String(Files.readAllBytes(Paths.get(filePath)));
            JSONObject jsonObject = new JSONObject(content);
            JSONArray duraklar = jsonObject.getJSONArray("duraklar");

            for (int i = 0; i < duraklar.length(); i++) {
                JSONObject stop = duraklar.getJSONObject(i);
                GraphNodes node = new GraphNodes(
                        stop.getString("id"),
                        stop.getString("name"),
                        stop.getString("type"),
                        stop.getBoolean("sonDurak"),
                        stop.getDouble("lat"),
                        stop.getDouble("lon")
                );
                graph.addNode(node);
            }

            for (int i = 0; i < duraklar.length(); i++) {
                JSONObject stop = duraklar.getJSONObject(i);
                GraphNodes node = graph.getNode(stop.getString("id"));

                if (stop.has("nextStops")) {
                    JSONArray nextStops = stop.getJSONArray("nextStops");
                    for (int j = 0; j < nextStops.length(); j++) {
                        JSONObject nextStop = nextStops.getJSONObject(j);
                        GraphNodes targetNode = graph.getNode(nextStop.getString("stopId"));
                        if (targetNode != null) {
                            node.addEdge(new GraphEdges(targetNode, nextStop.getFloat("mesafe"), nextStop.getInt("sure"), nextStop.getFloat("ucret"), false));
                        }
                    }
                }

                if (stop.has("transfer") && !stop.isNull("transfer")) {
                    JSONObject transfer = stop.getJSONObject("transfer");
                    GraphNodes transferNode = graph.getNode(transfer.getString("transferStopId"));

                    if (transferNode != null) {
                        node.addEdge(new GraphEdges(transferNode, 0.0f, transfer.getInt("transferSure"), transfer.getFloat("transferUcret"), true));
                    }
                }

            }

        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
        }
        return graph;
    }
    public static double[] taksiBilgileriniOku(String filePath) {
        try {
            String jsonContent = new String(Files.readAllBytes(Paths.get(filePath)));

            JSONObject json = new JSONObject(jsonContent);
            JSONObject taxi = json.getJSONObject("taxi");

            double openingFee = taxi.getDouble("openingFee");
            double costPerKm = taxi.getDouble("costPerKm");

            return new double[]{openingFee, costPerKm};

        } catch (Exception e) {
            System.out.println("Hata: " + e.getMessage());
            return null;
        }
    }
}
