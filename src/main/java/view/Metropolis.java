package main.java.view;

import java.awt.Image;
import java.io.File;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLayeredPane;
import main.java.GameEngine;
import main.java.controller.GridController;
import main.java.controller.ZoneSelectionController;
import main.java.model.BuildingType;
import main.java.model.Camera;
import main.java.model.Constants;
import main.java.model.GrilleManager;
import main.java.model.PublicTransport;

/**
 * Metropolis est la fenêtre principale du jeu, responsable de l'initialisation et de la gestion
 * de l'interface utilisateur. Cette classe étend JFrame et organise :
 * <ul>
 *   <li>La création et le positionnement des panneaux de jeu et de menu.</li>
 *   <li>La configuration des contrôleurs (grille, zone, transport).</li>
 *   <li>Les boutons d'action (placement, destruction, transport, timer).</li>
 *   <li>La boucle de jeu via GameEngine et les cycles de temps.</li>
 * </ul>
 * <p>
 * Elle charge également les ressources graphiques (images de bâtiments), gère
 * l'affichage des informations contextuelles (info bâtiment, statistiques, sélection),
 * et propose des méthodes pour démarrer, arrêter et actualiser le jeu.
 * </p>
 */


public class Metropolis extends JFrame {

    private JLayeredPane layeredPane;          // Conteneur multi-couches
    private Screen screen;                     // Panneau principal de rendu
    private GameEngine gameEngine;             // Moteur de jeu
    private Render render;                     // Composant de dessin
    private GrilleManager grilleManager;       // Gestionnaire de la grille de jeu
    private Camera camera;                     // Caméra virtuelle
    private StatGeneralView statView;         // Vue des statistiques

    private ZoneSelectionPanel zoneSelectionPanel;
    private ZoneSelectionController zoneSelectionController;

    private JButton placeBuildingButton;
    private JButton destroyBuildingButton ;
    private JButton toggleTimerButton;
    private JButton advanceTimeButton;
    private boolean isTimerRunning = false;
    private GridController gridController ;

    private Menu menu;
    private BuildingInfoPanel buildingInfoPanel;

    private JButton roadButton;
    private JButton citizenManagerButton;
    private JButton addCitizenButton;
    private ActionButton actionButton;

    private PublicTransport publicTransport;

    public Sound music = new Sound() ;
    public Sound soundEffect = new Sound() ;

    private boolean destructionMode ;

    /**
     * Constructeur de la fenêtre Metropolis.
     * Initialise la caméra, le gestionnaire de grille, le moteur, puis construit
     * l'interface (fenêtre, panneaux, boutons, contrôleurs).
     */
    public Metropolis() {
        camera = new Camera(0, 0);
        layeredPane = new JLayeredPane();
        initGame();
        initWindow();
 // ➀ : Écoute le redimensionnement de la fenêtre
        this.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
                public void componentResized(java.awt.event.ComponentEvent e) {
                    adaptToWindowSize();
                }
        });    
        initStatView();
        this.gridController = new GridController(grilleManager.getGrille(), grilleManager.getEconomy());
        destructionMode = false ;
    }

    /**
     * Initialise la fenêtre pleine écran sans bordure, les panneaux et les boutons.
     */
    private void initWindow() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setContentPane(layeredPane);

        setSize(1200, 700); 
        setLocationRelativeTo(null); // centre la fenêtre

        screen = new Screen(this);
        screen.setOpaque(true);
        screen.setSize((int)(getWidth() * 0.8), (int)(getHeight() * 0.8));
        layeredPane.add(screen, JLayeredPane.DEFAULT_LAYER);

        render = new Render(this);
        menu = new Menu(this);

        // === Panneau info bâtiment ===
        buildingInfoPanel = new BuildingInfoPanel();
        buildingInfoPanel.setVisible(false);
        layeredPane.add(buildingInfoPanel, JLayeredPane.PALETTE_LAYER);

        // === Panneau sélection de zone ===
        zoneSelectionPanel = new ZoneSelectionPanel(this);
        zoneSelectionPanel.setBounds(400, 600 , 480, 35);
        layeredPane.add(zoneSelectionPanel, JLayeredPane.PALETTE_LAYER);

        zoneSelectionController = new ZoneSelectionController(this);
        screen.addMouseListener(zoneSelectionController);

        // === Bouton placement bâtiment ===
        placeBuildingButton = new JButton();
        placeBuildingButton.setFocusable(false);
        //placeBuildingButton.setBounds(50, 50, 50, 50); 
        ImageIcon icon1 = new ImageIcon(BuildingType.PRISON.getImagePath());
        Image scaledImage1 = icon1.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        placeBuildingButton.setIcon(new ImageIcon(scaledImage1));
        
        placeBuildingButton.addActionListener(e -> {if (!grilleManager.isPlacingRoad()) {openBuildingSelector();}});
        
        
        
        layeredPane.add(placeBuildingButton, JLayeredPane.PALETTE_LAYER);
        placeBuildingButton.setVisible(false);


        destroyBuildingButton = new JButton();
        destroyBuildingButton.setFocusable(false);
        ImageIcon icon2 = new ImageIcon(Metropolis.findValidPath("asset/V1/demolish.png"));
        Image scaledImage2 = icon2.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        destroyBuildingButton.setIcon(new ImageIcon(scaledImage2));
       // destroyBuildingButton.setBounds(120,50,50,50);
        destroyBuildingButton.addActionListener(e ->{
            destructionMode = true ;
            AlertMessage.showAlert("Warning : Destruction Mode !", this);
        });

        layeredPane.add(destroyBuildingButton, JLayeredPane.PALETTE_LAYER);


        roadButton = new JButton();
        roadButton.setFocusable(false);
       // roadButton.setBounds(50, 120, 50, 50);
        roadButton.setIcon(new ImageIcon(BuildingType.ROAD.getImagePath()));
        roadButton.addActionListener(e -> {if (grilleManager.getSelectedBuilding() == null) {grilleManager.setPlacingRoad(!grilleManager.isPlacingRoad());}});
        layeredPane.add(roadButton, JLayeredPane.PALETTE_LAYER);
        
        // setVisible(true);

        addCitizenButton = new JButton();
        addCitizenButton.setFocusable(false);
       // addCitizenButton.setBounds(0, (int)(getHeight()*0.1) ,(int) (getWidth()*0.5), 10); 
        ImageIcon icon4 = new ImageIcon(BuildingType.HOUSE.getImagePath());
        Image scaledImage4 = icon4.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        addCitizenButton.setIcon(new ImageIcon(scaledImage4));
        
        addCitizenButton.addActionListener(e -> grilleManager.addCitizen());
        layeredPane.add(addCitizenButton, JLayeredPane.PALETTE_LAYER);
        addCitizenButton.setVisible(false);

        citizenManagerButton = new JButton();
        citizenManagerButton.setFocusable(false);
       // citizenManagerButton.setBounds(getWidth() - 100 - 50, 50, 50, 50); 
        ImageIcon icon3 = new ImageIcon(BuildingType.HOUSE.getImagePath());
        Image scaledImage3 = icon3.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        citizenManagerButton.setIcon(new ImageIcon(scaledImage3));
        
        citizenManagerButton.addActionListener(e -> {if (!grilleManager.isPlacingRoad() && grilleManager.getSelectedBuilding() == null) {openCitizenManagerDialog();}});
        layeredPane.add(citizenManagerButton, JLayeredPane.PALETTE_LAYER);
        citizenManagerButton.setVisible(false);

    
        //  Initialisation du panneau d'infos des bâtiments
        buildingInfoPanel = new BuildingInfoPanel();
        buildingInfoPanel.setVisible(false);
        layeredPane.add(buildingInfoPanel, JLayeredPane.PALETTE_LAYER); // Ajout dans une couche au-dessus du jeu

        // Création du bouton unique pour arrêter/relancer le timer
        toggleTimerButton = new JButton("Arrêter le Timer"); // Texte initial
        advanceTimeButton = new JButton("+ 1 jour");

        int buttonWidth = 150;
        int buttonHeight = 30;
        int gap = 20;
        int totalWidth = 2 * buttonWidth + gap;
        int x = (getWidth() - totalWidth) / 2;
        int y = getHeight() - buttonHeight - 20;

       // toggleTimerButton.setBounds(x, y, buttonWidth, buttonHeight);
        //advanceTimeButton.setBounds(x + buttonWidth + gap, y, buttonWidth, buttonHeight);
        toggleTimerButton.setVisible(false);
        advanceTimeButton.setVisible(false);

        toggleTimerButton.addActionListener(e -> toggleTimer());
        advanceTimeButton.addActionListener(e -> advanceTime(5));

        layeredPane.add(toggleTimerButton, JLayeredPane.PALETTE_LAYER);
        layeredPane.add(advanceTimeButton, JLayeredPane.PALETTE_LAYER);


        actionButton = new ActionButton(this);
        layeredPane.add(ActionButton.getCompanyPanel(), JLayeredPane.PALETTE_LAYER);
        ActionButton.getCompanyPanel().setVisible(false);
        layeredPane.add(ActionButton.getResidentialPanel(), JLayeredPane.PALETTE_LAYER);
        ActionButton.getResidentialPanel().setVisible(false);
        layeredPane.add(ActionButton.getTransportPanel(), JLayeredPane.PALETTE_LAYER);
        ActionButton.getTransportPanel().setVisible(false);

        publicTransport = new PublicTransport(this);

        setVisible(true);
        adaptToWindowSize();

    }

    private void initStatView() {
        statView = new StatGeneralView(grilleManager);
        statView.setBounds(100, 100, 400, 500);
        statView.setVisible(false);
        layeredPane.add(statView, JLayeredPane.PALETTE_LAYER);
    }



    /**
     * Instancie le gestionnaire de grille et le moteur de jeu.
     */
    private void initGame() {
        grilleManager = new GrilleManager(this);
        gameEngine = new GameEngine(this);
        
    }

    private void openBuildingSelector() {
        new BuildingSelectorDialog(this);
    }

    public void openCitizenManagerDialog() {
        new CitizenManagerDialog(this) ;
    }


    public boolean isDestructionMode ()
    {
        return destructionMode ;
    }

    public void setDestructionMode (Boolean destructionMode)
    {
        this.destructionMode = destructionMode ;
    }

    public JButton getCitizenManagerButton() {
        return citizenManagerButton;
    }

    public JButton getAddCitizenButton() {
        return addCitizenButton;
    }

    private void toggleTimer() {
        if (isTimerRunning) {
            grilleManager.stopTimeCycles();
            toggleTimerButton.setText("Relancer le Timer");
            advanceTimeButton.setVisible(false);
        } else {
            grilleManager.startTimeCycles();
            toggleTimerButton.setText("Arrêter le Timer");
            advanceTimeButton.setVisible(true);
        }
        isTimerRunning = !isTimerRunning;
        repositionButtons();
    }

    private void advanceTime(int seconds) {
        System.out.println("Avance le temps de " + seconds + " secondes");
        grilleManager.getGameTime().executeCycleActions2();
    }

    private void repositionButtons() {
        int buttonWidth = 150;
        int buttonHeight = 30;
        int gap = 20;
        int totalWidth = isTimerRunning ? (2 * buttonWidth + gap) : buttonWidth;

        int x = (getWidth() - totalWidth) / 2;
        int y = getHeight() - buttonHeight - 20;

        toggleTimerButton.setBounds(560, 560 , buttonWidth, buttonHeight);
        if (isTimerRunning) {
            advanceTimeButton.setBounds(400, 560 , buttonWidth, buttonHeight);
        }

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
        toggleTimerButton.setText(running ? "Arrêter le Timer" : "Relancer le Timer");
        advanceTimeButton.setVisible(running);
        repositionButtons();
    }

    public void refreshView() {
        if (grilleManager != null) {
            grilleManager.refreshGrid();
        }
        if (statView != null) {
            statView.updateStats();
        }
        layeredPane.revalidate();
        layeredPane.repaint();
    }

    public static String findValidPath(String path)
    {
        for (String pre : Constants.PATH_PREFIXES)
        {
            String fullPath = pre+path ;
            File file = new File(fullPath);
            if (file.exists())
            {
                return fullPath ;
            }
        }
        return null ;
    }


    public void togglestatView() {
        statView.setVisible(!statView.isVisible());
        screen.requestFocusInWindow();
        layeredPane.revalidate();
        layeredPane.repaint();
    }

    // Getters
    public GameEngine getGameEngine() { return gameEngine; }
    public Render getRender() { return render; }
    public GrilleManager getGrilleManager() { return grilleManager; }
    public Camera getCamera() { return camera; }
    public Screen getScreen() { return screen; }
    public Menu getMenu() { return menu; }
    public BuildingInfoPanel getBuildingInfoPanel() { return buildingInfoPanel; }
    public GridController getGridController() { return gridController; }
    public void setGridController(GridController gridController) { this.gridController = gridController; }
    public JButton getPlaceBuildingButton() { return placeBuildingButton; }
    public JButton getDestroyBuildingButton() { return destroyBuildingButton; }
    public ZoneSelectionController getZoneSelectionController() { return zoneSelectionController; }
    public ZoneSelectionPanel getZoneSelectionPanel() { return zoneSelectionPanel; }
    public JButton getRoadButton() {
        return roadButton;
    }

    public void playMusic(int i){
        music.setFile(i);
        music.play();
        music.loop();
    }
    public void stopMusic(){
        music.stop();
    }
    public void playSoundEffect(int i){
        soundEffect.setFile(i);
        soundEffect.play();
    }

    public static void main(String[] args) {
        Metropolis metropolis = new Metropolis();
        metropolis.getScreen().initInputs();
        metropolis.startGame();
    }

    public void startGame() {
        gameEngine.start();
    }

    public void startGame2() {
        grilleManager.startTimeCycles();
    }

    public void stopGame() {
        gameEngine.stop();
        grilleManager.stopTimeCycles();
    }

    /**
 * Recalcule et applique la taille et la position de tous les composants
 * en fonction de la taille actuelle de la fenêtre.
 */
private void adaptToWindowSize() {
    int w = getContentPane().getWidth();
    int h = getContentPane().getHeight();

    // ➂ : Écran de jeu = 80% largeur × 80% hauteur
    screen.setSize((int)(w * 0.8), (int)(h * 0.8));

    

    // ➄ : Taille des boutons = 5% de la largeur de la fenêtre
    int btnSize = (int)(w * 0.05);

    placeBuildingButton .setBounds((int)(w * 0.05), (int)(h * 0.05), btnSize, btnSize);
    destroyBuildingButton.setBounds((int)(w * 0.12), (int)(h * 0.05), btnSize, btnSize);
    roadButton          .setBounds((int)(w * 0.05), (int)(h * 0.12), btnSize, btnSize);

    addCitizenButton     .setBounds((int)(w * 0.05), (int)(h * 0.90), btnSize, btnSize);
    citizenManagerButton .setBounds(
        w - btnSize - (int)(w * 0.05),
        (int)(h * 0.05),
        btnSize,
        btnSize
    );

    // ➅ : Boutons timer : utilise votre repositionButtons()
    repositionButtons();

    // ➆ : Force la mise à jour du layout
    layeredPane.revalidate();
    layeredPane.repaint();
}

}
