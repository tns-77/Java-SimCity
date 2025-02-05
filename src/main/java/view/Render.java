package main.java.view;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class Render {
    
    private Metropolis metropolis;

    public Render(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    public void render(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        
        
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, metropolis.getWorldWidth(), metropolis.getWorldHeight());

       
        g2.translate(-metropolis.getCamera().getX(), -metropolis.getCamera().getY());

        //  dessin d'une petite grille, à modifier dès que la carte sera prete.

        g2.setColor(Color.GRAY);
        int tileSize = 50; 
        for (int i = 0; i < metropolis.getWorldWidth(); i += tileSize) {
            for (int j = 0; j < metropolis.getWorldHeight(); j += tileSize) {
                g2.drawRect(i, j, tileSize, tileSize);
            }
        }
        
      
    }
}
