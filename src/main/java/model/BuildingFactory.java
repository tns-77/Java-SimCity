package main.java.model;

import main.java.model.Building.*;

public class BuildingFactory {

    public static Building createBuilding(BuildingType type, int gridX, int gridY) {
        return switch (type) {
            case FACTORY_CHEMICAL -> new ChimicalFactory(gridX, gridY);
            case FACTORY_ELECTRONICS -> new ElectricalFactory(gridX, gridY);
            case SOCIALHOUSING -> new SocialHousing(gridX, gridY);
            case HOUSEBUILDING -> new HouseBuilding(gridX, gridY);
            case HOUSE -> new House(gridX, gridY);
            case MAYOR -> new Mayor(gridX, gridY);
            case POLICE -> new Police(gridX, gridY);
            case PRISON -> new Prison(gridX, gridY);
            case POST -> new Post(gridX, gridY);
            case HOTEL -> new Hotel(gridX, gridY);
            case LIBRARY -> new Library(gridX, gridY);
            case FIRE_STATION -> new FireStation(gridX, gridY);
            case HOSPITAL -> new Hospital(gridX, gridY);
            case SCHOOL -> new School(gridX, gridY);
            case MALL -> new Mall(gridX, gridY);
            case POWER_PLANT -> new PowerPlant(gridX, gridY);
            case WATER_TOWER -> new WaterTower(gridX, gridY);
            case WINDTURBINE -> new WindTurbine(gridX, gridY);
            case BANK -> new Bank(gridX, gridY);
            case GRAVEYARD -> new Graveyard(gridX, gridY);
            case UNIVERSITY -> new University(gridX, gridY);
            case PREFECTURE -> new Prefecture(gridX, gridY);
            case MUSEUM -> new Museum(gridX, gridY);
            case CINEMA -> new Cinema(gridX, gridY);
            case STADIUM -> new Stadium(gridX, gridY);
            case GARDEN -> new Garden(gridX, gridY);
            case STORE -> new Store(gridX, gridY);
            case RESTAURANT -> new Restaurant(gridX, gridY);
            case PARK -> new Park(gridX, gridY);
            case WATER_TREATMENT -> new WaterTreatment(gridX, gridY);
            case AIRPORT -> new Airport(gridX, gridY);
            case BUSSTATION -> new BusStation(gridX, gridY);
            case ELECTRIC_POLE -> new ElectricPole(gridX, gridY);
            case SUBWAY -> null;
            default -> null;
        };
    }
}