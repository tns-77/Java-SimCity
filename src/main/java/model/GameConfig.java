package main.java.model;

import java.util.HashMap;
import java.util.Map;
import main.java.model.Building.Bank;
import main.java.model.Building.ChimicalFactory;
import main.java.model.Building.Cinema;
import main.java.model.Building.ElectricPole;
import main.java.model.Building.ElectricalFactory;
import main.java.model.Building.FireStation;
import main.java.model.Building.Garden;
import main.java.model.Building.Graveyard;
import main.java.model.Building.Hospital;
import main.java.model.Building.Hotel;
import main.java.model.Building.House;
import main.java.model.Building.HouseBuilding;
import main.java.model.Building.Library;
import main.java.model.Building.Mall;
import main.java.model.Building.Mayor;
import main.java.model.Building.Park;
import main.java.model.Building.Police;
import main.java.model.Building.Post;
import main.java.model.Building.PowerPlant;
import main.java.model.Building.Prefecture;
import main.java.model.Building.Prison;
import main.java.model.Building.Restaurant;
import main.java.model.Building.School;
import main.java.model.Building.SocialHousing;
import main.java.model.Building.Stadium;
import main.java.model.Building.Store;
import main.java.model.Building.University;
import main.java.model.Building.WaterTower;
import main.java.model.Building.WaterTreatment;
import main.java.model.Building.WindTurbine;

/**
 * GameConfig centralise toutes les configurations statiques liées aux bâtiments
 * du jeu Metropolis. Elle définit :
 * <ul>
 *   <li>Les dimensions des bâtiments en nombre de cases (structureSizes).</li>
 *   <li>Les coûts de construction de chaque bâtiment (tileCost).</li>
 *   <li>Les temps de construction des bâtiments en tours (buildingConstructionTime).</li>
 *   <li>Les temps de destruction des bâtiments en tours (buildingDestructionTime).</li>
 * </ul>
 * <p>
 * Ces données sont initialisées une seule fois dans le bloc static,
 * garantissant ainsi une configuration cohérente pour toute la partie.
 * </p>
 */
public class GameConfig {

    /**
     * Taille de chaque bâtiment en cases (largeur = hauteur).
     * La clé est le type de bâtiment et la valeur est le nombre de cases.
     */
    public static final Map<BuildingType, Integer> structureSizes = new HashMap<>();
/**
     * Coût de construction de chaque bâtiment en unités monétaires.
     * La clé est le type de bâtiment et la valeur est le coût.
     */
    public static final Map<BuildingType, Integer> tileCost = new HashMap<>();

    /**
     * Temps de construction de chaque bâtiment en tours de jeu.
     * La clé est le type de bâtiment et la valeur est le nombre de tours.
     */
    public static final Map<BuildingType, Integer> buildingConstructionTime = new HashMap<>();

    /**
     * Temps de destruction de chaque bâtiment en tours de jeu.
     * La clé est le type de bâtiment et la valeur est le nombre de tours.
     */
    public static final Map<BuildingType, Integer> buildingDestructionTime = new HashMap<>();

    static {
        // --- Initialisation des tailles des bâtiments ---
        structureSizes.put(BuildingType.HOUSE, 2); // Maison = 2x2
        structureSizes.put(BuildingType.FACTORY_CHEMICAL, 3); // Usine chimique = 3x3
        structureSizes.put(BuildingType.POLICE, 3); // Poste de police = 3x3
        structureSizes.put(BuildingType.HOSPITAL, 5); // Hôpital = 5x5
        structureSizes.put(BuildingType.SCHOOL, 2); // École = 2x2
        structureSizes.put(BuildingType.POST, 2); // Bureau de poste = 2x2
        structureSizes.put(BuildingType.FIRE_STATION, 3); // Caserne de pompiers = 3x3
        structureSizes.put(BuildingType.AIRPORT,7);
        structureSizes.put(BuildingType.WATER_TREATMENT, 2);
        structureSizes.put(BuildingType.BUSSTATION, 1);
        structureSizes.put(BuildingType.SUBWAY, 1);
        structureSizes.put(BuildingType.ROAD, 1);
        structureSizes.put(BuildingType.ELECTRIC_POLE, 1);

        structureSizes.put(BuildingType.WATER_TREATMENT, 3);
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
        structureSizes.put(BuildingType.MUSEUM, 2);



        // --- Initialisation des coûts de construction ---
        tileCost.put(BuildingType.HOUSE,              new House(0, 0).getCostBuilding());
        tileCost.put(BuildingType.FACTORY_CHEMICAL,   new ChimicalFactory(0, 0).getCostBuilding());
        tileCost.put(BuildingType.ELECTRIC_POLE,             new ElectricPole(0,0).getCostBuilding());

        tileCost.put(BuildingType.POLICE,             new Police(0, 0).getCostBuilding());
        tileCost.put(BuildingType.HOSPITAL,           new Hospital(0, 0).getCostBuilding());
        tileCost.put(BuildingType.SCHOOL,             new School(0, 0).getCostBuilding());
        tileCost.put(BuildingType.POST,               new Post(0, 0).getCostBuilding());
        tileCost.put(BuildingType.FIRE_STATION,       new FireStation(0, 0).getCostBuilding());
        tileCost.put(BuildingType.AIRPORT,            10);
        tileCost.put(BuildingType.WATER_TREATMENT,    new WaterTreatment(0, 0).getCostBuilding());
        tileCost.put(BuildingType.BUSSTATION,                10);
        tileCost.put(BuildingType.SUBWAY,             10);
        tileCost.put(BuildingType.ROAD,               10);
        tileCost.put(BuildingType.FACTORY_ELECTRONICS,new ElectricalFactory(0, 0).getCostBuilding());
        tileCost.put(BuildingType.SOCIALHOUSING,      new SocialHousing(0, 0).getCostBuilding());
        tileCost.put(BuildingType.HOUSEBUILDING,      new HouseBuilding(0, 0).getCostBuilding());
        tileCost.put(BuildingType.MAYOR,              new Mayor(0, 0).getCostBuilding());
        tileCost.put(BuildingType.PRISON,             new Prison(0, 0).getCostBuilding());
        tileCost.put(BuildingType.LIBRARY,            new Library(0, 0).getCostBuilding());
        tileCost.put(BuildingType.POWER_PLANT,        new PowerPlant(0, 0).getCostBuilding());
        tileCost.put(BuildingType.WATER_TOWER,        new WaterTower(0, 0).getCostBuilding());
        tileCost.put(BuildingType.WINDTURBINE,        new WindTurbine(0, 0).getCostBuilding());
        tileCost.put(BuildingType.BANK,               new Bank(0, 0).getCostBuilding());
        tileCost.put(BuildingType.GRAVEYARD,          new Graveyard(0, 0).getCostBuilding());
        tileCost.put(BuildingType.UNIVERSITY,         new University(0, 0).getCostBuilding());
        tileCost.put(BuildingType.PREFECTURE,         new Prefecture(0, 0).getCostBuilding());
        tileCost.put(BuildingType.CINEMA,             new Cinema(0, 0).getCostBuilding());
        tileCost.put(BuildingType.STADIUM,            new Stadium(0, 0).getCostBuilding());
        tileCost.put(BuildingType.GARDEN,             new Garden(0, 0).getCostBuilding());
        tileCost.put(BuildingType.STORE,              new Store(0, 0).getCostBuilding());
        tileCost.put(BuildingType.RESTAURANT,         new Restaurant(0, 0).getCostBuilding());
        tileCost.put(BuildingType.HOTEL,              new Hotel(0, 0).getCostBuilding());
        tileCost.put(BuildingType.PARK,               new Park(0, 0).getCostBuilding());
        tileCost.put(BuildingType.MALL,               new Mall(0, 0).getCostBuilding());

         // --- Initialisation des temps de construction en tours ---
        buildingConstructionTime.put(BuildingType.POLICE, 20);
        buildingConstructionTime.put(BuildingType.FIRE_STATION, 10);
        buildingConstructionTime.put(BuildingType.HOSPITAL, 10);
        buildingConstructionTime.put(BuildingType.SCHOOL, 10);
        buildingConstructionTime.put(BuildingType.HOUSE, 5);
        buildingConstructionTime.put(BuildingType.MAYOR, 10);
        buildingConstructionTime.put(BuildingType.AIRPORT, 12);
        buildingConstructionTime.put(BuildingType.BUSSTATION, 10);
        buildingConstructionTime.put(BuildingType.SUBWAY, 10);
        buildingConstructionTime.put(BuildingType.ROAD, 10);
        buildingDestructionTime.put(BuildingType.POLICE, 20);
        buildingDestructionTime.put(BuildingType.FIRE_STATION, 10);
        buildingDestructionTime.put(BuildingType.HOSPITAL, 10);
        buildingDestructionTime.put(BuildingType.SCHOOL, 10);
        buildingDestructionTime.put(BuildingType.HOUSE, 5);
        buildingDestructionTime.put(BuildingType.MAYOR, 10);
        buildingDestructionTime.put(BuildingType.AIRPORT, 12);
        buildingDestructionTime.put(BuildingType.BUSSTATION, 10);
        buildingDestructionTime.put(BuildingType.SUBWAY, 10);
        buildingDestructionTime.put(BuildingType.ROAD, 10);


    }
}
