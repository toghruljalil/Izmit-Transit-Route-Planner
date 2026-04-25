public class GraphEdges {
    GraphNodes targetNode;
    float mesafe;
    float sure;
    float ucret;
    boolean isTransfer;

    public GraphEdges(GraphNodes targetNode, float mesafe, int sure, float ucret, boolean isTransfer) {
        this.targetNode = targetNode;
        this.mesafe = mesafe;
        this.sure = sure;
        this.ucret = ucret;
        this.isTransfer = isTransfer;
    }

    public GraphNodes getTarget() {
        return targetNode;
    }

    public float getDistance() {
        return mesafe;
    }

    public float getCost() {
        return ucret;
    }

    public float getTime() {
        return sure;
    }

    @Override
    public String toString() {
        return "-> " + targetNode.name + " (Mesafe: " + mesafe + " km, Süre: " + sure + " dk, Ücret: " + ucret + " TL"
                + (isTransfer ? ", Transfer" : "") + ")";
    }
}
