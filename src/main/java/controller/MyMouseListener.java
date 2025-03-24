package main.java.controller;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import main.java.model.GrilleManager;
import main.java.model.Building.House;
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
            if (metropolis.getGrilleManager().getSelectedBuilding() != null) {
                int tileSize = GrilleManager.TILE_SIZE;
                int gridX = (e.getX() + metropolis.getCamera().getX()) / tileSize;
                int gridY = (e.getY() + metropolis.getCamera().getY()) / tileSize;
                //System.out.println(gridX);
                //System.out.println(gridY);
                //System.out.println(grilleManager.getGrille().getHeight());
                //System.out.println(grilleManager.getGrille().getWidth());
                House b = new House(gridX, gridY) ;   //A modifier 
                if (metropolis.getGridController().isPlacementValid(b, gridX, gridY))
                {
                    metropolis.getGridController().placerBatiment(b, gridX, gridY);
                    metropolis.getGrilleManager().getGrille().addBatiment(b);
                }
                metropolis.getGrilleManager().setSelectedBuilding(null);
            }
        }

        if (e.getButton() == MouseEvent.BUTTON3) {
            metropolis.getGrilleManager().getCaseType(e.getX(), e.getY());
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
    @Override public void mouseEntered(MouseEvent e) {

    }
    @Override public void mouseExited(MouseEvent e) {

    }
    
}
