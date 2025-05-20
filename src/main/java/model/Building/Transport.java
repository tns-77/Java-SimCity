package main.java.model.Building;

import java.util.ArrayList;

import main.java.model.Citizen;

public abstract class Transport extends CompanyBuilding {

    public Transport(int xpos, int ypos) {
        super(xpos, ypos);
    }

    protected Transport(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

    public abstract ArrayList<?> getDestinations();
    
}
