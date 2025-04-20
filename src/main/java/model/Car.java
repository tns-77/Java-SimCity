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

    public Car(int x , int y , Metropolis metropolis){
        this.metropolis = metropolis ; 
        this.x = x ;
        this.y = y ;
        tileSize = metropolis.getGrilleManager().TILE_SIZE ;
        this.speed = 4 ;
    }

    public void draw(Graphics2D g2)
    {
        g2.drawImage(currentDirection.getImage(),x,y,tileSize/2,tileSize/2,null);
    }
    public void update()
    {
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
    }
    

}
