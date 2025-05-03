package main.java.model;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Point;
import java.util.List;

public class Car {
    private List<Point> path;
    private int pathIndex = 0;
    private int pixelX, pixelY;
    private int speed = 2;
    private int tileSize = 30;
    private int dirX = 0;
    private int dirY = 0;
    private CarDirection currentDirection;

    public Car(List<Point> path) {
        this.path = path;
        Point start = path.get(0);
        this.pixelX = start.x * tileSize + tileSize / 2;
        this.pixelY = start.y * tileSize + tileSize / 2;
        Point next = path.get(1);
        this.dirX = next.x - start.x;
        this.dirY = next.y - start.y;
        this.currentDirection = getDirectionFromVector(dirX, dirY);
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
                currentDirection = getDirectionFromVector(dirX, dirY);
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

    private CarDirection getDirectionFromVector(int dx, int dy) {
        if (dx == 1) return CarDirection.RIGHT;
        if (dx == -1) return CarDirection.LEFT;
        if (dy == 1) return CarDirection.DOWN;
        if (dy == -1) return CarDirection.UP;
        return CarDirection.UP;
    }

    public void draw(Graphics2D g2) {
        Image original = currentDirection.getImage();
        if (original != null) {
            g2.drawImage(original, pixelX - original.getWidth(null) / 2, pixelY - original.getHeight(null) / 2, null);
        }
    }
}

 