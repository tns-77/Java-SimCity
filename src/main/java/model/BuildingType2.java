package main.java.model;
import main.java.model.Building.*;

/**
 * Nouvelle énumération simplifiée BuildingType2.
 * Cette version associe à chaque type de bâtiment une instance créée
 * avec les paramètres (0,0) conformément aux usages de tileCost.
 */
public enum BuildingType2 {

    FACTORY_CHEMICAL(new ChimicalFactory(0, 0)),
    FACTORY_ELECTRONICS(new ElectricalFactory(0, 0)),
    SOCIALHOUSING(new SocialHousing(0, 0)),
    HOUSEBUILDING(new HouseBuilding(0, 0)),
    HOUSE(new House(0, 0)),
    MAYOR(new Mayor(0, 0)),
    POLICE(new Police(0, 0)),
    PRISON(new Prison(0, 0)),
    POST(new Post(0, 0)),
    LIBRARY(new Library(0, 0)),
    FIRE_STATION(new FireStation(0, 0)),
    HOSPITAL(new Hospital(0, 0)),
    SCHOOL(new School(0, 0)),
    MALL(new Mall(0, 0)),
    STORE(new Store(0, 0)),
    RESTAURANT(new Restaurant(0, 0)),
    HOTEL(new Hotel(0, 0)),
    CINEMA(new Cinema(0, 0)),
    MUSEUM(new Museum(0, 0)),
    STADIUM(new Stadium(0, 0)),
    POWER_PLANT(new PowerPlant(0, 0)),
    WATER_TOWER(new WaterTower(0, 0)),
    WINDTURBINE(new WindTurbine(0, 0)),
    WATER_TREATMENT(new WaterTreatment(0, 0)),
    PARK(new Park(0, 0)),
    GARDEN(new Garden(0, 0)),
    GRAVEYARD(new Graveyard(0, 0)),
    UNIVERSITY(new University(0, 0)),
    PREFECTURE(new Prefecture(0, 0)),
    BANK(new Bank(0, 0)),
    BUSSTATION(new BusStation(0, 0)),
    AIRPORT(new Airport(0, 0)),
    ELECTRIC_POLE(new ElectricPole(0, 0));


    /**
     * Instance précréée associée à ce type, initialisée avec les coordonnées (0,0).
     */
    private final Building instance;

    /**
     * Constructeur privé de l’énumération.
     * @param instance une instance du bâtiment créé avec (0,0)
     */
    BuildingType2(Building instance) {
        this.instance = instance;
    }

    /**
     * Retourne l’instance associée à ce type.
     * Note : toujours la même instance partagée.
     * @return instance du bâtiment
     */
    public Building getInstance() {
        return instance;
    }
}
