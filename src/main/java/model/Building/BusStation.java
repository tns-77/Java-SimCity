package main.java.model.Building;

import java.util.ArrayList;
import main.java.model.BuildingType;

public class BusStation extends Transport {

    private ArrayList<BusStation> destinations = new ArrayList<>();

    public BusStation(int xpos, int ypos) {
        super(xpos, ypos);
        setCostBuilding(10000);            
        setCostMaintainingBuilding(5000);
        setBuildingType(BuildingType.BUSSTATION);
    }

    public ArrayList<BusStation> getDestinations() {
        return destinations;
    }

    public void addDestination(BusStation a) {
        destinations.add(a);
    }

    public void removeDestination(BusStation a) {
        destinations.remove(a);
    }
    
}
