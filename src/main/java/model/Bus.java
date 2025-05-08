package main.java.model;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

import main.java.model.Building.BusStation;

public class Bus extends Vehicle {

    private ArrayList<BusStation> destinations = new ArrayList<>();

    public Bus(List<Point> path) {
        super(path);
    }

    protected VehicleDirection getDirectionFromVector(int dx, int dy) {
        if (dx == 1) return VehicleDirection.BUS_RIGHT;
        if (dx == -1) return VehicleDirection.BUS_LEFT;
        if (dy == 1) return VehicleDirection.BUS_DOWN;
        if (dy == -1) return VehicleDirection.BUS_UP;
        return VehicleDirection.BUS_UP;
    }

    public ArrayList<BusStation> getDestinations() {
        return destinations;
    }

    public void addDestinations(BusStation destination) {
        destinations.add(destination);
    }
    
}
