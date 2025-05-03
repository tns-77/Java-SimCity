package main.java.model;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.util.List;

public class Car extends Vehicule {

    public Car(List<Point> path) {
        super(path);
    }
    
    protected VehiculeDirection getDirectionFromVector(int dx, int dy) {
        if (dx == 1) return VehiculeDirection.CAR_RIGHT;
        if (dx == -1) return VehiculeDirection.CAR_LEFT;
        if (dy == 1) return VehiculeDirection.CAR_DOWN;
        if (dy == -1) return VehiculeDirection.CAR_UP;
        return VehiculeDirection.CAR_UP;
    }
}

 