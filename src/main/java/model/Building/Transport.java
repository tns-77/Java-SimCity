package main.java.model.Building;

import java.util.ArrayList;

public abstract class Transport extends CompanyBuilding {

    public Transport(int xpos, int ypos) {
        super(xpos, ypos);
    }

    protected Transport(String[] parts) {
        super(parts);
    }

    public abstract ArrayList<?> getDestinations();
    
}
