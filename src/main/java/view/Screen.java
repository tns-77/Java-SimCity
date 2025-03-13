package main.java.view;

import java.awt.Graphics;
import javax.swing.JPanel;
import main.java.controller.KeyboardListener;
import main.java.controller.MyMouseListener;
import main.java.model.Building.Building;

public class Screen extends JPanel {

    private Metropolis metropolis;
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
        requestFocus();
    }

    public void initInputs() {
        myMouseListener = new MyMouseListener(metropolis);
        keyboardListener = new KeyboardListener(metropolis);

        addMouseListener(myMouseListener);
        addMouseMotionListener(myMouseListener);
        addKeyListener(keyboardListener);
    }

    public void showBuildingInfo(Building building) {
        trackedBuilding = building;
        buildingInfoPanel.updateInfo(building);
        buildingInfoPanel.setVisible(true);
    
        // Supprimer puis réajouter le panneau pour s'assurer que Swing rafraîchit tout
        remove(buildingInfoPanel);
    
        int screenX = trackedBuilding.getXpos() * metropolis.getGrilleManager().TILE_SIZE;
        int screenY = trackedBuilding.getYpos() * metropolis.getGrilleManager().TILE_SIZE;
    
        int panelX = Math.max(0, Math.min(screenX + 15, getWidth() - buildingInfoPanel.getPreferredSize().width));
        int panelY = Math.max(0, Math.min(screenY - buildingInfoPanel.getPreferredSize().height - 10, getHeight() - buildingInfoPanel.getPreferredSize().height));
    
        buildingInfoPanel.setBounds(panelX, panelY, buildingInfoPanel.getPreferredSize().width, buildingInfoPanel.getPreferredSize().height);
    
        add(buildingInfoPanel); // 🔥 Réajoute le panneau pour forcer la mise à jour
        revalidate();
        repaint();
    }

    public void hideBuildingInfo() {
        trackedBuilding = null;
        buildingInfoPanel.setVisible(false);
    }

    private void updateBuildingInfoPosition() {
        if (trackedBuilding == null) return;

        int screenX = trackedBuilding.getXpos() * metropolis.getGrilleManager().TILE_SIZE;
        int screenY = trackedBuilding.getYpos() * metropolis.getGrilleManager().TILE_SIZE;

        int panelX = Math.max(0, Math.min(screenX + 15, getWidth() - buildingInfoPanel.getPreferredSize().width));
        int panelY = Math.max(0, Math.min(screenY - buildingInfoPanel.getPreferredSize().height - 10, getHeight() - buildingInfoPanel.getPreferredSize().height));

        buildingInfoPanel.setBounds(panelX, panelY, buildingInfoPanel.getPreferredSize().width, buildingInfoPanel.getPreferredSize().height);
    }

    public Building getTrackedBuilding() {
        return trackedBuilding;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        metropolis.getRender().render(g);
        updateBuildingInfoPosition();
    }
}
