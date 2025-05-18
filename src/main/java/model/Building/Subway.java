package main.java.model.Building;

import java.util.ArrayList;

import main.java.model.BuildingType;
import main.java.model.Citizen;

public class Subway extends Transport {

    private ArrayList<Subway> destinations = new ArrayList<>();

    public Subway(int xpos, int ypos) {
        super(xpos, ypos);
        setBuildingType(BuildingType.SUBWAY);
    }

    public Subway(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

    public ArrayList<Subway> getDestinations() {
        return destinations;
    }

    public void addDestination(Subway a) {
        destinations.add(a);
    }

    public void removeDestination(Subway a) {
        destinations.remove(a);
    }
    
}
