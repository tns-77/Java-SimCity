package main.java.controller;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.List;
import main.java.model.Building.Building;
import main.java.model.GrilleManager;
import main.java.view.Metropolis;

public class MyMouseListener implements MouseListener, MouseMotionListener {

    private Metropolis metropolis;
    private int lastX, lastY;
    private boolean press = false;

    public MyMouseListener(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // On commence le drag, on mémorise la position initiale
        lastX = e.getX();
        lastY = e.getY();
        press = true;
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        press = false;
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (press) {
            int currentX = e.getX();
            int currentY = e.getY();
            int dx = currentX - lastX;
            int dy = currentY - lastY;
            // on déplace la camera dans le sens opposé
            metropolis.getCamera().move(-dx, -dy);
            lastX = currentX;
            lastY = currentY;
        }
    }

    @Override public void mouseClicked(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1) {
            metropolis.getGrilleManager().mouseClicked(e.getX(), e.getY());
        }

        if (e.getButton() == MouseEvent.BUTTON3) {
            metropolis.getGrilleManager().getCaseType(e.getX(), e.getY());
        }
    }
    @Override
public void mouseMoved(MouseEvent e) {
    List<Building> buildings = metropolis.getGrilleManager().getBuildings();
    
    if (buildings == null || buildings.isEmpty()) {
        metropolis.getScreen().hideBuildingInfo();
        return;
    }

    int worldX = e.getX() + metropolis.getCamera().getX();
    int worldY = e.getY() + metropolis.getCamera().getY();

    for (Building b : buildings) {
        if (isInBuilding(worldX, worldY, b)) {
            // Vérifie si on suit déjà ce bâtiment pour éviter les recréations inutiles
            if (metropolis.getScreen().getTrackedBuilding() != b) {
                metropolis.getScreen().showBuildingInfo(b);
            }
            return;
        }
    }

    metropolis.getScreen().hideBuildingInfo();
}

    

private boolean isInBuilding(int x, int y, Building building) {
    int buildingX = building.getXpos() * GrilleManager.TILE_SIZE;
    int buildingY = building.getYpos() * GrilleManager.TILE_SIZE;
    
    // Vérifie si (x,y) est dans un carré de 100x100 pixels centré sur le bâtiment
    return x >= buildingX - 50 && 
           x <= buildingX + 50 && 
           y >= buildingY - 50 && 
           y <= buildingY + 50;
}


    @Override public void mouseEntered(MouseEvent e) {

    }
    @Override public void mouseExited(MouseEvent e) {

    }
}
