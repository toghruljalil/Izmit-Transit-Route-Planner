import java.util.*;

class EnUcuzRota {
    public static List<GraphNodes> findCheapestPath(GraphNodes start, GraphNodes goal) {
        Map<GraphNodes, Double> costMap = new HashMap<>();
        Map<GraphNodes, GraphNodes> previousNodes = new HashMap<>();
        PriorityQueue<GraphNodes> queue = new PriorityQueue<>(Comparator.comparingDouble(costMap::get));

        costMap.put(start, 0.0);
        queue.add(start);

        while (!queue.isEmpty()) {
            GraphNodes current = queue.poll();

            if (current.equals(goal)) {
                return reconstructPath(previousNodes, goal);
            }

            for (GraphEdges edge : current.getEdges()) {
                GraphNodes neighbor = edge.getTarget();
                double newCost = costMap.get(current) + edge.getCost();

                if (!costMap.containsKey(neighbor) || newCost < costMap.get(neighbor)) {
                    costMap.put(neighbor, newCost);
                    previousNodes.put(neighbor, current);
                    queue.add(neighbor);
                }
            }
        }
        return Collections.emptyList();
    }

    private static List<GraphNodes> reconstructPath(Map<GraphNodes, GraphNodes> previousNodes, GraphNodes goal) {
        List<GraphNodes> path = new ArrayList<>();
        for (GraphNodes at = goal; at != null; at = previousNodes.get(at)) {
            path.add(at);
        }
        Collections.reverse(path);
        return path;
    }

    public static float[] PathDetails(List<GraphNodes> path) {
        float totalDistance = 0.0f;
        float totalTime = 0.0f;
        float totalCost = 0.0f;

        for (int i = 0; i < path.size() - 1; i++) {
            GraphNodes from = path.get(i);
            GraphNodes to = path.get(i + 1);

            for (GraphEdges edge : from.getEdges()) {
                if (edge.getTarget().equals(to)) {
                    totalDistance += edge.getDistance();
                    totalTime += edge.getTime();
                    totalCost += edge.getCost();
                    break;
                }
            }
        }

        return new float[]{totalDistance, totalTime, totalCost};
    }
}
