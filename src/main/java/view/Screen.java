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
    private Building trackedBuilding;

    public Screen(Metropolis metropolis) {
        this.metropolis = metropolis;
        setLayout(null);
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
        metropolis.getBuildingInfoPanel().updateInfo(building);
        metropolis.getBuildingInfoPanel().setVisible(true);
    
        updateBuildingInfoPosition(); // 🔥 Positionner immédiatement le panneau
    }
    

    public void hideBuildingInfo() {
        trackedBuilding = null;
        metropolis.getBuildingInfoPanel().setVisible(false);
    }

    private void updateBuildingInfoPosition() {
        if (trackedBuilding == null) return;
    
        int cameraX = metropolis.getCamera().getX();
        int cameraY = metropolis.getCamera().getY();
    
        // Calculer la position réelle du bâtiment en tenant compte de la caméra
        int screenX = trackedBuilding.getXpos() * metropolis.getGrilleManager().TILE_SIZE - cameraX;
        int screenY = trackedBuilding.getYpos() * metropolis.getGrilleManager().TILE_SIZE - cameraY;
    
        // 🔥 NE PAS limiter le panneau à la fenêtre pour qu’il puisse dépasser
        int panelX = screenX + 15; // 15px de décalage pour ne pas superposer au bâtiment
        int panelY = screenY - metropolis.getBuildingInfoPanel().getPreferredSize().height - 10;
    
        // Appliquer la nouvelle position
        metropolis.getBuildingInfoPanel().setBounds(panelX, panelY, 
            metropolis.getBuildingInfoPanel().getPreferredSize().width, 
            metropolis.getBuildingInfoPanel().getPreferredSize().height);
    
        // Mise à jour de l'affichage
        metropolis.getBuildingInfoPanel().revalidate();
        metropolis.getBuildingInfoPanel().repaint();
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
