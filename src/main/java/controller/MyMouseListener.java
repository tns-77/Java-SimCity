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
    
    // Gestion liste vide/null
    if (buildings == null || buildings.isEmpty()) {
        metropolis.getScreen().hideBuildingInfo();
        return;
    }

    int worldX = e.getX() + metropolis.getCamera().getX();
    int worldY = e.getY() + metropolis.getCamera().getY();

    for (Building b : buildings) {
        if (isInBuilding(worldX, worldY, b)) {
            metropolis.getScreen().showBuildingInfo(b, e.getX(), e.getY());
            return; // Sortie dès le 1er bâtiment trouvé
        }
    }
    
    metropolis.getScreen().hideBuildingInfo();
}

private boolean isInBuilding(int x, int y, Building building) {
    return x >= building.getXpos() * GrilleManager.TILE_SIZE &&
           x <= (building.getXpos() + building.getWidth()) * GrilleManager.TILE_SIZE&&
           y >= building.getYpos() *GrilleManager.TILE_SIZE &&
           y <= (building.getYpos() + building.getHeight()) * GrilleManager.TILE_SIZE;
}


    @Override public void mouseEntered(MouseEvent e) {

    }
    @Override public void mouseExited(MouseEvent e) {

    }
}
