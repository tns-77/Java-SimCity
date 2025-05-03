package main.java.model.ElectricGraph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import main.java.model.ZoneStatistique;

public class ElectricNetworkGraph {
    private List<ElectricNode> nodes = new ArrayList<>();
    private List<ElectricEdge> edges = new ArrayList<>();

     private ElectricNode superSource;
    private ElectricNode superSink;
    private Map<ZoneStatistique, ElectricNode> zoneNodeMap = new HashMap<>();

    public ElectricNode getSuperSource() { return superSource; }
    public ElectricNode getSuperSink() { return superSink; }
    public Map<ZoneStatistique, ElectricNode> getZoneNodeMap() { return zoneNodeMap; }

    // Et setter lors du build du graphe
    public void setSuperSource(ElectricNode superSource) { this.superSource = superSource; }
    public void setSuperSink(ElectricNode superSink) { this.superSink = superSink; }
    public void setZoneNodeMap(Map<ZoneStatistique, ElectricNode> map) { this.zoneNodeMap = map; }


    public void addNode(ElectricNode node) {
        nodes.add(node);
    }

    public void addEdge(ElectricNode from, ElectricNode to, double weight, double capacity) {
        edges.add(new ElectricEdge(from, to, weight, capacity));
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

    


    public void applyFordFulkerson(ElectricNode superSource, ElectricNode superSink) {
        // 1. Initialiser tous les flux à 0
        for (ElectricEdge edge : edges) {
            edge.setFlow(0);
        }
    
        System.out.println("Début de l'algorithme Ford-Fulkerson");
    
        // 2. Répéter tant qu'un chemin augmentant existe
        while (true) {
            List<ElectricEdge> path = findAugmentingPath(superSource, superSink);
            if (path == null) {
                System.out.println("Aucun chemin augmentant trouvé, fin de l'algorithme.");
                break; // Plus de chemin disponible ➔ Algo terminé
            }
    
            // Log du chemin trouvé
            System.out.println("Chemin augmentant trouvé avec les arêtes : ");
            for (ElectricEdge edge : path) {
                System.out.println("Arête: " + edge.getFrom().getId() + " -> " + edge.getTo().getId() + " avec capacité résiduelle : " + edge.getRemainingCapacity());
            }
    
            // 3. Trouver le bottleneck (plus petite capacité résiduelle sur le chemin)
            double bottleneck = Double.MAX_VALUE;
            for (ElectricEdge edge : path) {
                bottleneck = Math.min(bottleneck, edge.getRemainingCapacity());
            }

    
            System.out.println("Bottleneck : " + bottleneck);
    
            // 4. Appliquer le flux sur tout le chemin
            for (ElectricEdge edge : path) {
                edge.addFlow(bottleneck);
                // Log pour vérifier le flux ajouté
                System.out.println("Flux ajouté à l'arête: " + edge.getFrom().getId() + " -> " + edge.getTo().getId() + " Nouveau flux: " + edge.getFlow());
            }
        }
    }
    

    private List<ElectricEdge> findAugmentingPath(ElectricNode source, ElectricNode sink) {
    Map<ElectricNode, ElectricEdge> parentMap = new HashMap<>();
    Queue<ElectricNode> queue = new LinkedList<>();

    queue.add(source);

    while (!queue.isEmpty()) {
        ElectricNode current = queue.poll();

        for (ElectricEdge edge : edges) {
            if (edge.getFrom() == current && edge.getRemainingCapacity() > 0) {
                ElectricNode neighbor = edge.getTo();
                if (!parentMap.containsKey(neighbor)) {
                    parentMap.put(neighbor, edge);
                    if (neighbor == sink) {
                        // Reconstituer le chemin
                        List<ElectricEdge> path = new ArrayList<>();
                        ElectricNode back = sink;
                        while (back != source) {
                            ElectricEdge e = parentMap.get(back);
                            path.add(0, e);
                            back = e.getFrom();
                        }
                        return path;
                    }
                    queue.add(neighbor);
                }
            }
        }
    }
    return null; // Aucun chemin augmentant trouvé
    }

    


    public void updateZoneAlimentation(Map<ZoneStatistique, ElectricNode> zoneNodeMap, ElectricNode superSink) {
        for (Map.Entry<ZoneStatistique, ElectricNode> entry : zoneNodeMap.entrySet()) {
            ZoneStatistique zone = entry.getKey();
            ElectricNode nodeZone = entry.getValue();
    
            for (ElectricEdge edge : edges) {
                if (edge.getFrom() == nodeZone && edge.getTo() == superSink) {
                    int fluxRecu = edge.getFlow();
                    int demandeTotale = zone.getTotalDemand();
                    
                    double pourcentage = (demandeTotale == 0) ? 0.0 : (double) Math.min(fluxRecu, demandeTotale) / demandeTotale;
                    
                    zone.setPourcentageAlimentation(pourcentage);
                    zone.setFluxRecu(fluxRecu);
                    break;
                }
            }
        }
    }
    


    


    public List<ElectricNode> getNodes() { return nodes; }
    public List<ElectricEdge> getEdges() { return edges; }
}

