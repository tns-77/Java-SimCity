package main.java.model;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.util.List;

public class Car extends Vehicle {

    public Car(List<Point> path) {
        super(path);
    }
    
    protected VehicleDirection getDirectionFromVector(int dx, int dy) {
        if (dx == 1) return VehicleDirection.CAR_RIGHT;
        if (dx == -1) return VehicleDirection.CAR_LEFT;
        if (dy == 1) return VehicleDirection.CAR_DOWN;
        if (dy == -1) return VehicleDirection.CAR_UP;
        return VehicleDirection.CAR_UP;
    }
}

 