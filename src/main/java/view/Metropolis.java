package main.java.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import main.java.GameEngine;
import main.java.model.Building.CompanyBuilding;
import main.java.model.Camera;
import main.java.model.GrilleManager;

public class Metropolis extends JFrame {
    private JLayeredPane layeredPane;
    private Screen screen;
    private GameEngine gameEngine;
    private Render render;
    private JPanel statMenu;
    private GrilleManager grilleManager;
    private Camera camera;
    private StatGeneralView statView;
    private JButton toggleTimerButton; // Bouton unique pour arrêter/relancer le timer
    private boolean isTimerRunning = false; // État du timer

    private Menu menu;

    private BuildingInfoPanel buildingInfoPanel;

    public Metropolis() {
        camera = new Camera(0, 0);
        layeredPane = new JLayeredPane();
        initGame();
        initWindow();
        initStatView();
        initTestBuilding();
        
    }

    private void initWindow() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setContentPane(layeredPane);
    
        GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
        setUndecorated(true);
        setSize(gd.getDisplayMode().getWidth(), gd.getDisplayMode().getHeight());
    
        screen = new Screen(this);
        screen.setOpaque(true);
        screen.setBounds(0, 0, getWidth(), getHeight());
        layeredPane.add(screen, JLayeredPane.DEFAULT_LAYER);

        menu = new Menu(this);
        
        render = new Render(this);
    
        // 🔥 Initialisation du panneau d'infos des bâtiments
        buildingInfoPanel = new BuildingInfoPanel();
        buildingInfoPanel.setVisible(false);
        layeredPane.add(buildingInfoPanel, JLayeredPane.PALETTE_LAYER); // Ajout dans une couche au-dessus du jeu

        // Création du bouton unique pour arrêter/relancer le timer
        toggleTimerButton = new JButton("Arrêter le Timer"); // Texte initial

        // Positionnement du bouton en bas au centre de l'écran
        int buttonWidth = 150;
        int buttonHeight = 30;
        int x = (getWidth() - buttonWidth) / 2;
        int y = getHeight() - buttonHeight - 20; // 20 pixels du bas

        toggleTimerButton.setBounds(x, y, buttonWidth, buttonHeight);

        // Masquer le bouton initialement
        toggleTimerButton.setVisible(false);

        // Ajout du bouton au layeredPane
        layeredPane.add(toggleTimerButton, JLayeredPane.PALETTE_LAYER);

        // Ajout de l'action au bouton
        toggleTimerButton.addActionListener(e -> toggleTimer());

        setVisible(true);
    }
    
    
    /**
     * Crée le panneau de statistiques semi-transparent :
     * - Sections économie/population/satisfaction/infrastructure
     * - Données liées aux managers via {@link GrilleManager}
     * - Positionné dans PALETTE_LAYER au-dessus du jeu
     */
    private void initStatView() {
        statView = new StatGeneralView(grilleManager);
        statView.setBounds(100, 100, 400, 500); // Positionnement personnalisable
        statView.setVisible(false);
        layeredPane.add(statView, JLayeredPane.PALETTE_LAYER);
    }

    private void initTestBuilding() {
    // Création d'un CompanyBuilding de test
    CompanyBuilding testBuilding = new CompanyBuilding(5, 5); // Position grille (5,5)
    
    // Configuration des propriétés
    testBuilding.setCostBuilding(5000);
    testBuilding.setHumanCapacity(50);
    testBuilding.setRevenue(2000);
    testBuilding.setOperationalCost(800);
    testBuilding.setAccesElectricity(true);
    testBuilding.setAccesWater(true);

    CompanyBuilding testBuilding2= new CompanyBuilding(20, 20); // Position grille (5,5)
    
    // Configuration des propriétés
    testBuilding2.setCostBuilding(2000);
    testBuilding2.setHumanCapacity(10);
    testBuilding2.setRevenue(500);
    testBuilding2.setOperationalCost(100);
    testBuilding2.setAccesElectricity(true);
    testBuilding2.setAccesWater(false);

    // Ajout direct à la liste
    grilleManager.getBuildings().add(testBuilding);
    grilleManager.getBuildings().add(testBuilding2);

}

    //sera utilisé à l'avenir
private JTextArea createNonFocusableTextArea(String text) {
    JTextArea textArea = new JTextArea(text);
    textArea.setEditable(false); // Empêche l'édition
    textArea.setFocusable(false); // Empêche le focus
    textArea.setOpaque(false);
    textArea.setForeground(Color.WHITE);
    textArea.setFont(new Font("Arial", Font.BOLD, 16));
    return textArea;
}
    //sera utilisé à l'avenir
    private JButton createNonFocusableButton(String text) {
        JButton button = new JButton(text);
        button.setFocusable(false); 
        return button;
    }
    /**
     * Bascule la visibilité du panneau de stats.
     * Replace le focus sur le jeu après l'action.
     */
    public void togglestatView() {
        statView.setVisible(!statView.isVisible());
        screen.requestFocusInWindow(); // Force le focus sur le Screen
        layeredPane.revalidate();
        layeredPane.repaint();
    }

    private void initGame() {
        grilleManager = new GrilleManager(this);
        gameEngine = new GameEngine(this);
    }

    /**
     * Méthode pour basculer l'état du timer (arrêter/relancer).
     */
    private void toggleTimer() {
        if (isTimerRunning) {
            grilleManager.stopTimeCycles(); // Arrêter le timer
            toggleTimerButton.setText("Relancer le Timer"); // Changer le texte du bouton
        } else {
            grilleManager.startTimeCycles(); // Relancer le timer
            toggleTimerButton.setText("Arrêter le Timer"); // Changer le texte du bouton
        }
        isTimerRunning = !isTimerRunning; // Inverser l'état du timer
    }

    /**
     * Affiche le bouton du timer.
     */
    public void showTimerButton() {
        toggleTimerButton.setVisible(true);
        layeredPane.revalidate();
        layeredPane.repaint();
    }

    /**
     * Masque le bouton du timer.
     */
    public void hideTimerButton() {
        toggleTimerButton.setVisible(false);
        layeredPane.revalidate();
        layeredPane.repaint();
    }

    public void startGame() {
        gameEngine.start();
    }

    public void startGame2() {
        grilleManager.startTimeCycles(); // Démarrer le cycle de temps
    }

    public void stopGame() {
        gameEngine.stop();
        grilleManager.stopTimeCycles();
    }

    public Render getRender() {
        return render;
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }
    
    public GrilleManager getGrilleManager() {
        return grilleManager;
    }
    
    public Camera getCamera() {
        return camera;
    }

    public Screen getScreen(){
        return screen;
    }
    public BuildingInfoPanel getBuildingInfoPanel() {
        return buildingInfoPanel;
    }
    
    


    public void refreshView() {
        // Rafraîchir l'affichage de la grille
        if (grilleManager != null) {
            grilleManager.refreshGrid();
        }
    
        // Rafraîchir l'affichage des statistiques
        if (statView != null) {
            statView.updateStats();
        }
    
        // Rafraîchir l'interface graphique
        layeredPane.revalidate();
        layeredPane.repaint();
    }
    
    public Menu getMenu() {
        return menu;
    }

    public static void main(String[] args) {
        Metropolis metropolis = new Metropolis();
        metropolis.screen.initInputs(); 
        metropolis.startGame();
    }
}