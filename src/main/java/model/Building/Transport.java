package main.java.model.Building;

import java.util.ArrayList;

public abstract class Transport extends CompanyBuilding {

    public Transport(int xpos, int ypos) {
        super(xpos, ypos);
    }

    public abstract ArrayList<?> getDestinations();
    
}
