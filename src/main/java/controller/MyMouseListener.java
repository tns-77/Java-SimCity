package main.java.controller;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;


import main.java.model.GrilleManager;
import main.java.model.Building.House;

import main.java.view.GameStates;

import java.util.List;
import main.java.model.Building.Building;
import main.java.model.Building.*;
import main.java.model.GrilleManager;
import main.java.model.BuildingType;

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
            // On commence le drag, on mémorise la position initiale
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
                // on déplace la camera dans le sens opposé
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
                if (metropolis.isDestructionMode())
                {
                    int tileSize = GrilleManager.TILE_SIZE;
                    int gridX = worldX / tileSize;
                    int gridY = worldY / tileSize;
                    Building b = metropolis.getGrilleManager().getGrille().getCase(gridX, gridY).getBuilding() ;
                    if (metropolis.getGridController().isSuppressionValid(gridX, gridY))
                    {
                        metropolis.getGridController().supprimerBatiment(b);
                        metropolis.setDestructionMode(false);
                    }
                    metropolis.setDestructionMode(false);
                }
                if (metropolis.getGrilleManager().getSelectedBuilding() != null) {
                    int tileSize = GrilleManager.TILE_SIZE;
                    int gridX = worldX / tileSize;
                    int gridY = worldY / tileSize;
                    //System.out.println(gridX);
                    //System.out.println(gridY);
                    //System.out.println(grilleManager.getGrille().getHeight());
                    //System.out.println(grilleManager.getGrille().getWidth());

                    /* 
                    House b = new House(gridX, gridY) ;   //A modifier 
                    if (metropolis.getGridController().isPlacementValid(b, gridX, gridY))
                    {
                        metropolis.getGridController().placerBatiment(b, gridX, gridY);
                        metropolis.getGrilleManager().getGrille().addBatiment(b);
                    }
                    */
                    switch (metropolis.getGrilleManager().getSelectedBuilding()) {
                        case BuildingType.HOUSE:
                            House b = new House(gridX, gridY) ;   //A modifier 
                            if (metropolis.getGridController().isPlacementValid(b, gridX, gridY))
                            {
                                metropolis.getGridController().placerBatiment(b, gridX, gridY);
                                metropolis.getGrilleManager().getGrille().addBatiment(b);
                            }
                            break;
                            //A modifier apres l'ajout d'autres batiments
                        case BuildingType.FACTORY_MANUFACTURING :
                            ProcessingFactory f = new ProcessingFactory(gridX, gridY, null) ;
                            if (metropolis.getGridController().isPlacementValid(f, gridX, gridY))
                            {
                                metropolis.getGridController().placerBatiment(f, gridX, gridY);
                                metropolis.getGrilleManager().getGrille().addBatiment(f);
                            }
                            break;
                        case BuildingType.FACTORY_CHEMICAL :
                            ProcessingFactory factory = new ProcessingFactory(gridX, gridY, null) ;
                            if (metropolis.getGridController().isPlacementValid(factory, gridX, gridY))
                            {
                                metropolis.getGridController().placerBatiment(factory, gridX, gridY);
                                metropolis.getGrilleManager().getGrille().addBatiment(factory);
                            }
                            break;
                        case BuildingType.FACTORY_ELECTRONICS :
                            ProcessingFactory factory2 = new ProcessingFactory(gridX, gridY, null) ;
                            if (metropolis.getGridController().isPlacementValid(factory2, gridX, gridY))
                            {
                                metropolis.getGridController().placerBatiment(factory2, gridX, gridY);
                                metropolis.getGrilleManager().getGrille().addBatiment(factory2);
                            }
                            break;
                        case BuildingType.FACTORY_PROCESSING :
                            ProcessingFactory factory3 = new ProcessingFactory(gridX, gridY, null) ;
                            if (metropolis.getGridController().isPlacementValid(factory3, gridX, gridY))
                            {
                                metropolis.getGridController().placerBatiment(factory3, gridX, gridY);
                                metropolis.getGrilleManager().getGrille().addBatiment(factory3);
                            }
                            break;
                        default:
                            House b2 = new House(gridX, gridY) ;   //A modifier 
                            if (metropolis.getGridController().isPlacementValid(b2, gridX, gridY))
                            {
                                metropolis.getGridController().placerBatiment(b2, gridX, gridY);
                                metropolis.getGrilleManager().getGrille().addBatiment(b2);
                            }
                            break;
                        }
                    metropolis.getGrilleManager().setSelectedBuilding(null);
                }
            }
            else if (e.getButton() == MouseEvent.BUTTON2) {
                metropolis.getGrilleManager().showOption(e.getX(), e.getY());
            }
            else if (e.getButton() == MouseEvent.BUTTON3) {
                // Clic droit -> Afficher les stats si on clique sur un bâtiment
                List<Building> buildings = metropolis.getGrilleManager().getBuildings();

                for (Building b : buildings) {
                    if (isInBuilding(worldX, worldY, b)) {
                        // Affiche uniquement si on clique sur un bâtiment
                        metropolis.getScreen().showBuildingInfo(b);
                        return;
                    }
                }

                // Si on clique ailleurs, on cache le panneau
                metropolis.getScreen().hideBuildingInfo();
            }
        }
        else {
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
        int buildingX = building.getXpos() * GrilleManager.TILE_SIZE;
        int buildingY = building.getYpos() * GrilleManager.TILE_SIZE;
        
        return x >= buildingX - 50 && 
               x <= buildingX + 50 && 
               y >= buildingY - 50 && 
               y <= buildingY + 50;
    }

    @Override public void mouseExited(MouseEvent e) {

    }
    

    @Override public void mouseEntered(MouseEvent e) {}
}
