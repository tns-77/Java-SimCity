package main.java.model.Building;

import java.util.ArrayList;

public class Airport extends Transport {

    private ArrayList<Airport> destinations = new ArrayList<>();

    public Airport(int xpos, int ypos) {
        super(xpos, ypos);
        setRevenue(824235.0);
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
