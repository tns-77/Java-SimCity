package main.java.model;

import java.util.HashMap;
import java.util.Map;


public class GameConfig {


    public static final Map<BuildingType, Integer> structureSizes = new HashMap<>();

    public static final Map<BuildingType, Integer> tileCost = new HashMap<>();

    public static final Map<BuildingType , Integer> buildingConstructionCost = new HashMap<>();

    public static final Map<BuildingType , Integer> buildingDestructionCost = new HashMap<>();


    // Initialisation des tailles et coûts des bâtiments
    static {
        // Définition des tailles des bâtiments en nombre de cases
        structureSizes.put(BuildingType.HOUSE, 2); // Maison = 2x2
        structureSizes.put(BuildingType.FACTORY_PROCESSING, 4); // Usine de traitement = 4x4
        structureSizes.put(BuildingType.FACTORY_CHEMICAL, 3); // Usine chimique = 3x3
        structureSizes.put(BuildingType.POLICE, 3); // Poste de police = 3x3
        structureSizes.put(BuildingType.HOSPITAL, 5); // Hôpital = 5x5
        structureSizes.put(BuildingType.SCHOOL, 2); // École = 2x2
        structureSizes.put(BuildingType.POST, 2); // Bureau de poste = 2x2
        structureSizes.put(BuildingType.FIRE_STATION, 3); // Caserne de pompiers = 3x3
        structureSizes.put(BuildingType.AIRPORT,7);
        structureSizes.put(BuildingType.BUS, 1);
        structureSizes.put(BuildingType.SUBWAY, 1);
        structureSizes.put(BuildingType.ROAD, 1);

        // Définition des coûts de construction des bâtiments
        tileCost.put(BuildingType.FACTORY_MANUFACTURING, 150);
        tileCost.put(BuildingType.FACTORY_PROCESSING, 150);
        tileCost.put(BuildingType.POLICE, 400);
        tileCost.put(BuildingType.FIRE_STATION, 400);
        tileCost.put(BuildingType.HOSPITAL, 1000);
        tileCost.put(BuildingType.SCHOOL, 600);
        tileCost.put(BuildingType.HOUSE, 1200);
        tileCost.put(BuildingType.MAYOR, 350);
        tileCost.put(BuildingType.AIRPORT, 1200);
        tileCost.put(BuildingType.BUS, 100);
        tileCost.put(BuildingType.SUBWAY, 100);
        tileCost.put(BuildingType.ROAD, 10);

        buildingConstructionCost.put(BuildingType.FACTORY_MANUFACTURING, 10);
        buildingConstructionCost.put(BuildingType.FACTORY_PROCESSING, 10);
        buildingConstructionCost.put(BuildingType.POLICE, 20);
        buildingConstructionCost.put(BuildingType.FIRE_STATION, 10);
        buildingConstructionCost.put(BuildingType.HOSPITAL, 10);
        buildingConstructionCost.put(BuildingType.SCHOOL, 10);
        buildingConstructionCost.put(BuildingType.HOUSE, 5);
        buildingConstructionCost.put(BuildingType.MAYOR, 10);
        buildingConstructionCost.put(BuildingType.AIRPORT, 12);
        buildingConstructionCost.put(BuildingType.BUS, 10);
        buildingConstructionCost.put(BuildingType.SUBWAY, 10);
        buildingConstructionCost.put(BuildingType.ROAD, 10);

        buildingDestructionCost.put(BuildingType.FACTORY_MANUFACTURING, 10);
        buildingDestructionCost.put(BuildingType.FACTORY_PROCESSING, 10);
        buildingDestructionCost.put(BuildingType.POLICE, 20);
        buildingDestructionCost.put(BuildingType.FIRE_STATION, 10);
        buildingDestructionCost.put(BuildingType.HOSPITAL, 10);
        buildingDestructionCost.put(BuildingType.SCHOOL, 10);
        buildingDestructionCost.put(BuildingType.HOUSE, 5);
        buildingDestructionCost.put(BuildingType.MAYOR, 10);
        buildingDestructionCost.put(BuildingType.AIRPORT, 12);
        buildingDestructionCost.put(BuildingType.BUS, 10);
        buildingDestructionCost.put(BuildingType.SUBWAY, 10);
        buildingDestructionCost.put(BuildingType.ROAD, 10);


    }
}
