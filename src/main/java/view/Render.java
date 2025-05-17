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
    private Car car = null;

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

            if (metropolis.getGrilleManager().isBuildingOption()) {
                drawBuildingOption(g2);
            }

            if (metropolis.getScreen().getMyMouseListener().isDrawingCable() &&
                metropolis.getScreen().getMyMouseListener().getCableStartPole() != null) {
                drawTemporaryCable(g2);
            }

            drawElectricConnections(g2, GrilleManager.TILE_SIZE);
            drawVehicule(g2);
            showButtons();
            updateActionPanel();

        } else if (GameStates.gameState == GameStates.MENU) {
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
            g.drawImage(img, drawX, drawY, tileSize*GameConfig.structureSizes.getOrDefault(bat, 1), tileSize*GameConfig.structureSizes.getOrDefault(bat, 1), null);            
            drawSelectedBuildingBorder(g, gridX, gridY, drawX, drawY, bat);
        } else if (metropolis.getGrilleManager().isPlacingRoad()) {
            int tileSize = GrilleManager.TILE_SIZE;
            int gridX = (metropolis.getScreen().getMyMouseListener().getMouseX() + metropolis.getCamera().getX()) / tileSize;
            int gridY = (metropolis.getScreen().getMyMouseListener().getMouseY() + metropolis.getCamera().getY()) / tileSize;
            g.drawImage(BuildingType.ROAD.getImage(), gridX * tileSize, gridY * tileSize, tileSize, tileSize, null);
        }
    }

    private void drawSelectedBuildingBorder(Graphics2D g, int gridX, int gridY, int drawX, int drawY, BuildingType bat) {
        Color borderColor = Color.RED;
        for (ZoneStatistique zone : metropolis.getGrilleManager().getZones()) {
            if (zone.contient(gridX, gridY)) {
                borderColor = zone.isCompatibleWith(bat) ? Color.BLUE : Color.ORANGE;
                break;
            }
        }

        g.setColor(borderColor);
        Stroke s = g.getStroke();
        g.setStroke(new BasicStroke(3));
        g.drawRect(drawX, drawY, GrilleManager.TILE_SIZE*GameConfig.structureSizes.getOrDefault(bat, 1), GrilleManager.TILE_SIZE*GameConfig.structureSizes.getOrDefault(bat, 1));
        g.setStroke(s);
    }

    /**
     * Dessine un bâtiment selon son type et ses propriétés.
     * 
     * @param g Le contexte graphique 2D.
     * @param b Le bâtiment à dessiner.
     */
    private void drawBuildings(Graphics2D g) {
        for (Building b : metropolis.getGrilleManager().getBuildings()) {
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

    private void drawZoneInfoPanel(Graphics2D g) {
        if (metropolis.getScreen().isShowZoneInfo() && metropolis.getScreen().getHoveredZone() != null) {
            int tileSize = GrilleManager.TILE_SIZE;
            ZoneStatistique z = metropolis.getScreen().getHoveredZone();

            int infoX = z.getX() * tileSize;
            int infoY = z.getY() * tileSize - 90;
            int panelWidth = 220;
            int panelHeight = 180;

            g.setColor(new Color(255, 255, 255, 230));
            g.fillRoundRect(infoX, infoY, panelWidth, panelHeight, 10, 10);
            g.setColor(Color.BLACK);
            g.drawRoundRect(infoX, infoY, panelWidth, panelHeight, 10, 10);

            int lineY = infoY + 20;
            int lineHeight = 15;

            g.drawString("Zone : " + z.getType(), infoX + 10, lineY); lineY += lineHeight;
            g.drawString("Pollution : " + String.format("%.1f", z.getTauxPollution()), infoX + 10, lineY); lineY += lineHeight;
            g.drawString("Criminalite : " + String.format("%.1f", z.getTauxCriminalite()), infoX + 10, lineY); lineY += lineHeight;
            g.drawString("Satisfaction : " + String.format("%.1f", z.getTauxSatisfaction()), infoX + 10, lineY); lineY += lineHeight;
            g.drawString("Densite : " + String.format("%.2f", (double) z.getDensite()), infoX + 10, lineY); lineY += lineHeight;
            g.drawString("PIB : " + String.format("%.0f", z.getPib()), infoX + 10, lineY); lineY += lineHeight;
            g.drawString("Dynamisme : " + String.format("%.2f", z.getIndiceDynamismeEconomique()), infoX + 10, lineY); lineY += lineHeight;
            g.drawString("Bien-etre : " + String.format("%.2f", z.getIndiceBienEtre()), infoX + 10, lineY); lineY += lineHeight;
            g.drawString("Impact eco : " + String.format("%.2f", z.getIndiceImpactEcologique()), infoX + 10, lineY); lineY += lineHeight;
            g.drawString("Connectivite : " + String.format("%.2f", z.getIndiceConnectivite()), infoX + 10, lineY); lineY += lineHeight;
            g.drawString("Securite : " + String.format("%.2f", z.getIndiceSecurite()), infoX + 10, lineY); lineY += lineHeight;
            g.drawString("Relié au réseau électrique : " + (z.isAlimentee() ? "Oui" : "Non"), infoX + 10, lineY); lineY += lineHeight;
            g.drawString("Demande totale : " + z.getTotalDemand() + " MW", infoX + 10, lineY); lineY += lineHeight;
            String pourcentageStr = String.format("%.0f%%", z.getPourcentageAlimentation() * 100);
            String fluxStr = String.format("%d MW", z.getFluxRecu());
            g.drawString("Alimentation : " + pourcentageStr + " | Flux reçu : " + fluxStr, infoX + 10, lineY);
        }
    }

    private void drawBuildingRadius(Graphics2D g) {
        int tileSize = GrilleManager.TILE_SIZE;
        Building selected = metropolis.getGrilleManager().getBatimentSelectionne();
        if (selected != null) {
            int radius = selected.getCoverage();
            int centerX = selected.getXpos() * tileSize + tileSize * (GameConfig.structureSizes.get(selected.getBuildingType()))/ 2;
            int centerY = selected.getYpos() * tileSize + tileSize *((GameConfig.structureSizes.get(selected.getBuildingType())))/ 2;

            g.setColor(new Color(255, 0, 0, 60));
            g.fillOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
        }
    }

    private void drawBuildingOption(Graphics2D g) {
        Building selected = metropolis.getGrilleManager().getBatimentSelectionne();
        int x = selected.getXpos() * GrilleManager.TILE_SIZE;
        int y = selected.getYpos() * GrilleManager.TILE_SIZE;
        g.setColor(Color.lightGray);
        g.fillRect(x - 62, y - 65, 125, 35);
        g.setColor(Color.BLUE);
        g.fillRect(x - 57, y - 60, 25, 25);
        g.fillRect(x - 27, y - 60, 25, 25);
        g.fillRect(x + 3, y - 60, 25, 25);
        g.fillRect(x + 33, y - 60, 25, 25);
    }

    private void drawVehicule(Graphics2D g) {
        RoadGraph graph = new RoadGraph(metropolis.getGrilleManager().getGrille());
        if (graph.hasCycle()) {
            List<Point> cycle = graph.getCyclePath();
            if (car == null) car = new Car(cycle);
            for (int i = 0; i < cycle.size() - 1; i++) {
                Point p1 = cycle.get(i);
                Point p2 = cycle.get(i + 1);
                g.drawLine(p1.x * 30 + 15, p1.y * 30 + 15, p2.x * 30 + 15, p2.y * 30 + 15);
            }
            Point p1 = cycle.get(cycle.size() - 1);
            Point p2 = cycle.get(0);
            g.drawLine(p1.x * 30 + 15, p1.y * 30 + 15, p2.x * 30 + 15, p2.y * 30 + 15);
            car.update();
            car.draw(g);
        }
        for (Vehicle v : metropolis.getGrilleManager().getVehiculeList()) {
            v.update();
            v.draw(g);
        }
    }

    private void drawTemporaryCable(Graphics2D g2) {
        int tileSize = GrilleManager.TILE_SIZE;
        ElectricPole start = metropolis.getScreen().getMyMouseListener().getCableStartPole();
        int gridX = (metropolis.getScreen().getMyMouseListener().getMouseX() + metropolis.getCamera().getX()) / tileSize;
        int gridY = (metropolis.getScreen().getMyMouseListener().getMouseY() + metropolis.getCamera().getY()) / tileSize;
        int dx = Math.abs(gridX - start.getXpos());
        int dy = Math.abs(gridY - start.getYpos());
        g2.setColor((dx + dy) > ElectricPole.MAX_CABLE_LENGTH ? new Color(255, 0, 0, 180) : new Color(0, 0, 0, 180));
        g2.setStroke(new BasicStroke(3));
        int xStart = start.getXpos() * tileSize + tileSize / 2;
        int yStart = start.getYpos() * tileSize + tileSize / 2;
        int xTarget = gridX * tileSize + tileSize / 2;
        int yTarget = gridY * tileSize + tileSize / 2;
        g2.drawLine(xStart, yStart, xTarget, yTarget);
    }

    private void drawElectricConnections(Graphics2D g2, int tileSize) {
        for (Building b : metropolis.getGrilleManager().getBuildings()) {
            if (b instanceof ElectricPole p1) {
                for (ElectricPole p2 : p1.getConnectedPoles()) {
                    if (p1.getXpos() < p2.getXpos() || (p1.getXpos() == p2.getXpos() && p1.getYpos() < p2.getYpos())) {
                        drawCable(g2, tileSize, p1.getXpos(), p1.getYpos(), p2.getXpos(), p2.getYpos(), new Color(255, 255, 0, 60));
                    }
                }
            } else if (b instanceof ElectricalFactory factory) {
                for (ElectricPole pole : factory.getConnectedPoles()) {
                    drawCable(g2, tileSize, factory.getXpos(), factory.getYpos(), pole.getXpos(), pole.getYpos(), new Color(255, 140, 0, 180));
                }
            } else if (b instanceof PowerPlant plant) {
                for (ElectricPole pole : plant.getConnectedPoles()) {
                    drawCable(g2, tileSize, plant.getXpos(), plant.getYpos(), pole.getXpos(), pole.getYpos(), new Color(0, 255, 255, 180));
                }
            }
        }
    }

    private void drawCable(Graphics2D g2, int tileSize, int x1, int y1, int x2, int y2, Color color) {
        int cx1 = x1 * tileSize + tileSize / 2;
        int cy1 = y1 * tileSize + tileSize / 2;
        int cx2 = x2 * tileSize + tileSize / 2;
        int cy2 = y2 * tileSize + tileSize / 2;
        g2.setColor(color);
        g2.setStroke(new BasicStroke(3));
        g2.drawLine(cx1, cy1, cx2, cy2);
    }

    private void showButtons() {
        metropolis.getPlaceBuildingButton().setVisible(true);
        metropolis.getRoadButton().setVisible(true);
        metropolis.getCitizenManagerButton().setVisible(true);
        if (metropolis.getGrilleManager().isPrefecturePresent()) {
            metropolis.getAddCitizenButton().setVisible(true);
        } else {
            metropolis.getAddCitizenButton().setVisible(false);
        }
        metropolis.getZoneSelectionPanel().setVisible(true);
    }

    private void hideButtons() {
        metropolis.getPlaceBuildingButton().setVisible(false);
        metropolis.getRoadButton().setVisible(false);
        metropolis.getDestroyBuildingButton().setVisible(false);
        metropolis.getZoneSelectionPanel().setVisible(false);
        metropolis.getCitizenManagerButton().setVisible(false);
        metropolis.getAddCitizenButton().setVisible(false);
    }

    private void updateActionPanel() {
        if (ActionButton.isShown()) {
            ActionButton.update();
        }
    }
}
