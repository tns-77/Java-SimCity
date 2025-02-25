package main.java.model;

import java.util.HashMap;
import java.util.Map;

    public class GameConfig 
    {

    private final Map<CaseType, Integer> structureSizes;
    private final Map<CaseType, Integer> tileCost;

    public GameConfig() 
    {
        structureSizes = new HashMap<>();
        tileCost = new HashMap<>();

        structureSizes.put(CaseType.ROAD, 1); // Routes = 1x1
        structureSizes.put(CaseType.RESIDENTIAL, 3); // appartements = 3x3
        structureSizes.put(CaseType.INDUSTRIAL, 4); // Usines = 4x4
        structureSizes.put(CaseType.COMMERCIAL, 3); // Commerces = 3x3
        structureSizes.put(CaseType.POLICE_STATION, 3); // Poste de police = 3x3
        structureSizes.put(CaseType.FIRE_STATION, 3); // Caserne de pompiers = 3x3
        structureSizes.put(CaseType.HOSPITAL, 5); // Hôpital = 5x5
        structureSizes.put(CaseType.SCHOOL, 2); // École = 2x2
        structureSizes.put(CaseType.POWER_PLANT, 2); // Centrale électrique = 2x2
        structureSizes.put(CaseType.WATER_TOWER, 2); // Château d'eau = 2x2

        // Initialisation des coûts
        tileCost.put(CaseType.ROAD, 0); // Routes gratuites
        tileCost.put(CaseType.RESIDENTIAL, 150);
        tileCost.put(CaseType.COMMERCIAL, 300);
        tileCost.put(CaseType.INDUSTRIAL, 500);
        tileCost.put(CaseType.POLICE_STATION, 400);
        tileCost.put(CaseType.FIRE_STATION, 400);
        tileCost.put(CaseType.HOSPITAL, 1000);
        tileCost.put(CaseType.SCHOOL, 600);
        tileCost.put(CaseType.POWER_PLANT, 1200);
        tileCost.put(CaseType.WATER_TOWER, 350);

    }
}
