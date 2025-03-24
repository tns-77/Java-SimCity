/**
 * Classe responsable du rendu graphique de la simulation Metropolis.
 */
package main.java.view;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

import main.java.model.BuildingType;
import main.java.model.CaseType;
import main.java.model.GrilleManager;
import main.java.model.Building.Building;
import main.java.model.GameConfig;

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

        


        
        if (metropolis.getGrilleManager().getSelectedBuilding() != null) {
            Image buildingImage = metropolis.getGrilleManager().getSelectedBuilding().getImage();
                int gridX = (metropolis.getScreen().getMyMouseListener().getMouseX() + metropolis.getCamera().getX()) / tileSize;
                int gridY = (metropolis.getScreen().getMyMouseListener().getMouseY() + metropolis.getCamera().getY()) / tileSize;   
                g2.drawImage(buildingImage, gridX * tileSize, gridY * tileSize, tileSize, tileSize,null);     

        }
    }



}
