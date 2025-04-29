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
         // création du Super-Source et du Super-Puit
         ElectricNode superSource = new ElectricNode(nodeId++, -1, -1, true, false, 0);
         ElectricNode superSink = new ElectricNode(nodeId++, -2, -2, false, true, 0);
    
         graph.addNode(superSource);
        graph.addNode(superSink);

        // 1. Ajoute les ElectricPole
        for (Building b : grille.getBuildings()) {
            if (b instanceof ElectricPole pole) {
                ElectricNode node = new ElectricNode(nodeId++, pole.getXpos(), pole.getYpos(), false, false, 0);
                nodeMap.put(pole, node);
                graph.addNode(node);
            }
        }

        // 2. Ajoute les sources (centrales)
        for (Building b : grille.getBuildings()) {
            if (b instanceof PowerPlant plant) {
                ElectricNode node = new ElectricNode(nodeId++, plant.getXpos(), plant.getYpos(), true, false, plant.getEnergyOutput());
                nodeMap.put(plant, node);
                graph.addNode(node);
            
                // cconnexion aux poteaux adjacents
                int[] dx = {0,  0, 1, -1};
                int[] dy = {1, -1, 0,  0};
            
                for (int d = 0; d < 4; d++) {
                    int nx = plant.getXpos() + dx[d];
                    int ny = plant.getYpos() + dy[d];
            
                    Case c = grille.getGrille().getCase(nx, ny);
                    if (c.getBuilding() instanceof ElectricPole adjPole) {
                        ElectricNode poleNode = nodeMap.get(adjPole);
                        if (poleNode != null) {
                            graph.addEdge(node, poleNode, 1); // centrale -> poteau
                        }
                    }
                }
            
                // connexion super-source -> centrale
                graph.addEdge(superSource, node, plant.getProductionValue());
            }
            
            

        }

                // 3. ajoute les zones comme puits
        for (ZoneStatistique zone : grille.getZones()) {
            ElectricNode zoneNode = new ElectricNode(nodeId++, zone.getX(), zone.getY(), false, true, zone.getTotalDemand());
            zoneNodeMap.put(zone, zoneNode);
            graph.addNode(zoneNode);
            graph.addEdge(zoneNode, superSink, zone.getTotalDemand());


            
            // Ajoute une connexion entre la centrale (PowerPlant) et les poteaux adjacents
for (Building b : grille.getBuildings()) {
    if (b instanceof PowerPlant plant) {
        ElectricNode plantNode = new ElectricNode(nodeId++, plant.getXpos(), plant.getYpos(), true, false, plant.getEnergyOutput());
        nodeMap.put(plant, plantNode);
        graph.addNode(plantNode);

        // Log pour vérifier la centrale
        System.out.println("Centrale ajoutée: " + plant.getXpos() + ", " + plant.getYpos() + " avec capacité: " + plant.getEnergyOutput());

        // Connexion de la centrale aux poteaux adjacents
        int[] dx = {0,  0, 1, -1};
        int[] dy = {1, -1, 0,  0};

        for (int d = 0; d < 4; d++) {
            int nx = plant.getXpos() + dx[d];
            int ny = plant.getYpos() + dy[d];

            Case c = grille.getGrille().getCase(nx, ny);
            if (c.getBuilding() instanceof ElectricPole adjPole) {
                ElectricNode poleNode = nodeMap.get(adjPole);
                if (poleNode != null) {
                    graph.addEdge(plantNode, poleNode, 500); // La capacité des câbles (500 W ici)

                    // Log pour vérifier la connexion
                    System.out.println("Connexion ajoutée entre centrale (" + plant.getXpos() + ", " + plant.getYpos() + ") et poteau (" + adjPole.getXpos() + ", " + adjPole.getYpos() + ")");
                }
            }
        }
    }
}

        }


        // connexions entre poteaux déjà définies dans le jeu
        for (Building b : grille.getBuildings()) {
            if (b instanceof ElectricPole pole1) {
                ElectricNode node1 = nodeMap.get(pole1);
                for (ElectricPole pole2 : pole1.getConnectedPoles()) {
                    ElectricNode node2 = nodeMap.get(pole2);
                    if (node1 != null && node2 != null && node1.getId() < node2.getId()) {
                        double weight = Math.abs(pole1.getXpos() - pole2.getXpos()) + Math.abs(pole1.getYpos() - pole2.getYpos());
                        graph.addEdge(node1, node2, weight);
                    }
                }
            }

            

        }

        graph.setSuperSource(superSource);
        graph.setSuperSink(superSink);
        graph.setZoneNodeMap(zoneNodeMap);


        return graph;
    }
}

