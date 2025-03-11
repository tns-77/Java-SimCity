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

    public void showBuildingInfo(Building building, int mouseX, int mouseY) {
        // Conversion coordonnées monde -> écran
        int screenX = mouseX - metropolis.getCamera().getX();
        int screenY = mouseY - metropolis.getCamera().getY();
        
        buildingInfoPanel.setBounds(
            screenX + 15, // Décalage pour ne pas couvrir la souris
            screenY + 15,
            buildingInfoPanel.getPreferredSize().width,
            buildingInfoPanel.getPreferredSize().height
        );
        buildingInfoPanel.updateInfo(building);
        buildingInfoPanel.setVisible(true);
    }

    public void hideBuildingInfo() {
        buildingInfoPanel.setVisible(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        metropolis.getRender().render(g); 
        if(buildingInfoPanel.isVisible()) {
            buildingInfoPanel.paint(g); 
        }
    }

    public int getWidth() {
        return size.width;
    }

    public int getHeight() {
        return size.height;
    }
}
