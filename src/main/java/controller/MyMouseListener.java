package main.java.controller;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.List;
import main.java.model.Building.Building;
import main.java.model.GrilleManager;
import main.java.view.GameStates;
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
        if (GameStates.gameState == GameStates.GAME) {  
                // comportement normal : clic bâtiment, drag, etc.
                lastX = e.getX();
                lastY = e.getY();
                press = true;
            
        }
    }
    


    @Override
    public void mouseReleased(MouseEvent e) {
        if (GameStates.gameState == GameStates.GAME) {
            press = false;
        }
    }

    @Override
public void mouseDragged(MouseEvent e) {
    if (GameStates.gameState == GameStates.GAME) {
        if (press) { // Ne pas déplacer la caméra si on sélectionne une zone
            int currentX = e.getX();
            int currentY = e.getY();
            int dx = currentX - lastX;
            int dy = currentY - lastY;

            metropolis.getCamera().move(-dx, -dy);
            lastX = currentX;
            lastY = currentY;
        }
    }
}


@Override
public void mouseClicked(MouseEvent e) {
    if (GameStates.gameState == GameStates.GAME) {

        int worldX = e.getX() + metropolis.getCamera().getX();
        int worldY = e.getY() + metropolis.getCamera().getY();

        if (e.getButton() == MouseEvent.BUTTON1) {
            metropolis.getGrilleManager().mouseClicked(e.getX(), e.getY());
            List<Building> buildings = metropolis.getGrilleManager().getBuildings();
            for (Building b : buildings) {
                int bx = b.getXpos() * GrilleManager.TILE_SIZE;
                int by = b.getYpos() * GrilleManager.TILE_SIZE;
                int size = GrilleManager.TILE_SIZE;

                if (worldX >= bx && worldX < bx + size && worldY >= by && worldY < by + size) {
                    metropolis.getGrilleManager().setSelectedBuilding(b);
                    return;
                }
            }
            metropolis.getGrilleManager().setSelectedBuilding(null);
        }

        else if (e.getButton() == MouseEvent.BUTTON3) {
            List<Building> buildings = metropolis.getGrilleManager().getBuildings();
            for (Building b : buildings) {
                if (isInBuilding(worldX, worldY, b)) {
                    metropolis.getScreen().showBuildingInfo(b);
                    return;
                }
            }
            metropolis.getScreen().hideBuildingInfo();
        }

    } else if (e.getButton() == MouseEvent.BUTTON1) {
        metropolis.getMenu().mouseClicked(e.getX(), e.getY());
    }
}




    private boolean isInBuilding(int x, int y, Building building) {
        int buildingX = building.getXpos() * GrilleManager.TILE_SIZE;
        int buildingY = building.getYpos() * GrilleManager.TILE_SIZE;
        
        return x >= buildingX - 50 && 
               x <= buildingX + 50 && 
               y >= buildingY - 50 && 
               y <= buildingY + 50;
    }

    

    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void mouseMoved(MouseEvent e) {} // Désactivé : plus d'affichage au survol
}
