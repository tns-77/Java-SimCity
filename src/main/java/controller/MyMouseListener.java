package main.java.controller;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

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

    @Override public void mouseClicked(MouseEvent e) {
        if (GameStates.gameState == GameStates.GAME) {
            if (e.getButton() == MouseEvent.BUTTON1) {
                metropolis.getGrilleManager().mouseClicked(e.getX(), e.getY());
            }

            if (e.getButton() == MouseEvent.BUTTON3) {
                metropolis.getGrilleManager().getCaseType(e.getX(), e.getY());
            }
        }
        else {
            if (e.getButton() == MouseEvent.BUTTON1) {
                metropolis.getMenu().mouseClicked(e.getX(), e.getY());
            }
        }
    }
    @Override public void mouseMoved(MouseEvent e) {

    }
    @Override public void mouseEntered(MouseEvent e) {

    }
    @Override public void mouseExited(MouseEvent e) {

    }
}
