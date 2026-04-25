import java.util.ArrayList;
import java.util.List;

public class GraphNodes {
    String id;
    String name;
    String type;
    boolean sonDurak;
    double lat, lon;
    List<GraphEdges> edges;

    public GraphNodes(String id, String name, String type, boolean sonDurak, double lat, double lon) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.sonDurak = sonDurak;
        this.lat = lat;
        this.lon = lon;
        this.edges = new ArrayList<>();
    }

    public void addEdge(GraphEdges edge) {
        edges.add(edge);
    }

    public List<GraphEdges> getEdges() {
        return edges;
    }

    public String getID() {
        return id;
    }

    public double[] getcoordinates() {
        return new double[]{lat, lon};
    }

    @Override
    public String toString() {
        return name + " (" + type + ")";
    }
}
