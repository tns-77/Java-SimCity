package main.java.view;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import main.java.model.BuildingType;
import main.java.model.CaseType;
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
        // Parcourir la grille pour dessiner chaque case selon son type
            for (int i = 0; i < metropolis.getGrilleManager().getGrille().getWidth(); i++) {
                for (int j = 0; j < metropolis.getGrilleManager().getGrille().getHeight(); j++) {
                
                    CaseType caseType = metropolis.getGrilleManager().getGrille().getCase(i, j).getCaseType();
                    BuildingType buildingType = metropolis.getGrilleManager().getGrille().getCase(i, j).getBuildingType();
                
                    if (caseType == CaseType.WILD) {
                        g2.setColor(Color.GRAY); // Sauvage
                    } else if (caseType == CaseType.CLEARED) {
                        g2.setColor(Color.LIGHT_GRAY); // Nettoyée
                    } else if (caseType == CaseType.OCCUPIED && buildingType != null) {
                        // Si la case est occupée, on utilise l'énumération BuildingType
                        switch (buildingType) {
                            case FACTORY_MANUFACTURING:
                                g2.setColor(Color.YELLOW);
                                break;
                            case FACTORY_PROCESSING:
                                g2.setColor(Color.ORANGE);
                                break;
                            case FACTORY_CHEMICAL:
                                g2.setColor(Color.RED);
                                break;
                            case FACTORY_ELECTRONICS:
                                g2.setColor(Color.BLUE);
                                break;
                            case SOCIALHOUSING:
                                g2.setColor(Color.GREEN);
                                break;
                            case HOUSE:
                                g2.setColor(Color.CYAN);
                                break;
                            case MAYOR:
                                g2.setColor(Color.PINK);
                                break;
                            case POLICE:
                                g2.setColor(Color.CYAN);
                                break;
                            case PRISON:
                                g2.setColor(Color.DARK_GRAY);
                                break;
                            case POST:
                                g2.setColor(Color.LIGHT_GRAY);
                                break;
                            case LIBRARY:
                                g2.setColor(Color.MAGENTA);
                                break;
                            default:
                                g2.setColor(Color.GRAY); // Par défaut
                        }
                    } else {
                        g2.setColor(Color.GRAY); // Par défaut pour les autres cas
                    }

                    g2.fillRect(i * tileSize, j * tileSize, tileSize - 1, tileSize - 1);
            }
        }
        
      
    }
}
