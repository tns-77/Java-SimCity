package main.java.view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Toolkit;
import javax.swing.JPanel;
import main.java.controller.KeyboardListener;
import main.java.controller.MyMouseListener;
import main.java.model.Building.Building;
import main.java.model.GrilleManager;
import main.java.model.ZoneStatistique;

/**
 * Classe représentant l'écran principal de l'application, responsable
 * du rendu graphique et de la gestion des interactions utilisateur 
 * (clavier et souris).
 * <p>
 * Cette classe étend JPanel et affiche  les éléments
 * liés comme les bâtiments, les zones statistiques et les informations
 * sur les bâtiments.
 * Elle gère également la sélection de zones et le suivi d'un bâtiment.
 * </p>
 */
public class Screen extends JPanel {

    private Metropolis metropolis;
    private Dimension size;
    private MyMouseListener myMouseListener;
    private KeyboardListener keyboardListener;
    private Building trackedBuilding;
    private static final int UI_PANEL_WIDTH = 300; // Largeur panel boutons

    private boolean isSelectingZone = false;
    private String selectedZoneType = null;
    private int startX, startY, endX, endY;

    private ZoneStatistique hoveredZone = null;
    private boolean showZoneInfo = false;

    /**
     * Constructeur de l'écran principal.
     * Initialise Metropolis associée et configure le layout et le focus.
     * 
     * @param metropolis Instance de Metropolis à afficher et contrôler.
     */
    public Screen(Metropolis metropolis) {
        this.metropolis = metropolis;
        setLayout(null);
        setFocusable(true);
        requestFocus();
        setPanelSize();
    }

    /**
     * Initialise les gestionnaires d'événements souris et clavier,
     * et ajoute les listeners correspondants à ce JPanel.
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
                myMouseListener.setMouseX(e.getX());
                myMouseListener.setMouseY(e.getY());

            }
        });
    }

    /**
     * Affiche les informations détaillées du bâtiment donné dans le panneau
     * d'information et le rend visible.
     * 
     * @param building Bâtiment à suivre et afficher.
     */
    public void showBuildingInfo(Building building) {
        trackedBuilding = building;
        metropolis.getBuildingInfoPanel().updateInfo(building);
        metropolis.getBuildingInfoPanel().setVisible(true);
        updateBuildingInfoPosition();

        requestFocus();
    }

    /**
     * Cache le panneau d'information du bâtiment suivi, s'il y en a un.
     */
    public void hideBuildingInfo() {
        trackedBuilding = null;
        metropolis.getBuildingInfoPanel().setVisible(false);
    }

    /**
     * Met à jour la position du panneau d'information du bâtiment suivi
     * pour qu'il suive visuellement le bâtiment dans l'affichage.
     */
    private void updateBuildingInfoPosition() {
        if (trackedBuilding == null) return;

        int cameraX = metropolis.getCamera().getX();
        int cameraY = metropolis.getCamera().getY();

        int screenX = trackedBuilding.getXpos() * GrilleManager.TILE_SIZE - cameraX;
        int screenY = trackedBuilding.getYpos() * GrilleManager.TILE_SIZE - cameraY;

        int panelX = screenX + 15;
        int panelY = screenY - metropolis.getBuildingInfoPanel().getPreferredSize().height - 10;

        metropolis.getBuildingInfoPanel().setBounds(panelX, panelY,
                metropolis.getBuildingInfoPanel().getPreferredSize().width,
                metropolis.getBuildingInfoPanel().getPreferredSize().height);

        metropolis.getBuildingInfoPanel().revalidate();
        metropolis.getBuildingInfoPanel().repaint();
    }

    /**
     * Définit la taille du JPanel en fonction de la taille de l'écran.
     * Cette taille sera utilisée comme taille minimum, préférée et maximale.
     */
    private void setPanelSize() {
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        size = new Dimension(screenSize.width, screenSize.height);
        setMinimumSize(size);
        setPreferredSize(size);
        setMaximumSize(size);
    }

    /**
     * Méthode de rendu appelée automatiquement par Swing.
     * Appelle le rendu de Metropolis et des contrôleurs associés.
     * 
     * @param g Le contexte graphique dans lequel dessiner.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        metropolis.getRender().render(g);
        updateBuildingInfoPosition();
        metropolis.getZoneSelectionController().render(g);
    }

    /**
     * Retourne la largeur du panneau.
     * 
     * @return largeur en pixels.
     */
    public int getWidth() {
        return size.width;
    }

    /**
     * Retourne la hauteur du panneau.
     * 
     * @return hauteur en pixels.
     */
    public int getHeight() {
        return size.height;
    }

    /**
     * Retourne le bâtiment actuellement suivi (affiché dans le panneau d'info).
     * 
     * @return bâtiment suivi, ou null si aucun.
     */
    public Building getTrackedBuilding() {
        return trackedBuilding;
    }

    /**
     * Retourne l'objet gestionnaire des événements souris.
     * 
     * @return instance de MyMouseListener attachée.
     */
    public MyMouseListener getMyMouseListener() {
        return myMouseListener;
    }

    /**
     * Active le mode de sélection de zone de type donné.
     * 
     * @param zoneType Type de zone à sélectionner (exemple : résidentielle).
     */
    public void activateZoneSelection(String zoneType) {
        isSelectingZone = true;
        selectedZoneType = zoneType;
    }

    /**
     * Définit la zone actuellement survolée.
     * 
     * @param zone Zone statistique survolée.
     */
    public void setHoveredZone(ZoneStatistique zone) {
        this.hoveredZone = zone;
    }

    /**
     * Définit si les informations de la zone survolée doivent être affichées.
     * 
     * @param show true pour afficher les infos, false sinon.
     */
    public void setShowZoneInfo(boolean show) {
        this.showZoneInfo = show;
    }

    /**
     * Indique si les informations de la zone survolée sont affichées.
     * 
     * @return true si affichées, false sinon.
     */
    public boolean isShowZoneInfo() {
        return showZoneInfo;
    }

    /**
     * Retourne la zone actuellement survolée par la souris.
     * 
     * @return zone statistique survolée, ou null.
     */
    public ZoneStatistique getHoveredZone() {
        return hoveredZone;
    }
}
