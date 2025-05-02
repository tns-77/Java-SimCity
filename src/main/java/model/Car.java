package main.java.model;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.util.List;

public class Car {
    private List<Point> path;
    private int pathIndex = 0;
    private int pixelX, pixelY;
    private int speed = 2;
    private int tileSize = 30;
    private Color currentColor;
    private int dirX = 0;
    private int dirY = 0;

    public Car(List<Point> path) {
        this.path = path;
        Point start = path.get(0);
        this.pixelX = start.x * tileSize + tileSize / 2;
        this.pixelY = start.y * tileSize + tileSize / 2;
        Point next = path.get(1);
        this.dirX = next.x - start.x;
        this.dirY = next.y - start.y;
        this.currentColor = getColorFromDirection(dirX, dirY);
    }

    public void update() {
        Point current = path.get(pathIndex);
        Point next = path.get((pathIndex + 1) % path.size());
        int targetX = next.x * tileSize + tileSize / 2;
        int targetY = next.y * tileSize + tileSize / 2;
        int dx = targetX - pixelX;
        int dy = targetY - pixelY;
        if (Math.abs(dx) <= speed && Math.abs(dy) <= speed) {
            pixelX = targetX;
            pixelY = targetY;
            pathIndex = (pathIndex + 1) % path.size();
            Point nextNext = path.get((pathIndex + 1) % path.size());
            int newDirX = nextNext.x - next.x;
            int newDirY = nextNext.y - next.y;
            if (newDirX != dirX || newDirY != dirY) {
                dirX = newDirX;
                dirY = newDirY;
                currentColor = getColorFromDirection(dirX, dirY);
            }
        } else {
            if (dx > 0){
                pixelX += speed;
            }
            else if(dx < 0){
                pixelX -= speed;
            }
            if (dy > 0){
                pixelY += speed;
            }
            else if (dy < 0) {
                pixelY -= speed;
            }
        }
    }

    private Color getColorFromDirection(int dx, int dy) {
        if (dx == 1) return Color.GREEN;      //droite
        if (dx == -1) return Color.RED;       //gauche
        if (dy == 1) return Color.YELLOW;     //bas
        if (dy == -1) return Color.BLUE;      //haut
        return Color.WHITE;                   
    }

    public void draw(Graphics2D g2) {
        g2.setColor(currentColor);
        g2.fillOval(pixelX - 6, pixelY - 6, 12, 12);
    }
}

