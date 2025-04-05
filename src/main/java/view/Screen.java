package main.java.view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Toolkit;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.JPanel;
import main.java.controller.KeyboardListener;
import main.java.controller.MyMouseListener;
import main.java.model.Building.Building;
import main.java.model.ZoneStatistique;

public class Screen extends JPanel {
	
    private Metropolis metropolis;
    private Dimension size;
    private MyMouseListener myMouseListener;
    private KeyboardListener keyboardListener;
    private Building trackedBuilding;
    private boolean isSelectingZone = false;
    private String selectedZoneType = null;
    private int startX, startY, endX, endY;
    private ZoneStatistique hoveredZone = null;
    private boolean showZoneInfo = false;



    public Screen(Metropolis metropolis) {
        this.metropolis = metropolis;
        setLayout(null);
        setFocusable(true);
        requestFocus();
        setPanelSize();
    }

    /**
     * Initialise les entrées clavier et souris.
     */
    public void initInputs() {
        myMouseListener = new MyMouseListener(metropolis);
        keyboardListener = new KeyboardListener(metropolis);
        addMouseListener(myMouseListener);
        addMouseMotionListener(myMouseListener);
        addKeyListener(keyboardListener);
        addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseMoved(java.awt.event.MouseEvent e) {
                metropolis.getZoneSelectionController().updateMousePosition(e.getX(), e.getY());
                repaint(); // Redessine pour suivre la souris
            }
        });
        
        
    }

    public void showBuildingInfo(Building building) {
        trackedBuilding = building;
        metropolis.getBuildingInfoPanel().updateInfo(building);
        metropolis.getBuildingInfoPanel().setVisible(true);
        updateBuildingInfoPosition();

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                handleZoomWithKeys(e);
            }
        });
        requestFocus();
    }

    public void hideBuildingInfo() {
        trackedBuilding = null;
        metropolis.getBuildingInfoPanel().setVisible(false);
    }

    private void updateBuildingInfoPosition() {
        if (trackedBuilding == null) return;
    
        int cameraX = metropolis.getCamera().getX();
        int cameraY = metropolis.getCamera().getY();
    
        int screenX = trackedBuilding.getXpos() * metropolis.getGrilleManager().TILE_SIZE - cameraX;
        int screenY = trackedBuilding.getYpos() * metropolis.getGrilleManager().TILE_SIZE - cameraY;
    
        int panelX = screenX + 15;
        int panelY = screenY - metropolis.getBuildingInfoPanel().getPreferredSize().height - 10;
    
        metropolis.getBuildingInfoPanel().setBounds(panelX, panelY, 
            metropolis.getBuildingInfoPanel().getPreferredSize().width, 
            metropolis.getBuildingInfoPanel().getPreferredSize().height);
    
        metropolis.getBuildingInfoPanel().revalidate();
        metropolis.getBuildingInfoPanel().repaint();
    }

    public Building getTrackedBuilding() {
        return trackedBuilding;
    }

    /**
     * Gère le zoom à l'aide des touches 'I' et 'O'.
     * @param e L'événement de touche pressée
     */
    private void handleZoomWithKeys(KeyEvent e) {
        int keyCode = e.getKeyCode();

        if (keyCode == KeyEvent.VK_I) {
            metropolis.getCamera().zoomIn();
        } else if (keyCode == KeyEvent.VK_O) {
            metropolis.getCamera().zoomOut();
        }

        repaint();
    }

    /**
     * Définit la taille du panneau pour qu'il occupe tout l'écran.
     */
    private void setPanelSize() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        size = new Dimension(screenSize.width, screenSize.height);
        setMinimumSize(size);
        setPreferredSize(size);
        setMaximumSize(size);
    }

    public void activateZoneSelection(String zoneType) {
        isSelectingZone = true;
        selectedZoneType = zoneType;
    }

    
    

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        metropolis.getRender().render(g);
        updateBuildingInfoPosition();
    
        metropolis.getZoneSelectionController().render(g);
    }
    

    public int getWidth() {
        return size.width;
    }

    public int getHeight() {
        return size.height;
    }

    public void setHoveredZone(ZoneStatistique zone) {
        this.hoveredZone = zone;
    }
    
    public void setShowZoneInfo(boolean show) {
        this.showZoneInfo = show;
    }

    public boolean isShowZoneInfo() {
        return showZoneInfo;
    }

    public ZoneStatistique getHoveredZone() {
        return hoveredZone;
    }
    
}