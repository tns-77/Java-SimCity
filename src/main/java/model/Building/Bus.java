package main.java.model.Building;

import java.util.ArrayList;

public class Bus extends CompanyBuilding {

    private ArrayList<Bus> destinations = new ArrayList<>();

    public Bus(int xpos, int ypos) {
        super(xpos, ypos);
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
