package main.java.view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Toolkit;
import javax.swing.JPanel;
import main.java.controller.KeyboardListener;
import main.java.controller.MyMouseListener;
import main.java.model.Building.Building;

public class Screen extends JPanel {
    
    private Metropolis metropolis;
    private Dimension size;
    private MyMouseListener myMouseListener;
    private KeyboardListener keyboardListener;
    private final BuildingInfoPanel buildingInfoPanel;
    private Building trackedBuilding;

    public Screen(Metropolis metropolis) {
        this.metropolis = metropolis;
        this.buildingInfoPanel = new BuildingInfoPanel();
        buildingInfoPanel.setVisible(false);
        setLayout(null); 
        add(buildingInfoPanel);
        setFocusable(true);
        setPanelSize();
        requestFocus();
    }

    public void initInputs() {
        myMouseListener = new MyMouseListener(metropolis);
        keyboardListener = new KeyboardListener(metropolis);

        addMouseListener(myMouseListener);
        addMouseMotionListener(myMouseListener);
        addKeyListener(keyboardListener);
        requestFocus();
    }
    
    private void setPanelSize() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        size = new Dimension(screenSize.width, screenSize.height);
        setMinimumSize(size);
        setPreferredSize(size);
        setMaximumSize(size);
    }

    public void showBuildingInfo(Building building) {
        trackedBuilding = building;
        buildingInfoPanel.updateInfo(building);
        buildingInfoPanel.setVisible(true);
        updateBuildingInfoPosition();
    }

    public void hideBuildingInfo() {
        trackedBuilding = null;
        buildingInfoPanel.setVisible(false);
    }

    private void updateBuildingInfoPosition() {
        if (trackedBuilding == null) return;
        
        int worldX = trackedBuilding.getXpos() * metropolis.getGrilleManager().TILE_SIZE;
        int worldY = trackedBuilding.getYpos() * metropolis.getGrilleManager().TILE_SIZE;
        
        // Conversion monde -> écran (ajustement du panneau pour qu'il suive la caméra)
        int screenX = worldX - metropolis.getCamera().getX();
        int screenY = worldY - metropolis.getCamera().getY();
        
        // Ajustement : Ajouter la translation appliquée dans Render
        screenX += getX(); // Décalage lié à JPanel
        screenY += getY();
        
        // Vérifier et ajuster la position du panneau pour éviter le dépassement des bords
        int panelX = Math.max(0, Math.min(screenX + 15, getWidth() - buildingInfoPanel.getPreferredSize().width));
        int panelY = Math.max(0, Math.min(screenY - buildingInfoPanel.getPreferredSize().height - 10, getHeight() - buildingInfoPanel.getPreferredSize().height));
        
        buildingInfoPanel.setBounds(
            panelX,
            panelY,
            buildingInfoPanel.getPreferredSize().width,
            buildingInfoPanel.getPreferredSize().height
        );
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        metropolis.getRender().render(g); 
        updateBuildingInfoPosition(); // Met à jour dynamiquement la position en fonction de la caméra
    }
}