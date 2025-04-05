/**
 * Classe responsable du rendu graphique de la simulation Metropolis.
 */
package main.java.view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Stroke;
import java.awt.image.BufferedImage;
import main.java.model.Building.Building;
import main.java.model.BuildingType;
import main.java.model.CaseType;
import main.java.model.GrilleManager;
import main.java.model.NaturalDisasterEvent;
import main.java.model.ZoneStatistique;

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
                                //System.out.println("Image dessinée à (" + i + ", " + j + ")"); // Log pour vérifier
                            } else {
                                System.err.println("Image non chargée pour l'événement naturel."); // Log en cas d'image manquante
                            }
                        }
                    }
                }
            }
            for (ZoneStatistique zone : metropolis.getGrilleManager().getZones()) {
                int x = zone.getX() * tileSize;
                int y = zone.getY() * tileSize;
                int width = zone.getWidth() * tileSize;
                int height = zone.getHeight() * tileSize;
            
                Color zoneColor = switch (zone.getType().toUpperCase()) {
                    case "RESIDENTIEL" -> new Color(0, 255, 0);
                    case "COMMERCIAL"  -> new Color(0, 0, 255);
                    case "INDUSTRIEL"  -> new Color(255, 165, 0);
                    case "AFFAIRES"    -> new Color(128, 0, 128);
                    default            -> Color.GRAY;
                };
            
                // Détection du survol
                boolean isHovered = false;
                if (metropolis.getScreen().getMousePosition() != null) {
                    int mouseX = metropolis.getScreen().getMousePosition().x + metropolis.getCamera().getX();
                    int mouseY = metropolis.getScreen().getMousePosition().y + metropolis.getCamera().getY();
                    int tileX = mouseX / tileSize;
                    int tileY = mouseY / tileSize;
            
                    isHovered = zone.containsTile(tileX, tileY);
                }
            
                Graphics2D g2d = (Graphics2D) g;
            
                if (isHovered) {
                    g2d.setColor(new Color(zoneColor.getRed(), zoneColor.getGreen(), zoneColor.getBlue(), 40));
                    g2d.fillRect(x, y, width, height);
                
                    // Nouveau : bouton info en haut à droite de la zone
                    g2d.setColor(Color.WHITE);
                    g2d.fillOval(x + width - 20, y + 5, 15, 15);
                    g2d.setColor(Color.BLACK);
                    g2d.drawString("i", x + width - 16, y + 17);
                
                    // On stocke la zone survolée pour plus tard
                    metropolis.getScreen().setHoveredZone(zone);
                }
                
            
                Stroke oldStroke = g2d.getStroke();
                g2d.setStroke(new BasicStroke(2.5f));
                g2d.setColor(zoneColor);
                g2d.drawRect(x, y, width, height);
                g2d.setStroke(oldStroke);
            }
            // Affichage de la fenêtre d'information de la zone si activée
if (metropolis.getScreen().isShowZoneInfo() && metropolis.getScreen().getHoveredZone() != null) {
    ZoneStatistique z = metropolis.getScreen().getHoveredZone();
    int infoX = z.getX() * tileSize;
    int infoY = z.getY() * tileSize - 70;

    g2.setColor(new Color(255, 255, 255, 230));
    g2.fillRoundRect(infoX, infoY, 200, 100, 10, 10);
    g2.setColor(Color.BLACK);
    g2.drawRoundRect(infoX, infoY, 200, 100, 10, 10);

    g2.drawString("Zone : " + z.getType(), infoX + 10, infoY + 20);
    g2.drawString("Pollution : " + String.format("%.1f", z.getTauxPollution()), infoX + 10, infoY + 35);
    g2.drawString("Criminalité : " + String.format("%.1f", z.getTauxCriminalite()), infoX + 10, infoY + 50);
    g2.drawString("Satisfaction : " + String.format("%.1f", z.getTauxSatisfaction()), infoX + 10, infoY + 65);
    g2.drawString("Densité : " + String.format("%.2f", z.getDensite()), infoX + 10, infoY + 80);
}

            

            if (metropolis.getGrilleManager().isBuildingOption()) {
                drawBuildingOption(g2);
            }

            
        }
Building selected = metropolis.getGrilleManager().getSelectedBuilding();
if (selected != null) {
    Graphics2D g2d = (Graphics2D) g;
    int tileSize = GrilleManager.TILE_SIZE;
    int radius = selected.getCoverage(); 

    int centerX = selected.getXpos() * tileSize + tileSize / 2;
    int centerY = selected.getYpos() * tileSize + tileSize / 2;

    g2d.setColor(new Color(255, 0, 0, 60));
    g2d.fillOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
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
