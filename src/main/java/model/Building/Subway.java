package main.java.model.Building;

import java.util.ArrayList;

public class Subway extends CompanyBuilding {

    private ArrayList<Subway> destinations = new ArrayList<>();

    public Subway(int xpos, int ypos) {
        super(xpos, ypos);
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
