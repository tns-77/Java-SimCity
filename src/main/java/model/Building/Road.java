package main.java.model.Building;

import main.java.model.BuildingType;

public class Road extends Building {

    public static final int UP = 1;
    public static final int RIGHT = 10;
    public static final int DOWN = 100;
    public static final int LEFT = 1000;

    private int direction;

    public Road (int x, int y) {
        super(x, y, BuildingType.ROAD);
        setCostBuilding(10);
        setCostMaintainingBuilding(5);
    }

    @Override
    public void levelUp() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'levelUp'");
    }

    public int getDirection() {
        return direction;
    }

    public void addDirection(int direction) {
        this.direction += direction;
    }

    public void removeDirection(int direction) {
        this.direction -= direction;
    }
    
}