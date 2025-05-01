package main.java.model.Building;

import java.util.ArrayList;

import main.java.model.BuildingType;

public class Bus extends Transport {

    private ArrayList<Bus> destinations = new ArrayList<>();

    public Bus(int xpos, int ypos) {
        super(xpos, ypos);
        setBuildingType(BuildingType.BUS);
    }

    public ArrayList<Bus> getDestinations() {
        return destinations;
    }

    public void addDestination(Bus a) {
        destinations.add(a);
    }

    public void removeDestination(Bus a) {
        destinations.remove(a);
    }
    
}
