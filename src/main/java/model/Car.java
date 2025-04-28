package main.java.model;

import java.awt.Graphics2D;
import java.awt.Point;
import java.util.List;

import main.java.view.Metropolis;

public class Car {
    private Metropolis metropolis ;
    private List<Point> roadPath; 
    int x , y ;
    private int speed ;
    private int tileSize ;
    private CarDirection currentDirection ;
    private int directionUpdateCounter = 0;
    private int roadPathIndex;

    public Car(int x , int y , Metropolis metropolis){
        this.metropolis = metropolis ; 
        this.x = x ;
        this.y = y ;
        tileSize = metropolis.getGrilleManager().TILE_SIZE ;
        this.speed = 3 ;
        Point p = new Point(x, y);
        for (Point point : roadPath) {
            if (point == p) {
                break;
            }
            roadPathIndex++;
        }
        updateDirection();
    }

    public void draw(Graphics2D g2)
    {
        g2.drawImage(currentDirection.getImage(),x,y,tileSize/2,tileSize/2,null);
    }
    public void update()
    {
        directionUpdateCounter++;
        switch (currentDirection) {
            case UP:
                y -= speed ;
                break;
            case DOWN :
                y += speed ;
                break ;
            case LEFT :
                x -= speed ;
                break ;
            case RIGHT :
                x += speed ;
                break ;
            default:
                break;
        }

        if (directionUpdateCounter == 10) {
            directionUpdateCounter = 0;
            updateDirection();
        }
    }

    private void updateDirection() {
        roadPathIndex++;
        if (roadPathIndex == roadPath.size()) {
            roadPathIndex = 0;
        }
        Point p2 = roadPath.get(roadPathIndex);
        Point p = new Point(p2.x - x, p2.y - y);
        if (p.x == 1) {
            currentDirection = CarDirection.RIGHT;
        }
        else if (p.x == -1) {
            currentDirection = CarDirection.LEFT;
        }
        else if (p.y == 1) {
            currentDirection = CarDirection.DOWN;
        }
        else {
            currentDirection = CarDirection.UP;
        }
    }
    

}
