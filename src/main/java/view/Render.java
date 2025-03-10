package main.java.view;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import main.java.model.GrilleManager;

public class Render {
    
    private Metropolis metropolis;
    
    public Render(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    public void render(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        
        
        g2.setColor(Color.BLACK);
        g2.fillRect(0, 0, GrilleManager.WORLD_WIDTH, GrilleManager.WORLD_HEIGHT);

       
        g2.translate(-metropolis.getCamera().getX(), -metropolis.getCamera().getY());

        //  dessin d'une petite grille, à modifier dès que la carte sera prete.

        g2.setColor(Color.GRAY);
        int tileSize = GrilleManager.TILE_SIZE;
        for (int i = 0; i < metropolis.getGrilleManager().getGrille().getWidth(); i ++) {
            for (int j = 0; j < metropolis.getGrilleManager().getGrille().getHeight(); j ++) {
                if (!metropolis.getGrilleManager().isCableView()) {
                    switch (metropolis.getGrilleManager().getGrille().getCase(i, j).getCaseType()) {
                        case EMPTY:
                            g2.setColor(Color.gray);
                            break;
                        case ROAD:
                            g2.setColor(Color.LIGHT_GRAY);
                            break;
                        case COMMERCIAL:
                            g2.setColor(Color.pink);
                            break;
                        case FIRE_STATION:
                        g2.setColor(Color.red);
                            break;
                        case FOREST:
                            g2.setColor(Color.GREEN);
                            break;
                        case HOSPITAL:
                        g2.setColor(Color.white);
                            break;
                        case INDUSTRIAL:
                        g2.setColor(Color.darkGray);
                            break;
                        case POLICE_STATION:
                        g2.setColor(Color.cyan);
                            break;
                        case POWER_PLANT:
                            g2.setColor(Color.yellow);
                            break;
                        case RESIDENTIAL:
                            g2.setColor(Color.orange);
                            break;
                        case SCHOOL:
                            g2.setColor(Color.ORANGE);
                            break;
                        case WATER_TOWER:
                            g2.setColor(Color.blue);
                            break;
                    }
                }
                else {
                    if (metropolis.getGrilleManager().getGrille().getCase(i, j).isElectricityCable()) {
                        g2.setColor(Color.green);
                    }
                    else {
                        g2.setColor(Color.GRAY);
                    }
                }
                g2.fillRect(i * tileSize, j * tileSize, tileSize - 1, tileSize - 1);
            }
        }
        
      
    }
}
