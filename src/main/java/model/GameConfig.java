package main.java.model;

import java.util.HashMap;
import java.util.Map;

/**
 * La classe GameConfig définit la configuration des bâtiments dans le jeu,
 * notamment leurs tailles et leurs coûts de construction.
 */
public class GameConfig {

    /**
     * Un dictionnaire associant chaque type de bâtiment à sa taille en nombre
     * de cases.
     */
    public static final Map<BuildingType, Integer> structureSizes = new HashMap<>();

    /**
     * Un dictionnaire associant chaque type de bâtiment à son coût de
     * construction.
     */
    public static final Map<BuildingType, Integer> tileCost = new HashMap<>();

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
    }
}
