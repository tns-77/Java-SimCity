/**
 * Classe responsable du rendu graphique de la simulation Metropolis.
 */
package main.java.view;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.Desktop.Action;

import main.java.model.BuildingType;
import main.java.model.CaseType;
import main.java.model.GrilleManager;

import main.java.model.Building.Building;
import main.java.model.Building.Road;
import main.java.model.GameConfig;

import main.java.model.NaturalDisasterEvent;
import java.awt.image.BufferedImage;


/**
 * Gère l'affichage des éléments de la simulation sur la carte.
 */
public class Render {

    private Metropolis metropolis;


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

            // Translation pour suivre la caméra
            g2.translate(-metropolis.getCamera().getX(), -metropolis.getCamera().getY());

            // Dessin de la grille
            g2.setColor(Color.GRAY);
            int tileSize = GrilleManager.TILE_SIZE;

            // Parcours de la grille pour dessiner chaque case selon son type
            for (int i = 0; i < metropolis.getGrilleManager().getGrille().getWidth(); i++) {
                for (int j = 0; j < metropolis.getGrilleManager().getGrille().getHeight(); j++) {

                    CaseType caseType = metropolis.getGrilleManager().getGrille().getCase(i, j).getCaseType();
                    Image caseImage = caseType.getImage();
                    if (caseImage != null && caseType != CaseType.OCCUPIED)
                    {
                        g2.drawImage(caseImage, i * tileSize, j * tileSize, tileSize, tileSize,null);
                    }
                    
                    if (metropolis.getGrilleManager().getGrille().getCase(i, j).getBuildingType() == BuildingType.ROAD) {
                        Image roadImage = ((Road)metropolis.getGrilleManager().getGrille().getCase(i, j).getBuilding()).getImage();
                        g2.drawImage(roadImage, i * tileSize, j * tileSize, tileSize, tileSize,null);
                    }
                }
            }



            for (Building bat : metropolis.getGrilleManager().getGrille().getBatiments())
            {
                Image buildingImage = bat.getBuildingType().getImage() ;
                int sizeMultiplier = GameConfig.structureSizes.getOrDefault(bat.getBuildingType(), 1);
                int buildingSize = sizeMultiplier * tileSize;
            
                if (buildingImage != null) {
                    g2.drawImage(buildingImage, bat.getXpos() * tileSize, bat.getYpos() * tileSize, buildingSize, buildingSize, null);
                }
            }

            for (int i = 0; i < metropolis.getGrilleManager().getGrille().getWidth(); i++) {
                for (int j = 0; j < metropolis.getGrilleManager().getGrille().getHeight(); j++) {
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

            
            if (metropolis.getGrilleManager().isCableView()) {
                for (int i = 0; i < metropolis.getGrilleManager().getGrille().getWidth(); i++) {
                    for (int j = 0; j < metropolis.getGrilleManager().getGrille().getHeight(); j++) {
                        if (metropolis.getGrilleManager().getGrille().getCase(i, j).isElectricityCable()) {
                            g2.setColor(Color.green);
                            g2.fillRect(i * tileSize, j * tileSize, tileSize, tileSize);
                        }
                    }
                }
            }

            
            if (metropolis.getGrilleManager().getSelectedBuilding() != null) {
                Image buildingImage = metropolis.getGrilleManager().getSelectedBuilding().getImage();
                    int gridX = (metropolis.getScreen().getMyMouseListener().getMouseX() + metropolis.getCamera().getX()) / tileSize;
                    int gridY = (metropolis.getScreen().getMyMouseListener().getMouseY() + metropolis.getCamera().getY()) / tileSize;   
                    g2.drawImage(buildingImage, gridX * tileSize, gridY * tileSize, tileSize, tileSize,null);     

            }
            if (metropolis.getGrilleManager().isPlacingRoad()) {
                int gridX = (metropolis.getScreen().getMyMouseListener().getMouseX() + metropolis.getCamera().getX()) / tileSize;
                int gridY = (metropolis.getScreen().getMyMouseListener().getMouseY() + metropolis.getCamera().getY()) / tileSize;   
                g2.drawImage(BuildingType.ROAD.getImage(), gridX * tileSize, gridY * tileSize, tileSize, tileSize,null);
            }

            metropolis.getPlaceBuildingButton().setVisible(true);
            metropolis.getRoadButton().setVisible(true);

            if (ActionButton.isShown()) {
                ActionButton.update();
            }
        }
        else if (GameStates.gameState == GameStates.MENU) {
            metropolis.getMenu().render(g);
            metropolis.getPlaceBuildingButton().setVisible(false);
            metropolis.getRoadButton().setVisible(false);
        }
        else if (GameStates.gameState == GameStates.OPTION) {
        
        }
    }

}
