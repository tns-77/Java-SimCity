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
        if (e.getKeyChar() == ' ') {
            metropolis.getGrilleManager().changeType();
        }
        else if (e.getKeyChar() == 's'){
            metropolis.getGrilleManager().setCableView();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
    
}
