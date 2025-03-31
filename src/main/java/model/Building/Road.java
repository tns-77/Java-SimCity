package main.java.model.Building;

import main.java.model.BuildingType;

public class Road extends Building {

    private int direction;

    public Road (int x, int y) {
        super(x, y, BuildingType.ROAD);
    }

    @Override
    public void levelUp() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'levelUp'");
    }

    public int getDirection() {
        return direction;
    }
    
}