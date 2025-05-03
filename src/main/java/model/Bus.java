package main.java.model;

import java.awt.Point;
import java.util.List;

public class Bus extends Vehicule {

    public Bus(List<Point> path) {
        super(path);
    }

    protected VehiculeDirection getDirectionFromVector(int dx, int dy) {
        if (dx == 1) return VehiculeDirection.BUS_RIGHT;
        if (dx == -1) return VehiculeDirection.BUS_LEFT;
        if (dy == 1) return VehiculeDirection.BUS_DOWN;
        if (dy == -1) return VehiculeDirection.BUS_UP;
        return VehiculeDirection.BUS_UP;
    }
    
}
