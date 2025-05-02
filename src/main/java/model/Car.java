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

    private Color[] colors = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW};
    private int colorIndex = 0;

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
    }

    public void update() {
        Point current = path.get(pathIndex);
        Point next = path.get((pathIndex + 1) % path.size());
        int targetX = next.x * tileSize + tileSize / 2;
        int targetY = next.y * tileSize + tileSize / 2;
        int dx = targetX - pixelX;
        int dy = targetY - pixelY;
        int moveDirX = next.x - current.x;
        int moveDirY = next.y - current.y;
    
        if (dirX != moveDirX || dirY != moveDirY) {
            dirX = moveDirX;
            dirY = moveDirY;
            colorIndex = (colorIndex + 1) % colors.length;
        }
        if (Math.abs(dx) <= speed && Math.abs(dy) <= speed) {
            pixelX = targetX;
            pixelY = targetY;
            pathIndex = (pathIndex + 1) % path.size();
        } else {
            if (dx != 0) pixelX += speed * Integer.signum(dx);
            if (dy != 0) pixelY += speed * Integer.signum(dy);
        }
    }

    public void draw(Graphics2D g2) {
        g2.setColor(colors[colorIndex]);
        g2.fillOval(pixelX - 6, pixelY - 6, 12, 12); 
    }
}
