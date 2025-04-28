package main.java.model.ElectricGraph;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class ElectricNetworkGraph {
    private List<ElectricNode> nodes = new ArrayList<>();
    private List<ElectricEdge> edges = new ArrayList<>();

    public void addNode(ElectricNode node) {
        nodes.add(node);
    }

    public void addEdge(ElectricNode from, ElectricNode to, double weight) {
        edges.add(new ElectricEdge(from, to, weight,99999));
    }

     public Set<ElectricNode> getAlimentees() {
    Set<ElectricNode> alimentees = new HashSet<>();
    Queue<ElectricNode> queue = new LinkedList<>();

    for (ElectricNode node : nodes) {
        if (node.isSource()) {
            queue.add(node);
            alimentees.add(node);
        }
    }

    while (!queue.isEmpty()) {
        ElectricNode courant = queue.poll();
        for (ElectricEdge edge : edges) {
            ElectricNode voisin = null;

            if (edge.getFrom() == courant) voisin = edge.getTo();
            else if (edge.getTo() == courant) voisin = edge.getFrom();

            if (voisin != null && !alimentees.contains(voisin)) {
                queue.add(voisin);
                alimentees.add(voisin);
            }
        }
    }

        return alimentees;
    }


    public List<ElectricNode> getNodes() { return nodes; }
    public List<ElectricEdge> getEdges() { return edges; }
}

