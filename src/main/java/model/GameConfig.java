package main.java.model;

import java.util.HashMap;
import java.util.Map;


public class GameConfig {


    public static final Map<BuildingType, Integer> structureSizes = new HashMap<>();

    public static final Map<BuildingType, Integer> tileCost = new HashMap<>();

    public static final Map<BuildingType , Integer> buildingConstructionTime = new HashMap<>();

    public static final Map<BuildingType , Integer> buildingDestructionTime = new HashMap<>();


    // Initialisation des tailles et coûts des bâtiments
    static {
        // Définition des tailles des bâtiments en nombre de cases
        structureSizes.put(BuildingType.HOUSE, 2); // Maison = 2x2
        structureSizes.put(BuildingType.FACTORY_CHEMICAL, 3); // Usine chimique = 3x3
        structureSizes.put(BuildingType.POLICE, 3); // Poste de police = 3x3
        structureSizes.put(BuildingType.HOSPITAL, 5); // Hôpital = 5x5
        structureSizes.put(BuildingType.SCHOOL, 2); // École = 2x2
        structureSizes.put(BuildingType.POST, 2); // Bureau de poste = 2x2
        structureSizes.put(BuildingType.FIRE_STATION, 3); // Caserne de pompiers = 3x3
        structureSizes.put(BuildingType.AIRPORT,7);
        structureSizes.put(BuildingType.WATER_TREATMENT, 2);
        structureSizes.put(BuildingType.BUS, 1);
        structureSizes.put(BuildingType.SUBWAY, 1);
        structureSizes.put(BuildingType.ROAD, 1);
        structureSizes.put(BuildingType.WATER_TREATMENT, 2);
        structureSizes.put(BuildingType.FACTORY_ELECTRONICS, 3);
        structureSizes.put(BuildingType.SOCIALHOUSING, 2);
        structureSizes.put(BuildingType.HOUSEBUILDING, 2);
        structureSizes.put(BuildingType.MAYOR, 2);
        structureSizes.put(BuildingType.PRISON, 3);
        structureSizes.put(BuildingType.LIBRARY, 2);
        structureSizes.put(BuildingType.POWER_PLANT, 2);
        structureSizes.put(BuildingType.WATER_TOWER, 2);
        structureSizes.put(BuildingType.WINDTURBINE, 2);
        structureSizes.put(BuildingType.BANK, 2);
        structureSizes.put(BuildingType.GRAVEYARD, 2);
        structureSizes.put(BuildingType.UNIVERSITY, 2);
        structureSizes.put(BuildingType.PREFECTURE, 2);
        structureSizes.put(BuildingType.CINEMA, 2);
        structureSizes.put(BuildingType.STADIUM, 2);
        structureSizes.put(BuildingType.GARDEN, 2);
        structureSizes.put(BuildingType.STORE, 2);
        structureSizes.put(BuildingType.RESTAURANT, 2);
        structureSizes.put(BuildingType.HOTEL, 2);
        structureSizes.put(BuildingType.PARK, 2);
        structureSizes.put(BuildingType.MALL, 2);




        // Définition des coûts de construction des bâtiments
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

        buildingConstructionTime.put(BuildingType.POLICE, 20);
        buildingConstructionTime.put(BuildingType.FIRE_STATION, 10);
        buildingConstructionTime.put(BuildingType.HOSPITAL, 10);
        buildingConstructionTime.put(BuildingType.SCHOOL, 10);
        buildingConstructionTime.put(BuildingType.HOUSE, 5);
        buildingConstructionTime.put(BuildingType.MAYOR, 10);
        buildingConstructionTime.put(BuildingType.AIRPORT, 12);
        buildingConstructionTime.put(BuildingType.BUS, 10);
        buildingConstructionTime.put(BuildingType.SUBWAY, 10);
        buildingConstructionTime.put(BuildingType.ROAD, 10);
        buildingDestructionTime.put(BuildingType.POLICE, 20);
        buildingDestructionTime.put(BuildingType.FIRE_STATION, 10);
        buildingDestructionTime.put(BuildingType.HOSPITAL, 10);
        buildingDestructionTime.put(BuildingType.SCHOOL, 10);
        buildingDestructionTime.put(BuildingType.HOUSE, 5);
        buildingDestructionTime.put(BuildingType.MAYOR, 10);
        buildingDestructionTime.put(BuildingType.AIRPORT, 12);
        buildingDestructionTime.put(BuildingType.BUS, 10);
        buildingDestructionTime.put(BuildingType.SUBWAY, 10);
        buildingDestructionTime.put(BuildingType.ROAD, 10);


    }
}
