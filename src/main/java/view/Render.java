package main.java.view;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.List;
import main.java.model.Building.Building;
import main.java.model.Building.ElectricPole;
import main.java.model.Building.ElectricalFactory;
import main.java.model.Building.PowerPlant;
import main.java.model.Building.Road;
import main.java.model.BuildingType;
import main.java.model.CaseType;
import main.java.model.GameConfig;
import main.java.model.GrilleManager;
import main.java.model.NaturalDisasterEvent;
import main.java.model.RoadGraph;
import main.java.model.ZoneStatistique;

public class Render {

    private Metropolis metropolis;

    public Render(Metropolis metropolis) {
        this.metropolis = metropolis;
    }

    public void render(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;

        if (GameStates.gameState == GameStates.GAME) {

            g2.setColor(Color.BLACK);
            g2.fillRect(0, 0, GrilleManager.WORLD_WIDTH, GrilleManager.WORLD_HEIGHT);
            g2.translate(-metropolis.getCamera().getX(), -metropolis.getCamera().getY());

            int tileSize = GrilleManager.TILE_SIZE;

            for (int i = 0; i < metropolis.getGrilleManager().getGrille().getWidth(); i++) {
                for (int j = 0; j < metropolis.getGrilleManager().getGrille().getHeight(); j++) {

                    CaseType caseType = metropolis.getGrilleManager().getGrille().getCase(i, j).getCaseType();
                    Image caseImage = caseType.getImage();
                    if (caseImage != null && caseType != CaseType.OCCUPIED) {
                        g2.drawImage(caseImage, i * tileSize, j * tileSize, tileSize, tileSize, null);
                    }

                    if (metropolis.getGrilleManager().getGrille().getCase(i, j).getBuildingType() == BuildingType.ROAD) {
                        Image roadImage = ((Road) metropolis.getGrilleManager().getGrille().getCase(i, j).getBuilding()).getImage();
                        g2.drawImage(roadImage, i * tileSize, j * tileSize, tileSize, tileSize, null);
                    }

                    if (metropolis.getGrilleManager().getGrille().getCase(i, j).hasNaturalDisaster()) {
                        NaturalDisasterEvent event = metropolis.getGrilleManager().getGrille().getCase(i, j).getNaturalDisaster();
                        if (event.isActive()) {
                            BufferedImage img = event.getCurrentFrame();
                            if (img != null) {
                                g2.drawImage(img, i * tileSize, j * tileSize, tileSize, tileSize, null);
                                event.updateAnimation();
                                //System.out.println("Image dessinée à (" + i + ", " + j + ")");
                            } else {
                                System.err.println("Image non chargée pour l'événement naturel.");
                            }
                        }
                    }

                }
            }

            for (Building bat : metropolis.getGrilleManager().getGrille().getBatiments()) {
                Image buildingImage = bat.getBuildingType().getImage();
                int sizeMultiplier = GameConfig.structureSizes.getOrDefault(bat.getBuildingType(), 1);
                int buildingSize = sizeMultiplier * tileSize;

                if (buildingImage != null) {
                    g2.drawImage(buildingImage, bat.getXpos() * tileSize, bat.getYpos() * tileSize, buildingSize, buildingSize, null);
                }
            }

            

            if (metropolis.getGrilleManager().getSelectedBuilding() != null) {
                BuildingType bat = metropolis.getGrilleManager().getCurrentBuildingType();
                Image img = metropolis.getGrilleManager().getCurrentBuildingType().getImage();
                int gridX = (metropolis.getScreen().getMyMouseListener().getMouseX() + metropolis.getCamera().getX()) / tileSize;
                int gridY = (metropolis.getScreen().getMyMouseListener().getMouseY() + metropolis.getCamera().getY()) / tileSize;
                
                int drawX = gridX * tileSize;
                int drawY = gridY * tileSize;
            
                g2.drawImage(img, drawX, drawY,   tileSize, tileSize, null);
            
                Color borderColor = Color.RED; // par défaut : hors zone
            
                for (ZoneStatistique zone : metropolis.getGrilleManager().getZones()) {

                    if (zone.contient(gridX, gridY)) {
                        if (zone.isCompatibleWith(bat)) {
                            borderColor = Color.BLUE;
                        } else {
                            borderColor = Color.ORANGE;
                        }
                        break;
                    }
                }
            
                g2.setColor(borderColor);
                g2.setStroke(new BasicStroke(3));
                g2.drawRect(drawX, drawY, tileSize , tileSize );
            }
            
            

            if (metropolis.getGrilleManager().isPlacingRoad()) {
                int gridX = (metropolis.getScreen().getMyMouseListener().getMouseX() + metropolis.getCamera().getX()) / tileSize;
                int gridY = (metropolis.getScreen().getMyMouseListener().getMouseY() + metropolis.getCamera().getY()) / tileSize;
                g2.drawImage(BuildingType.ROAD.getImage(), gridX * tileSize, gridY * tileSize, tileSize, tileSize, null);
            }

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
                    g2.setColor(new Color(zoneColor.getRed(), zoneColor.getGreen(), zoneColor.getBlue(), 40));
                    g2.fillRect(x, y, width, height);
                    g2.setColor(Color.WHITE);
                    g2.fillOval(x + width - 20, y + 5, 15, 15);
                    g2.setColor(Color.BLACK);
                    g2.drawString("i", x + width - 16, y + 17);
                    metropolis.getScreen().setHoveredZone(zone);
                }

                Stroke oldStroke = g2.getStroke();
                g2.setStroke(new BasicStroke(2.5f));
                g2.setColor(zoneColor);
                g2.drawRect(x, y, width, height);
                g2.setStroke(oldStroke);
            }

            if (metropolis.getScreen().isShowZoneInfo() && metropolis.getScreen().getHoveredZone() != null) {
                ZoneStatistique z = metropolis.getScreen().getHoveredZone();
                
                // Position du panneau d'infos (calculée à partir de la position de la zone et du TILE_SIZE)
                int infoX = z.getX() * tileSize;
                int infoY = z.getY() * tileSize - 90; // Ajustement vertical pour que le panneau apparaisse au-dessus
                int panelWidth = 220;  // Une largeur suffisante pour afficher tout le texte
                int panelHeight = 180; // Hauteur ajustée pour contenir tous les indicateurs
            
                // Dessin du fond du panneau avec une opacité légère
                g2.setColor(new Color(255, 255, 255, 230));
                g2.fillRoundRect(infoX, infoY, panelWidth, panelHeight, 10, 10);
                g2.setColor(Color.BLACK);
                g2.drawRoundRect(infoX, infoY, panelWidth, panelHeight, 10, 10);
            
                // Début de l'affichage des indicateurs avec un espacement vertical dynamique
                int lineY = infoY + 20;
                int lineHeight = 15; // espacement entre chaque ligne
            
                g2.drawString("Zone : " + z.getType(), infoX + 10, lineY);
                lineY += lineHeight;
                g2.drawString("Pollution : " + String.format("%.1f", z.getTauxPollution()), infoX + 10, lineY);
                lineY += lineHeight;
                g2.drawString("Criminalite : " + String.format("%.1f", z.getTauxCriminalite()), infoX + 10, lineY);
                lineY += lineHeight;
                g2.drawString("Satisfaction : " + String.format("%.1f", z.getTauxSatisfaction()), infoX + 10, lineY);
                lineY += lineHeight;
                g2.drawString("Densite : " + String.format("%.2f", (double) z.getDensite()), infoX + 10, lineY);
                lineY += lineHeight;
                g2.drawString("PIB : " + String.format("%.0f", z.getPib()), infoX + 10, lineY);
                lineY += lineHeight;
                g2.drawString("Dynamisme : " + String.format("%.2f", z.getIndiceDynamismeEconomique()), infoX + 10, lineY);
                lineY += lineHeight;
                g2.drawString("Bien-etre : " + String.format("%.2f", z.getIndiceBienEtre()), infoX + 10, lineY);
                lineY += lineHeight;
                g2.drawString("Impact eco : " + String.format("%.2f", z.getIndiceImpactEcologique()), infoX + 10, lineY);
                lineY += lineHeight;
                g2.drawString("Connectivite : " + String.format("%.2f", z.getIndiceConnectivite()), infoX + 10, lineY);
                lineY += lineHeight;
                g2.drawString("Securite : " + String.format("%.2f", z.getIndiceSecurite()), infoX + 10, lineY);
                lineY += lineHeight;
                g2.drawString("Relié au réseau électrique : " + (z.isAlimentee() ? "Oui" : "Non"), infoX + 10, lineY);
                lineY += lineHeight;
                g2.drawString("Demande totale : " + z.getTotalDemand() + " MW", infoX + 10, lineY);
                lineY += lineHeight;
                String pourcentageStr = String.format("%.0f%%", z.getPourcentageAlimentation() * 100);
                String fluxStr = String.format("%d MW", z.getFluxRecu());
                 // Dessin final
                g2.drawString("Alimentation : " + pourcentageStr + " | Flux reçu : " + fluxStr, infoX + 10, lineY);




            }
            

            if (metropolis.getGrilleManager().isBuildingOption()) {
                drawBuildingOption(g2);
            }

            Building selected = metropolis.getGrilleManager().getBatimentSelectionne();
            if (selected != null) {
                int radius = selected.getCoverage();
                int centerX = selected.getXpos() * tileSize + tileSize / 2;
                int centerY = selected.getYpos() * tileSize + tileSize / 2;
                g2.setColor(new Color(255, 0, 0, 60));
                g2.fillOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
            }
            if (metropolis.getScreen().getMyMouseListener().isDrawingCable() &&
                metropolis.getScreen().getMyMouseListener().getCableStartPole() != null) {
                int gridX = (metropolis.getScreen().getMyMouseListener().getMouseX() + metropolis.getCamera().getX()) / tileSize;
                int gridY = (metropolis.getScreen().getMyMouseListener().getMouseY() + metropolis.getCamera().getY()) / tileSize;

                    int dx = Math.abs(gridX - metropolis.getScreen().getMyMouseListener().getCableStartPole().getXpos());
                    int dy = Math.abs(gridY - metropolis.getScreen().getMyMouseListener().getCableStartPole().getYpos());
                    
                    if ((dx + dy) > ElectricPole.MAX_CABLE_LENGTH) {
                        g2.setColor(new Color(255, 0, 0, 180)); // rouge si distance trop grande
                    } else {
                        g2.setColor(new Color(0, 0, 0, 180)); // noir sinon
                    }
                                    g2.setStroke(new BasicStroke(3));


                int xStart = metropolis.getScreen().getMyMouseListener().getCableStartPole().getXpos() * tileSize + tileSize / 2;
                int yStart = metropolis.getScreen().getMyMouseListener().getCableStartPole().getYpos() * tileSize + tileSize / 2;

            
                int xTarget = gridX * tileSize + tileSize / 2;
                int yTarget = gridY * tileSize + tileSize / 2;

                // Dessin de la ligne
                g2.drawLine(xStart, yStart, xTarget, yTarget);
            } 

            metropolis.getPlaceBuildingButton().setVisible(true);
            metropolis.getRoadButton().setVisible(true);
            metropolis.getCitizenManagerButton().setVisible(true);
            metropolis.getAddCitizenButton().setVisible(true);

            if (ActionButton.isShown()) {
                ActionButton.update();
            }

        } else if (GameStates.gameState == GameStates.MENU) {
            metropolis.getMenu().render(g);
            metropolis.getPlaceBuildingButton().setVisible(false);
            metropolis.getRoadButton().setVisible(false);
            metropolis.getCitizenManagerButton().setVisible(false);
            metropolis.getAddCitizenButton().setVisible(false);
        } else if (GameStates.gameState == GameStates.OPTION) {
            // TODO: render options screen if needed
        }

        RoadGraph graph = new RoadGraph(metropolis.getGrilleManager().getGrille());

        if (graph.hasCycle()) {
            System.out.println("Cycle trouvé");
            List<Point> cycle = graph.getCyclePath();
            for (Point p : cycle) {
                System.out.println("(" + p.x + ", " + p.y + ")");
            }
        }


        drawElectricConnections(g2, 30);


    }

    private void drawBuildingOption(Graphics2D g) {
        Building selected = metropolis.getGrilleManager().getBatimentSelectionne();
        int x = selected.getXpos();
        int y = selected.getYpos();
        g.setColor(Color.lightGray);
        g.fillRect(x - 62, y - 65, 125, 35);
        g.setColor(Color.BLUE);
        g.fillRect(x - 57, y - 60, 25, 25);
        g.fillRect(x - 27, y - 60, 25, 25);
        g.fillRect(x + 3, y - 60, 25, 25);
        g.fillRect(x + 33, y - 60, 25, 25);
    }

    private void drawElectricConnections(Graphics2D g2, int tileSize) {
    for (Building b : metropolis.getGrilleManager().getBuildings()) {
        // Poteau ↔ Poteau
        if (b instanceof ElectricPole p1) {
            for (ElectricPole p2 : p1.getConnectedPoles()) {
                if (p1.getXpos() < p2.getXpos() || (p1.getXpos() == p2.getXpos() && p1.getYpos() < p2.getYpos())) {
                    drawCable(g2, tileSize, p1.getXpos(), p1.getYpos(), p2.getXpos(), p2.getYpos(), new Color(255, 255, 0, 60));
                }
            }
        }

        // Factory ↔ Poteau
        else if (b instanceof ElectricalFactory factory) {
            for (ElectricPole pole : factory.getConnectedPoles()) {
                drawCable(g2, tileSize, factory.getXpos(), factory.getYpos(), pole.getXpos(), pole.getYpos(), new Color(255, 140, 0, 180));
            }
        }

        // Centrale ↔ Poteau
        else if (b instanceof PowerPlant plant) {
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

    
}
