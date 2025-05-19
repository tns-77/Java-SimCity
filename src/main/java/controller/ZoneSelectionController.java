package main.java.controller;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import main.java.model.CaseType;
import main.java.model.ZoneStatistique;
import main.java.view.AlertMessage;
import main.java.view.Metropolis;

public class ZoneSelectionController extends MouseAdapter {

    private final Metropolis metropolis;
    private boolean isActive = false;
    private String zoneType;

    private int startTileX = -1, startTileY = -1;
    private int currentTileX = -1, currentTileY = -1;
    

    

    public ZoneSelectionController(Metropolis metropolis) {
        this.metropolis = metropolis;
        

    }

    public void activatezone(String zoneType) {
        this.zoneType = zoneType;
        this.isActive = true;
        this.startTileX = -1;
        this.startTileY = -1;
        this.currentTileX = -1;
        this.currentTileY = -1;
       
    }

    public void deactivate() {
        isActive = false;
        zoneType = null;
        startTileX = startTileY = currentTileX = currentTileY = -1;
    }

    public boolean isActive() {
        return isActive;
    }

    @Override
public void mousePressed(MouseEvent e) {
    if (!isActive) return;

    int tileSize = metropolis.getGrilleManager().TILE_SIZE;
    int worldX = e.getX() + metropolis.getCamera().getX();
    int worldY = e.getY() + metropolis.getCamera().getY();
    int tileX = worldX / tileSize;
    int tileY = worldY / tileSize;

    if (startTileX == -1 && startTileY == -1) {
        startTileX = tileX;
        startTileY = tileY;
    } else {
        int minX    = Math.min(startTileX, tileX);
        int minY    = Math.min(startTileY, tileY);
        int width   = Math.abs(tileX - startTileX) + 1;
        int height  = Math.abs(tileY - startTileY) + 1;

        int maxCols = metropolis.getGrilleManager().getGrille().getWidth();   // ou getCols()
        int maxRows = metropolis.getGrilleManager().getGrille().getHeight();  // ou getRows()
        if (minX < 0 || minY < 0 || minX + width > maxCols || minY + height > maxRows) {
            AlertMessage.show("La zone doit rester entièrement à l'intérieur de la carte.", metropolis);
            startTileX = startTileY = currentTileX = currentTileY = -1;
            return;
        }
        ZoneStatistique nouvelleZone = new ZoneStatistique(minX, minY, width, height, zoneType);
        int tailleAvant = metropolis.getGrilleManager().getZones().size();
        metropolis.getGrilleManager().ajouterZone(nouvelleZone);
        int tailleApres = metropolis.getGrilleManager().getZones().size();
        metropolis.getGrilleManager().setGrapheElectricNeedsUpdate(true);

        if (tailleAvant != tailleApres) {
            deactivate();
            // metropolis.getScreen().repaint();
            for (int i = minX; i < minX + width; i++) {
                for (int j = minY; j < minY + height; j++) {
                    metropolis.getGrilleManager().getGrille().setTypeCase(i, j, CaseType.CLEARED);
                }
            }
        }
    }
}


    public void updateMousePosition(int screenX, int screenY) {
        if (!isActive) return;

        int worldX = screenX + metropolis.getCamera().getX();
        int worldY = screenY + metropolis.getCamera().getY();
        int tileSize = metropolis.getGrilleManager().TILE_SIZE;

        currentTileX = worldX / tileSize;
        currentTileY = worldY / tileSize;
    }

    public void render(Graphics g) {
        if (!isActive || startTileX == -1 || currentTileX == -1) return;
    
        int tileSize = metropolis.getGrilleManager().TILE_SIZE;
    
        int minX = Math.min(startTileX, currentTileX);
        int minY = Math.min(startTileY, currentTileY);
        int width = Math.abs(currentTileX - startTileX) + 1;
        int height = Math.abs(currentTileY - startTileY) + 1;
    
        //  Choix de la couleur selon le type de zone
        Color zoneColor = getZoneColor(zoneType);
        g.setColor(new Color(zoneColor.getRed(), zoneColor.getGreen(), zoneColor.getBlue(), 100)); // couleur semi-transparente
    
        g.fillRect(minX * tileSize,
           minY * tileSize,
           width * tileSize,
           height * tileSize);

    }

    private Color getZoneColor(String type) {
        if (type == null) return Color.GRAY;
    
        return switch (type.toUpperCase()) {
            case "RESIDENTIEL" -> Color.GREEN;
            case "INDUSTRIEL"  -> Color.ORANGE;
            case "COMMERCIAL"  -> Color.BLUE;
            case "AFFAIRES"     -> Color.MAGENTA;
            default            -> Color.GRAY;
        };
    }
    
    
}
