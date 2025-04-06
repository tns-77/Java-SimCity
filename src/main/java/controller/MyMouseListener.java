package main.java.controller;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.List;
import main.java.model.Building.Building;
import main.java.model.Building.House;
import main.java.model.GameConfig;
import main.java.model.GrilleManager;
import main.java.model.ZoneStatistique;
import main.java.view.GameStates;
import main.java.view.Metropolis;

public class MyMouseListener implements MouseListener, MouseMotionListener {

    private Metropolis metropolis;
    private int lastX, lastY;
    private boolean press = false;
    private int mouseX = -1;
    private int mouseY = -1;

    public MyMouseListener(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (GameStates.gameState == GameStates.GAME) {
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
            if (press) {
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
        int tileSize = GrilleManager.TILE_SIZE;
        int worldX = e.getX() + metropolis.getCamera().getX();
        int worldY = e.getY() + metropolis.getCamera().getY();

        if (GameStates.gameState == GameStates.GAME) {
            List<Building> buildings = metropolis.getGrilleManager().getBuildings();

            if (e.getButton() == MouseEvent.BUTTON1) {
                // Gestion du placement de bâtiment
                if (metropolis.getGrilleManager().getSelectedBuilding() != null) {
                    int gridX = worldX / tileSize;
                    int gridY = worldY / tileSize;
                    House b = new House(gridX, gridY);
                    if (metropolis.getGridController().isPlacementValid(b, gridX, gridY)) {
                        metropolis.getGridController().placerBatiment(b, gridX, gridY);
                        metropolis.getGrilleManager().addBuilding(b);
                    }
                    metropolis.getGrilleManager().setSelectedBuilding(null);
                } else {
                    // Gestion sélection de bâtiment existant
                    metropolis.getGrilleManager().mouseClicked(e.getX(), e.getY());
                    
                    boolean buildingSelected = false;
                    for (Building b : buildings) {
                        int bx = b.getXpos() * tileSize;
                        int by = b.getYpos() * tileSize;
                        if (worldX >= bx && worldX < bx + tileSize && worldY >= by && worldY < by + tileSize) {
                            metropolis.getGrilleManager().setSelectedBuilding(null);
                            buildingSelected = true;
                            break;
                        }
                    }

                    if (!buildingSelected) {
                        metropolis.getGrilleManager().setSelectedBuilding(null);
                    }
                }

                // Gestion du bouton "i" des zones
                boolean zoneInfoClicked = false;
                for (ZoneStatistique zone : metropolis.getGrilleManager().getZones()) {
                    int infoX = zone.getX() * tileSize + zone.getWidth() * tileSize - 20;
                    int infoY = zone.getY() * tileSize + 5;
                    if (worldX >= infoX && worldX <= infoX + 15 &&
                        worldY >= infoY && worldY <= infoY + 15) {
                        metropolis.getScreen().setHoveredZone(zone);
                        metropolis.getScreen().setShowZoneInfo(true);
                        zoneInfoClicked = true;
                        break;
                    }
                }

                if (!zoneInfoClicked) {
                    metropolis.getScreen().setShowZoneInfo(false);
                }

            } else if (e.getButton() == MouseEvent.BUTTON2) {
                metropolis.getGrilleManager().showOption(e.getX(), e.getY());
            } else if (e.getButton() == MouseEvent.BUTTON3) {
                // Gestion clic droit - affichage infos bâtiment
                for (Building b : buildings) {
                    if (isInBuilding(worldX, worldY, b)) {
                        metropolis.getScreen().showBuildingInfo(b);
                        return;
                    }
                }
                metropolis.getScreen().hideBuildingInfo();
            }
        } else {
            if (e.getButton() == MouseEvent.BUTTON1) {
                metropolis.getMenu().mouseClicked(e.getX(), e.getY());
            }
        }
    }

    @Override 
    public void mouseMoved(MouseEvent e) {
        if (metropolis.getGrilleManager().getSelectedBuilding() != null) {
            mouseX = e.getX();
            mouseY = e.getY();
        }
    }

    public int getMouseX() {
        return mouseX;
    }

    public int getMouseY() {
        return mouseY;
    }

    private boolean isInBuilding(int x, int y, Building building) {
    int tileSize = GrilleManager.TILE_SIZE;
    int sizeMultiplier = GameConfig.structureSizes.getOrDefault(building.getBuildingType(), 1);
    int buildingSize = sizeMultiplier * tileSize;

    int buildingX = building.getXpos() * tileSize;
    int buildingY = building.getYpos() * tileSize;

    return x >= buildingX &&
           x <= buildingX + buildingSize &&
           y >= buildingY &&
           y <= buildingY + buildingSize;
}


    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
}