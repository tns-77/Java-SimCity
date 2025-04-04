package main.java.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;

import javax.swing.ImageIcon;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import main.java.GameEngine;

import main.java.controller.GridController;
import main.java.model.BuildingType;
import main.java.model.Building.CompanyBuilding;

import main.java.model.Camera;
import main.java.model.GrilleManager;
import main.java.model.PublicTransport;
import main.java.model.Building.House;



public class Metropolis extends JFrame {
    private JLayeredPane layeredPane;
    private Screen screen;
    private GameEngine gameEngine;
    private Render render;
    private JPanel statMenu;
    private GrilleManager grilleManager;
    private Camera camera;
    private StatGeneralView statView;

    private JButton placeBuildingButton ;
    private GridController gridController ;

    private JButton toggleTimerButton; // Bouton unique pour arrêter/relancer le timer
    private JButton advanceTimeButton;
    private boolean isTimerRunning = false; // État du timer

    private Menu menu;

    private BuildingInfoPanel buildingInfoPanel;

    private JButton roadButton;

    private ActionButton actionButton;

    private PublicTransport publicTransport;

    public Metropolis() {
        camera = new Camera(0, 0);
        layeredPane = new JLayeredPane();
        initGame();
        initWindow();
        initStatView();

        this.gridController = new GridController(grilleManager.getGrille(), grilleManager.getEconomy());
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

        placeBuildingButton = new JButton("Placer un bâtiment");
        placeBuildingButton.setFocusable(false);
        placeBuildingButton.setBounds(50, 50, 200, 50); 
        placeBuildingButton.setFocusable(false);
        
        placeBuildingButton.addActionListener(e -> {if (!grilleManager.isPlacingRoad()) {openBuildingSelector();}});   
        
        layeredPane.add(placeBuildingButton, JLayeredPane.PALETTE_LAYER);
        placeBuildingButton.setVisible(false);

        roadButton = new JButton();
        roadButton.setFocusable(false);
        roadButton.setBounds(50, 150, 50, 50);
        roadButton.setIcon(new ImageIcon(BuildingType.ROAD.getImagePath()));
        roadButton.addActionListener(e -> {if (grilleManager.getSelectedBuilding() == null) {grilleManager.setPlacingRoad(!grilleManager.isPlacingRoad());}});
        layeredPane.add(roadButton, JLayeredPane.PALETTE_LAYER);
        
        setVisible(true);

    
        //  Initialisation du panneau d'infos des bâtiments
        buildingInfoPanel = new BuildingInfoPanel();
        buildingInfoPanel.setVisible(false);
        layeredPane.add(buildingInfoPanel, JLayeredPane.PALETTE_LAYER); // Ajout dans une couche au-dessus du jeu

        // Création du bouton unique pour arrêter/relancer le timer
        toggleTimerButton = new JButton("Arrêter le Timer"); // Texte initial
        advanceTimeButton = new JButton("+ 1 jour");

         // Configuration des dimensions
         int buttonWidth = 150;
         int buttonHeight = 30;
         int gap = 20; // Espace entre les boutons
         int totalWidth = 2 * buttonWidth + gap;
         
         // Positionnement centré
         int x = (getWidth() - totalWidth) / 2;
         int y = getHeight() - buttonHeight - 20;
 
         toggleTimerButton.setBounds(x, y, buttonWidth, buttonHeight);
         advanceTimeButton.setBounds(x + buttonWidth + gap, y, buttonWidth, buttonHeight);
 
         // Masquage initial
         toggleTimerButton.setVisible(false);
         advanceTimeButton.setVisible(false);
 
         // Ajout au layeredPane
         layeredPane.add(toggleTimerButton, JLayeredPane.PALETTE_LAYER);
         layeredPane.add(advanceTimeButton, JLayeredPane.PALETTE_LAYER);
 
         // Actions
         toggleTimerButton.addActionListener(e -> toggleTimer());
         advanceTimeButton.addActionListener(e -> advanceTime(5)); // Avance de 5s


        actionButton = new ActionButton(this);
        layeredPane.add(ActionButton.getCompanyPanel(), JLayeredPane.PALETTE_LAYER);
        ActionButton.getCompanyPanel().setVisible(false);
        layeredPane.add(ActionButton.getResidentialPanel(), JLayeredPane.PALETTE_LAYER);
        ActionButton.getResidentialPanel().setVisible(false);
        layeredPane.add(ActionButton.getTransportPanel(), JLayeredPane.PALETTE_LAYER);
        ActionButton.getTransportPanel().setVisible(false);

        publicTransport = new PublicTransport(this);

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


    public GridController getGridController() {
        return gridController;
    }

    public void setGridController(GridController gridController) {
        this.gridController = gridController;
    }


    private void initGame() {
        grilleManager = new GrilleManager(this);
        gameEngine = new GameEngine(this);
    }

    private void openBuildingSelector() {
        BuildingSelectorDialog dialog = new BuildingSelectorDialog(this);
    }
    /**
     * Méthode pour basculer l'état du timer (arrêter/relancer).
     */
    private void toggleTimer() {
        if (isTimerRunning) {
            grilleManager.stopTimeCycles();
            toggleTimerButton.setText("Relancer le Timer");
            advanceTimeButton.setVisible(false); // Masquer le bouton +5s quand le timer s'arrête
        } else {
            grilleManager.startTimeCycles();
            toggleTimerButton.setText("Arrêter le Timer");
            advanceTimeButton.setVisible(true); // Afficher le bouton +5s quand le timer démarre
        }
        isTimerRunning = !isTimerRunning;
        repositionButtons(); // Recentrer les boutons
    }

    private void repositionButtons() {
        int buttonWidth = 150;
        int buttonHeight = 30;
        int gap = 20;
        int totalWidth = isTimerRunning ? (2 * buttonWidth + gap) : buttonWidth;
        
        int x = (getWidth() - totalWidth) / 2;
        int y = getHeight() - buttonHeight - 20;

        toggleTimerButton.setBounds(x, y, buttonWidth, buttonHeight);
        if (isTimerRunning) {
            advanceTimeButton.setBounds(x + buttonWidth + gap, y, buttonWidth, buttonHeight);
        }
    }

    private void advanceTime(int seconds) {
        // Implémentez la logique pour avancer le temps
        System.out.println("Avance le temps de " + seconds + " secondes");
        // Exemple : déclencher manuellement les actions du timer
        grilleManager.getGameTime().executeCycleActions2();
    }

    public void showTimerButtons() {
        toggleTimerButton.setVisible(true);
        if (isTimerRunning) {
            advanceTimeButton.setVisible(true);
        }
        repositionButtons();
        layeredPane.revalidate();
        layeredPane.repaint();
    }

    public void hideTimerButtons() {
        toggleTimerButton.setVisible(false);
        advanceTimeButton.setVisible(false);
        layeredPane.revalidate();
        layeredPane.repaint();
    }

    public void setTimerRunning(boolean running) {
        this.isTimerRunning = running;
        if (running) {
            toggleTimerButton.setText("Arrêter le Timer");
            advanceTimeButton.setVisible(true);
        } else {
            toggleTimerButton.setText("Relancer le Timer");
            advanceTimeButton.setVisible(false);
        }
        repositionButtons();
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

    public JButton getPlaceBuildingButton() {
        return placeBuildingButton;
    }

    
    public JButton getRoadButton() {
        return roadButton;
    }

    

    public static void main(String[] args) {
        Metropolis metropolis = new Metropolis();
        metropolis.screen.initInputs(); 
        metropolis.startGame();

        /*     Pour tester l'expansion des forêts
        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                metropolis.getGrilleManager().getGrille().expandForestBFS(); 
            }
        };
        timer.scheduleAtFixedRate(task, 0, 1000);
        */
    }



    
}