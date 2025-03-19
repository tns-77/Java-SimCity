/**
 * Classe responsable du rendu graphique de la simulation Metropolis.
 */
package main.java.view;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import main.java.model.BuildingType;
import main.java.model.CaseType;
import main.java.model.GrilleManager;
import main.java.model.NaturalDisasterEvent;
import java.awt.image.BufferedImage;

/**
 * Gère l'affichage des éléments de la simulation sur la carte.
 */
public class Render {

    private transient Metropolis metropolis;


    /**
     * Constructeur de la classe Render.
     *
     * @param metropolis Instance de Metropolis utilisée pour récupérer les
     * données à afficher.
     */
    public Render(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    /**
     * Effectue le rendu graphique de la simulation.
     *
     * @param g Objet Graphics utilisé pour dessiner les éléments de la carte.
     */
    public void render(Graphics g) {
        if (GameStates.gameState == GameStates.GAME) {
            Graphics2D g2 = (Graphics2D) g;
        
            // Remplissage du fond
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, GrilleManager.WORLD_WIDTH, GrilleManager.WORLD_HEIGHT);
        
            // Translation pour suivre la caméra et appliquer le zoom
            g2.translate(-metropolis.getCamera().getX(), -metropolis.getCamera().getY());
            g2.scale(metropolis.getCamera().getZoomFactor(), metropolis.getCamera().getZoomFactor()); // Applique le zoom
        
            // Dessin de la grille
            g2.setColor(Color.GRAY);
            int tileSize = GrilleManager.TILE_SIZE;
        
            // Parcours de la grille pour dessiner chaque case
            for (int i = 0; i < metropolis.getGrilleManager().getGrille().getWidth(); i++) {
                for (int j = 0; j < metropolis.getGrilleManager().getGrille().getHeight(); j++) {
        
                    CaseType caseType = metropolis.getGrilleManager().getGrille().getCase(i, j).getCaseType();
                    BuildingType buildingType = metropolis.getGrilleManager().getGrille().getCase(i, j).getBuildingType();
        
                    // Définition de la couleur en fonction du type de case
                    if (caseType == CaseType.WILD) {
                        g2.setColor(Color.GRAY); // Terrain sauvage
                    } else if (caseType == CaseType.CLEARED) {
                        g2.setColor(Color.LIGHT_GRAY); // Terrain nettoyé
                    } else if (caseType == CaseType.OCCUPIED && buildingType != null) {
                        // Définition de la couleur en fonction du type de bâtiment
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
                                g2.setColor(Color.GRAY); // Couleur par défaut
                        }
                    } else {
                        g2.setColor(Color.GRAY); // Par défaut pour les autres cas
                    }
        
                    // Dessin du rectangle représentant la case
                    g2.fillRect(i * tileSize, j * tileSize, tileSize - 1, tileSize - 1);
                    
                    // Dessin des événements naturels
                    if (metropolis.getGrilleManager().getGrille().getCase(i, j).hasNaturalDisaster()) {
                        NaturalDisasterEvent event = metropolis.getGrilleManager().getGrille().getCase(i, j).getNaturalDisaster();
                        if (event.isActive()) { // Vérifier si l'événement est actif
                            BufferedImage img = event.getCurrentFrame();
                            if (img != null) {
                                g2.drawImage(img, i * tileSize, j * tileSize, tileSize, tileSize, null);
                                event.updateAnimation(); // Mettre à jour l'animation
                                System.out.println("Image dessinée à (" + i + ", " + j + ")"); // Log pour vérifier
                            } else {
                                System.err.println("Image non chargée pour l'événement naturel."); // Log en cas d'image manquante
                            }
                        }
                    }
                }
            }
            if (metropolis.getGrilleManager().isBuildingOption()) {
                drawBuildingOption(g2);
            }
        }
        else if (GameStates.gameState == GameStates.MENU) {
            metropolis.getMenu().render(g);
        }
        else if (GameStates.gameState == GameStates.OPTION) {
            
        }
    }


    private void drawBuildingOption(Graphics2D g) {
        int x = metropolis.getGrilleManager().getSelectedBuilding().getXpos();
        int y = metropolis.getGrilleManager().getSelectedBuilding().getYpos();
        g.setColor(Color.lightGray);
        g.fillRect(x - 12 - 45 - 5, y - 65, 125, 35);
        g.setColor(Color.BLUE);
        g.fillRect(x - 12 - 45, y - 60, 25, 25);
        g.fillRect(x - 12 - 45 + 30, y - 60, 25, 25);
        g.fillRect(x - 12 - 45 + 60, y - 60, 25, 25);
        g.fillRect(x - 12 - 45 + 90, y - 60, 25, 25);
        // System.out.println("asd");
    }
}
