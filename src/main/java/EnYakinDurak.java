public class EnYakinDurak {
    public static String findNearest(Graph graph, double startLat, double startLon) {
        if (graph == null || graph.nodes == null || graph.nodes.isEmpty()) {
            return null;
        }

        GraphNodes nearestNode = null;
        double shortestDistance = Double.MAX_VALUE;

        for (GraphNodes node : graph.nodes.values()) {
            double distance = DistanceCalculator.haversine(startLat, startLon, node.lat, node.lon);
            if (distance < shortestDistance) {
                shortestDistance = distance;
                nearestNode = node;
            }
        }

        assert nearestNode != null;
        return nearestNode.getID();
    }

    public static double[] findNearestCoordinats(Graph graph, double startLat, double startLon) {
        if (graph == null || graph.nodes == null || graph.nodes.isEmpty()) {
            return null;
        }

        GraphNodes nearestNode = null;
        double shortestDistance = Double.MAX_VALUE;

        for (GraphNodes node : graph.nodes.values()) {
            double distance = DistanceCalculator.haversine(startLat, startLon, node.lat, node.lon);
            if (distance < shortestDistance) {
                shortestDistance = distance;
                nearestNode = node;
            }
        }

        assert nearestNode != null;
        return nearestNode.getcoordinates();
    }
}
