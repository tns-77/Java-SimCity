package main.java.model.ElectricGraph;

import java.util.HashMap;
import java.util.Map;
import main.java.model.*;
import main.java.model.Building.*;


public class ElectricGraphBuilder {

    private int nodeId = 0;

    public ElectricNetworkGraph buildFromGrille(GrilleManager grille) {
        ElectricNetworkGraph graph = new ElectricNetworkGraph();
        Map<Building, ElectricNode> nodeMap = new HashMap<>();
        Map<ZoneStatistique, ElectricNode> zoneNodeMap = new HashMap<>();
        int nodeId = 0;
    
        // SuperSource et SuperSink
        ElectricNode superSource = new ElectricNode(nodeId++, -1, -1, true, false, 0);
        ElectricNode superSink = new ElectricNode(nodeId++, -2, -2, false, true, 0);
        graph.addNode(superSource);
        graph.addNode(superSink);
    
        // 1. Créer les ElectricNode pour chaque poteau
        for (Building b : grille.getBuildings()) {
            if (b instanceof ElectricPole pole) {
                ElectricNode node = new ElectricNode(nodeId++, pole.getXpos(), pole.getYpos(), false, false, 0);
                nodeMap.put(pole, node);
                graph.addNode(node);
            }
        }
    
        // 2. Créer les ElectricNode pour chaque centrale
        for (Building b : grille.getBuildings()) {
            if (b instanceof PowerPlant plant) {
                ElectricNode node = new ElectricNode(nodeId++, plant.getXpos(), plant.getYpos(), true, false, plant.getProductionValue());
                nodeMap.put(plant, node);
                graph.addNode(node);
    
                // superSource → centrale (capacité = production)
                graph.addEdge(superSource, node, 1.0, plant.getProductionValue());
    
                // centrale → poteaux connectés (capacité large)
                for (ElectricPole connectedPole : plant.getConnectedPoles()) {
                    ElectricNode poleNode = nodeMap.get(connectedPole);
                    if (poleNode != null) {
                        graph.addEdge(node, poleNode, 1.0, plant.getProductionValue());
                    }
                }
            }
        }
    
        // 3. Connexions entre poteaux (bidirectionnel, capacité large)
        for (Building b : grille.getBuildings()) {
            if (b instanceof ElectricPole pole1) {
                ElectricNode node1 = nodeMap.get(pole1);
                for (ElectricPole pole2 : pole1.getConnectedPoles()) {
                    ElectricNode node2 = nodeMap.get(pole2);
                    if (node1 != null && node2 != null && node1.getId() < node2.getId()) {
                        double weight = Math.abs(pole1.getXpos() - pole2.getXpos()) + Math.abs(pole1.getYpos() - pole2.getYpos());
                        graph.addEdge(node1, node2, weight, 300);
                        graph.addEdge(node2, node1, weight, 300);
                    }
                }
            }
        }
    
        // 4. Connexion factory → poteaux et superSink
for (Building b : grille.getBuildings()) {
    if (b instanceof ElectricalFactory factory) {
        // Trouver la zone associée à la factory
        ZoneStatistique zone = null;
        for (ZoneStatistique z : grille.getZones()) {
            if (z.contient(factory)) {
                zone = z;
                break;
            }
        }

        if (zone == null) {
            // System.out.println("⚠️ Factory non incluse dans une zone : (" + factory.getXpos() + "," + factory.getYpos() + ")");
            continue;
        }

        int demand = zone.getTotalDemand(); // ✅ Demande réelle

        ElectricNode node = new ElectricNode(nodeId++, factory.getXpos(), factory.getYpos(), false, true, demand);
        nodeMap.put(factory, node);
        graph.addNode(node);

        for (ElectricPole connectedPole : factory.getConnectedPoles()) {
            ElectricNode poleNode = nodeMap.get(connectedPole);
            if (poleNode != null) {
                graph.addEdge(poleNode, node, 1.0, demand);
            }
        }

        graph.addEdge(node, superSink, 1.0, demand);
        zoneNodeMap.put(zone, node);
    }
}

graph.setSuperSource(superSource);
graph.setSuperSink(superSink);
graph.setZoneNodeMap(zoneNodeMap);

    
        // System.out.println("\uD83D\uDD0C Graphe électrique construit :");
        // System.out.println("➡️  " + graph.getNodes().size() + " noeuds");
        // System.out.println("➡️  " + graph.getEdges().size() + " arêtes");
        // for (ElectricEdge edge : graph.getEdges()) {
        //     System.out.println("  - " + edge.getFrom().getId() + " → " + edge.getTo().getId() + " | cap: " + edge.getCapacity());
        // }
    
        return graph;
    }
    
}

