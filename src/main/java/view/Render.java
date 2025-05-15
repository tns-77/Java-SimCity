package main.java.view;

import java.awt.*;
import java.util.List;
import main.java.model.Building.Building;
import main.java.model.Building.Road;
import main.java.model.BuildingType;
import main.java.model.Car;
import main.java.model.CaseType;
import main.java.model.GameConfig;
import main.java.model.GrilleManager;
import main.java.model.NaturalDisasterEvent;
import main.java.model.RoadGraph;
import main.java.model.Vehicle;
import main.java.model.ZoneStatistique;
/**
 * Classe responsable du rendu graphique du jeu.
 * 
 * Cette classe gère l'affichage de la carte, des bâtiments, des véhicules, 
 * ainsi que des différents panneaux d'information et des boutons en fonction 
 * de l'état actuel du jeu.
 * 
 * Elle utilise l'objet {@link Metropolis} pour accéder aux données du modèle.
 */

public class Render {

    private Metropolis metropolis;
    private Car car = null ;

/**
     * Constructeur de la classe Render.
     * 
     * @param metropolis L'instance de Metropolis contenant le modèle du jeu.
     */
    public Render(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    /**
     * Méthode principale de rendu appelée pour dessiner la scène selon l'état du jeu.
     * 
     * @param g Le contexte graphique sur lequel dessiner.
     */
    public void render(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        if (GameStates.gameState == GameStates.GAME) {
            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, GrilleManager.WORLD_WIDTH, GrilleManager.WORLD_HEIGHT);
            g2.translate(-metropolis.getCamera().getX(), -metropolis.getCamera().getY());

            drawMap(g2);
            drawBuildings(g2);
            drawSelectedBuilding(g2);

            drawZone(g2);
            drawZoneInfoPanel(g2);
            drawBuildingRadius(g2);

            showButtons();
            updateActionPanel();

            drawVehicule(g2);
        }
        else if (GameStates.gameState == GameStates.MENU) {
            metropolis.getMenu().render(g);
            hideButtons();
        }
        else if (GameStates.gameState == GameStates.BEGIN) {
            metropolis.getBegin().render(g);
            showButtons();
        }
    }

    /**
     * Dessine le rayon de couverture du bâtiment sélectionné.
     * 
     * @param g Le contexte graphique 2D.
     */
    private void drawBuildingRadius(Graphics2D g) {
        int tileSize = GrilleManager.TILE_SIZE;
        Building selected = metropolis.getGrilleManager().getBatimentSelectionne();
        if (selected != null) {
            int radius = selected.getCoverage();
            int centerX = selected.getXpos() * tileSize + tileSize / 2;
            int centerY = selected.getYpos() * tileSize + tileSize / 2;
            g.setColor(new Color(255, 0, 0, 60));
            g.fillOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
        }
    }

    /**
     * Dessine les véhicules sur la carte, y compris une voiture animée sur un cycle détecté.
     * 
     * @param g Le contexte graphique 2D.
     */
    private void drawVehicule(Graphics2D g) {
        RoadGraph graph = new RoadGraph(metropolis.getGrilleManager().getGrille());

        if (graph.hasCycle()) {
            System.out.println("Cycle trouvé");
            List<Point> cycle = graph.getCyclePath();
            if(car == null){
                car = new Car(cycle) ;
            }
            for (Point p : cycle) {
                System.out.println("(" + p.x + ", " + p.y + ")");
            }

            g.setColor(Color.BLACK);  
            for (int i = 0; i < cycle.size() - 1; i++) {
                Point p1 = cycle.get(i);
                Point p2 = cycle.get(i + 1);
                g.drawLine(p1.x * 30 + 15 , p1.y * 30 + 15 , p2.x * 30 + 15 , p2.y * 30 + 15 );  
            }
            Point p1 = cycle.get(cycle.size() - 1);
            Point p2 = cycle.get(0);
            g.drawLine(p1.x * 30  + 15 , p1.y * 30 + 15 , p2.x * 30 + 15 , p2.y * 30 + 15 ); 
            car.update();
            car.draw(g); 

        }

        for (Vehicle v : metropolis.getGrilleManager().getVehiculeList()) {
            v.update();
            v.draw(g);
        }
    }

    /**
     * Affiche le panneau d'information pour la zone survolée, avec des statistiques diverses.
     * 
     * @param g Le contexte graphique 2D.
     */
    private void drawZoneInfoPanel(Graphics2D g) {
        if (metropolis.getScreen().isShowZoneInfo() && metropolis.getScreen().getHoveredZone() != null) {
            int tileSize = GrilleManager.TILE_SIZE;
            ZoneStatistique z = metropolis.getScreen().getHoveredZone();
            
            // Position du panneau d'infos (calculée à partir de la position de la zone et du TILE_SIZE)
            int infoX = z.getX() * tileSize;
            int infoY = z.getY() * tileSize - 90; // Ajustement vertical pour que le panneau apparaisse au-dessus
            int panelWidth = 220;  // Une largeur suffisante pour afficher tout le texte
            int panelHeight = 180; // Hauteur ajustée pour contenir tous les indicateurs
        
            // Dessin du fond du panneau avec une opacité légère
            g.setColor(new Color(255, 255, 255, 230));
            g.fillRoundRect(infoX, infoY, panelWidth, panelHeight, 10, 10);
            g.setColor(Color.BLACK);
            g.drawRoundRect(infoX, infoY, panelWidth, panelHeight, 10, 10);
        
            // Début de l'affichage des indicateurs avec un espacement vertical dynamique
            int lineY = infoY + 20;
            int lineHeight = 15; // espacement entre chaque ligne
        
            g.drawString("Zone : " + z.getType(), infoX + 10, lineY);
            lineY += lineHeight;
            g.drawString("Pollution : " + String.format("%.1f", z.getTauxPollution()), infoX + 10, lineY);
            lineY += lineHeight;
            g.drawString("Criminalite : " + String.format("%.1f", z.getTauxCriminalite()), infoX + 10, lineY);
            lineY += lineHeight;
            g.drawString("Satisfaction : " + String.format("%.1f", z.getTauxSatisfaction()), infoX + 10, lineY);
            lineY += lineHeight;
            g.drawString("Densite : " + String.format("%.2f", (double) z.getDensite()), infoX + 10, lineY);
            lineY += lineHeight;
            g.drawString("PIB : " + String.format("%.0f", z.getPib()), infoX + 10, lineY);
            lineY += lineHeight;
            g.drawString("Dynamisme : " + String.format("%.2f", z.getIndiceDynamismeEconomique()), infoX + 10, lineY);
            lineY += lineHeight;
            g.drawString("Bien-etre : " + String.format("%.2f", z.getIndiceBienEtre()), infoX + 10, lineY);
            lineY += lineHeight;
            g.drawString("Impact eco : " + String.format("%.2f", z.getIndiceImpactEcologique()), infoX + 10, lineY);
            lineY += lineHeight;
            g.drawString("Connectivite : " + String.format("%.2f", z.getIndiceConnectivite()), infoX + 10, lineY);
            lineY += lineHeight;
            g.drawString("Securite : " + String.format("%.2f", z.getIndiceSecurite()), infoX + 10, lineY);
        }
    }

    /**
     * Cache les boutons de l'interface liés à la construction et gestion.
     */
    private void hideButtons() {
        metropolis.getPlaceBuildingButton().setVisible(false);
        metropolis.getRoadButton().setVisible(false);
        metropolis.getDestroyBuildingButton().setVisible(false);
        metropolis.getZoneSelectionPanel().setVisible(false);
        metropolis.getCitizenManagerButton().setVisible(false);
        metropolis.getAddCitizenButton().setVisible(false);
    }

    private void showButtons() {
        metropolis.getPlaceBuildingButton().setVisible(true);
        metropolis.getRoadButton().setVisible(true);
        metropolis.getCitizenManagerButton().setVisible(true);
        if (metropolis.getGrilleManager().isPrefecturePresent()) {
            metropolis.getAddCitizenButton().setVisible(true);
        }
        else {
            metropolis.getAddCitizenButton().setVisible(false);
        }
        metropolis.getZoneSelectionPanel().setVisible(true);
    }

    /**
     * Dessine la carte complète en appelant drawTile pour chaque case.
     * 
     * @param g Le contexte graphique 2D.
     */
    private void drawMap(Graphics2D g) {
        for (int i = 0; i < metropolis.getGrilleManager().getGrille().getWidth(); i++) {
            for (int j = 0; j < metropolis.getGrilleManager().getGrille().getHeight(); j++) {
                drawTile(g, i, j);
            }
        }
    }

    /**
     * Dessine une case de la grille selon son type.
     * 
     * @param g Le contexte graphique 2D.
     * @param x Coordonnée X de la case.
     * @param y Coordonnée Y de la case.
     */
    private void drawTile(Graphics2D g, int i, int j) {
        int tileSize = GrilleManager.TILE_SIZE;
        CaseType caseType = metropolis.getGrilleManager().getGrille().getCase(i, j).getCaseType();
        Image caseImage = caseType.getImage();
        if (caseImage != null && caseType != CaseType.OCCUPIED) {
            g.drawImage(caseImage, i * tileSize, j * tileSize, tileSize, tileSize, null);
        }

        if (metropolis.getGrilleManager().getGrille().getCase(i, j).getBuildingType() == BuildingType.ROAD) {
            Image roadImage = ((Road) metropolis.getGrilleManager().getGrille().getCase(i, j).getBuilding()).getImage();
            g.drawImage(roadImage, i * tileSize, j * tileSize, tileSize, tileSize, null);
        }

        if (metropolis.getGrilleManager().getGrille().getCase(i, j).hasNaturalDisaster()) {
            NaturalDisasterEvent event = metropolis.getGrilleManager().getGrille().getCase(i, j).getNaturalDisaster();
            if (event.isActive()) {
                // Dessiner seulement si la case fait partie de la zone actuelle
                if (event.isInZone(i, j)) {
                    g.drawImage(event.getCurrentFrame(), 
                        event.getCurrentX() * tileSize, 
                        event.getCurrentY() * tileSize, 
                        tileSize * event.getTornadoWidth(), 
                        tileSize * event.getTornadoHeight(), 
                        null);
                }
            }
        }

        if (metropolis.getGrilleManager().isCableView() &&
            metropolis.getGrilleManager().getGrille().getCase(i, j).isElectricityCable()) {
            g.setColor(Color.GREEN);
            g.fillRect(i * tileSize, j * tileSize, tileSize, tileSize);
        }
    }

    /**
     * Dessine tous les bâtiments présents sur la grille.
     * 
     * @param g Le contexte graphique 2D.
     */
    private void drawSelectedBuilding(Graphics2D g) {
        if (metropolis.getGrilleManager().getSelectedBuilding() != null) {
            int tileSize = GrilleManager.TILE_SIZE;
            BuildingType bat = metropolis.getGrilleManager().getCurrentBuildingType();
            Image img = bat.getImage();
            int gridX = (metropolis.getScreen().getMyMouseListener().getMouseX() + metropolis.getCamera().getX()) / tileSize;
            int gridY = (metropolis.getScreen().getMyMouseListener().getMouseY() + metropolis.getCamera().getY()) / tileSize;
            
            int drawX = gridX * tileSize;
            int drawY = gridY * tileSize;
        
            g.drawImage(img, drawX, drawY, tileSize, tileSize, null);
        
            drawSelectedBuildingBorder(g, gridX, gridY, drawX, drawY, bat);
        }
        else if (metropolis.getGrilleManager().isPlacingRoad()) {
            int tileSize = GrilleManager.TILE_SIZE;
            int gridX = (metropolis.getScreen().getMyMouseListener().getMouseX() + metropolis.getCamera().getX()) / tileSize;
            int gridY = (metropolis.getScreen().getMyMouseListener().getMouseY() + metropolis.getCamera().getY()) / tileSize;
            g.drawImage(BuildingType.ROAD.getImage(), gridX * tileSize, gridY * tileSize, tileSize, tileSize, null);
        }
    }

    private void drawSelectedBuildingBorder(Graphics2D g, int gridX, int gridY, int drawX, int drawY, BuildingType b) {
        int tileSize = GrilleManager.TILE_SIZE;
        Color borderColor = Color.RED; // par défaut : hors zone
        
            for (ZoneStatistique zone : metropolis.getGrilleManager().getZones()) {

                if (zone.contient(gridX, gridY)) {
                    if (zone.isCompatibleWith(b)) {
                        borderColor = Color.BLUE;
                    } else {
                        borderColor = Color.ORANGE;
                    }
                    break;
                }
            }
        
            g.setColor(borderColor);
            Stroke s = g.getStroke();
            g.setStroke(new BasicStroke(3));
            g.drawRect(drawX, drawY, tileSize, tileSize);
            g.setStroke(s);
    }

    /**
     * Dessine un bâtiment selon son type et ses propriétés.
     * 
     * @param g Le contexte graphique 2D.
     * @param b Le bâtiment à dessiner.
     */
    private void drawBuildings(Graphics2D g) {
        for (Building b : metropolis.getGrilleManager().getGrille().getBatiments()) {
            drawBuilding(g, b);
        }
    }

    /**
     * Dessine un bâtiment selon son type et ses propriétés.
     * 
     * @param g Le contexte graphique 2D.
     * @param b Le bâtiment à dessiner.
     */
    private void drawBuilding(Graphics2D g, Building bat) {
        int tileSize = GrilleManager.TILE_SIZE;
        Image buildingImage = bat.getBuildingType().getImage();
        int sizeMultiplier = GameConfig.structureSizes.getOrDefault(bat.getBuildingType(), 1);
        int buildingSize = sizeMultiplier * tileSize;

        if (buildingImage != null) {
            g.drawImage(buildingImage, bat.getXpos() * tileSize, bat.getYpos() * tileSize, buildingSize, buildingSize, null);
        }
    }

    private void drawZone(Graphics2D g) {
        int tileSize = GrilleManager.TILE_SIZE;
        for (ZoneStatistique zone : metropolis.getGrilleManager().getZones()) {
            int x = zone.getX() * tileSize;
            int y = zone.getY() * tileSize;
            int width = zone.getWidth() * tileSize;
            int height = zone.getHeight() * tileSize;

            Color zoneColor = switch (zone.getType().toUpperCase()) {
                case "RESIDENTIEL" -> new Color(0, 255, 0);
                case "COMMERCIAL" -> new Color(0, 0, 255);
                case "INDUSTRIEL" -> new Color(255, 165, 0);
                case "AFFAIRES" -> new Color(128, 0, 128);
                default -> Color.GRAY;
            };

            boolean isHovered = false;
            if (metropolis.getScreen().getMousePosition() != null) {
                int mouseX = metropolis.getScreen().getMousePosition().x + metropolis.getCamera().getX();
                int mouseY = metropolis.getScreen().getMousePosition().y + metropolis.getCamera().getY();
                int tileX = mouseX / tileSize;
                int tileY = mouseY / tileSize;
                isHovered = zone.containsTile(tileX, tileY);
            }

            if (isHovered) {
                g.setColor(new Color(zoneColor.getRed(), zoneColor.getGreen(), zoneColor.getBlue(), 40));
                g.fillRect(x, y, width, height);
                g.setColor(Color.WHITE);
                g.fillOval(x + width - 20, y + 5, 15, 15);
                g.setColor(Color.BLACK);
                g.drawString("i", x + width - 16, y + 17);
                metropolis.getScreen().setHoveredZone(zone);
            }

            Stroke oldStroke = g.getStroke();
            g.setStroke(new BasicStroke(2.5f));
            g.setColor(zoneColor);
            g.drawRect(x, y, width, height);
            g.setStroke(oldStroke);
        }
    }

       /**
     * Met à jour le panneau d'action en fonction du bâtiment sélectionné.
     */
    private void updateActionPanel() {
        if (ActionButton.isShown()) {
            ActionButton.update();
        }
    }
}
