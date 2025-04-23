package main.java.model.ElectricGraph;

import java.util.ArrayList;
import java.util.List;

public class ElectricNetworkGraph {
    private List<ElectricNode> nodes = new ArrayList<>();
    private List<ElectricEdge> edges = new ArrayList<>();

    public void addNode(ElectricNode node) {
        nodes.add(node);
    }

    public void addEdge(ElectricNode from, ElectricNode to, double weight) {
        edges.add(new ElectricEdge(from, to, weight));
    }

    public List<ElectricNode> getNodes() { return nodes; }
    public List<ElectricEdge> getEdges() { return edges; }
}

