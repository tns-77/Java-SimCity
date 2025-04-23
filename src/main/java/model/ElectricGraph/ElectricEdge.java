package main.java.model.ElectricGraph;

public class ElectricEdge {
    private ElectricNode from;
    private ElectricNode to;
    private double weight;

    public ElectricEdge(ElectricNode from, ElectricNode to, double weight) {
        this.from = from;
        this.to = to;
        this.weight = weight;
    }

    public ElectricNode getFrom() { return from; }
    public ElectricNode getTo() { return to; }
    public double getWeight() { return weight; }
}

