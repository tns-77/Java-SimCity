package main.java.controller;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import main.java.view.Metropolis;

public class KeyboardListener implements KeyListener {

    private Metropolis metropolis;

    public KeyboardListener(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        switch(e.getKeyChar()) {
            case ' ':
                metropolis.getGrilleManager().changeType();
                break;
            case 's':
                metropolis.getGrilleManager().setCableView();
                break;
            case 'u':  
            metropolis.toggleStatMenu();
            e.consume(); // Empêche la propagation de l'événementu 
                break;
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        
        }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}