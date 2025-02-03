package main.java.view;

import java.awt.Color;
import java.awt.Graphics;

public class Render {
    
    private Metropolis metropolis;

    public Render(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    public void render(Graphics g) {
        //  dessin d'une petite grille, à modifier dès que la carte sera faite.
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, metropolis.getWidth(), metropolis.getHeight());

        
        g.setColor(Color.GRAY);
        int tileSize = 50; 
        for (int i = 0; i < metropolis.getWidth(); i += tileSize) {
            for (int j = 0; j < metropolis.getHeight(); j += tileSize) {
                g.drawRect(i, j, tileSize, tileSize);
            }
        }
    }
}
