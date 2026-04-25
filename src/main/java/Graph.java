import java.util.HashMap;
import java.util.Map;

public class Graph {
    Map<String, GraphNodes> nodes;

    public Graph() {
        nodes = new HashMap<>();
    }

    public void addNode(GraphNodes node) {
        nodes.put(node.id, node);
    }

    public GraphNodes getNode(String id) {
        return nodes.get(id);
    }
}
