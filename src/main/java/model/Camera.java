package main.java.model;

import main.java.view.Metropolis;

public class Camera {

    public static final int RANGE = 600;

    private int x;
    private int y;
    private double zoomFactor;

    public Camera(int x, int y) {
        this.x = x;
        this.y = y;
        this.zoomFactor = 1.0; 
    }

    public int getX() { 
        return x; 
    }

    public int getY() { 
        return y; 
    }

    public void setX(int x) { 
        this.x = x; 
    }

    public void setY(int y) { 
        this.y = y; 
    }

    public double getZoomFactor() {
        return zoomFactor;
    }

    public void setZoomFactor(double zoomFactor) {
        this.zoomFactor = zoomFactor;
    }

    // Fonction pour zoomer
    public void zoomIn() {
        if (zoomFactor < 5.0) { 
            zoomFactor += 0.5;
        }
    }

    public void zoomOut() {
        if (zoomFactor > 0.5) { // Limiter le zoom arrière
            zoomFactor -= 0.5;
        }
    }

    public void move(int dx, int dy) {
        x = Math.min((GrilleManager.WORLD_WIDTH / GrilleManager.TILE_SIZE) * GrilleManager.TILE_SIZE - Metropolis.WIDTH + 200 + RANGE, Math.max(x + dx, -RANGE));
        y = Math.min((GrilleManager.WORLD_HEIGHT / GrilleManager.TILE_SIZE) * GrilleManager.TILE_SIZE - Metropolis.HEIGHT + RANGE, Math.max(y + dy, -RANGE));
    }
}
