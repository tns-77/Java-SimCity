package main.java.model.Building;

import java.util.ArrayList;
import main.java.model.BuildingType;

public class Airport extends Transport {

    private ArrayList<Airport> destinations = new ArrayList<>();

    public Airport(int xpos, int ypos) {
        super(xpos, ypos);
        setCostBuilding(100000);            
        setCostMaintainingBuilding(5000);
        setPolution(30);
        setRevenue(824235.0);
        setBuildingType(BuildingType.AIRPORT);
    }

    public ArrayList<Airport> getDestinations() {
        return destinations;
    }

    public void addDestination(Airport a) {
        destinations.add(a);
    }

    public void removeDestination(Airport a) {
        destinations.remove(a);
    }
    
}
