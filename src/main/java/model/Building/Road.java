package main.java.model.Building;

import java.awt.Image;
import java.util.ArrayList;
import java.util.List;
import javax.swing.ImageIcon;
import main.java.model.BuildingType;
import main.java.model.Citizen;
import main.java.view.Metropolis;


public class Road extends Building {

    public static final int UP = 1;
    public static final int RIGHT = 10;
    public static final int DOWN = 100;
    public static final int LEFT = 1000;

    private static final Image[] ROAD = initArrayImage();

    private int direction;

    private Image image = initImage(0);

    public Road (int x, int y) {
        super(x, y, BuildingType.ROAD);
        setCostBuilding(10);
        setCostMaintainingBuilding(5);
        setBuildingType(BuildingType.ROAD);

    }

    public Road(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
    }

    private static Image[] initArrayImage() {
        Image[] road = new Image[16];
        for (int i = 0; i < road.length; i++) {
            road[i] = initImage(i);
        }
        return road;
    }

    private static Image initImage(int i) {
        String pathString = Metropolis.findValidPath("asset/V1/ROAD_" + i + ".png");
        if (pathString != null){
            ImageIcon imageIcon = new ImageIcon(pathString);
            return imageIcon.getImage();
        }
        return null ;
    }

    private void updateImage() {
        int c = 0;
        int powerTwo = 1;
        int directionTmp = this.direction;
        while (directionTmp != 0) {
            c += (directionTmp % 10) * powerTwo;
            powerTwo *= 2;
            directionTmp /= 10;
        }
        image = c < 16 ? ROAD[c] : ROAD[0];
    }

    public Image getImage() {
        return image;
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
        updateImage();
    }

    public void removeDirection(int direction) {
        this.direction -= direction;
        updateImage();
    }

    public void setBuildingType(BuildingType buildingType) {
        this.buildingType = buildingType;
    }

        @Override
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(); 
    }
}