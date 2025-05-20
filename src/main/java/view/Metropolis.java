package main.java.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import main.java.GameEngine;
import main.java.controller.GridController;
import main.java.controller.ZoneSelectionController;
import main.java.model.*;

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
    public static final int WIDTH = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice().getDisplayMode().getWidth() - 400;
    public static final int HEIGHT = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice().getDisplayMode().getHeight() - 200;
    private JPanel layeredPane;
    private Screen screen;
    private GameEngine gameEngine;
    private Render render;
    private JLayeredPane rightPanel;
    private JPanel leftPanel;
    private JPanel event;
    private JPanel problem;
    private GrilleManager grilleManager;
    private Camera camera;
    private StatGeneralView statView;
    private JButton toggleTimerButton;
    private JButton advanceTimeButton;
    private ImageIcon playIcon;
    private ImageIcon pauseIcon;
    private ImageIcon forwardIcon;
    private ImageIcon placeIcon;
    private ImageIcon destroyIcon;
    private ImageIcon roadIcon;
    private ImageIcon citizenIcon;
    private boolean isTimerRunning = false; // État du timer
    private static final int BUTTON_SIZE = 75; // Taille carrée des boutons
    private static final int ICON_SIZE = 75;  // Taille des icônes
    private ZoneSelectionPanel zoneSelectionPanel;
    private ZoneSelectionController zoneSelectionController;
    private JButton placeBuildingButton;
    private JButton destroyBuildingButton ;
    private GridController gridController ;
    // date/heure
    private JPanel dateTimePanel;
    private JLabel dateLabel;
    private JLabel timeLabel;

    // point de départ
    private static final LocalDate SIM_START_DATE = LocalDate.of(2025,1,1);
    // ratio : 1 jour de jeu (86400 s) ⇔ 24000 ms réels (24 s)
    private static final double SIM_MS_PER_REAL_MS = 86400_000.0 / 24_000.0;
    // accumulateur de temps simulé (en ms)
    private double totalSimMillis = 0;
    // pour mesurer le vrac réel écoulé entre deux ticks
    private long lastRealMs;
    // timer Swing pour l’horloge
    private javax.swing.Timer clockTimer;

    // formatage
    private static final DateTimeFormatter DATE_FMT =
        DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter TIME_FMT =
        DateTimeFormatter.ofPattern("HH:mm:ss");

    private Menu menu;
    private Begin begin; 
    private GameInfoPanel gameInfoPanel ; 


    private BuildingInfoPanel buildingInfoPanel;

    private JButton roadButton;
    private JButton citizenManagerButton;
    private JButton addCitizenButton;
    private ActionButton actionButton;

    private PublicTransport publicTransport;

    public Sound music = new Sound() ;
    public Sound soundEffect = new Sound() ;

    private boolean destructionMode ;
    private boolean newCitizenManagerDialogOpen;
    private Time time;
    private PollutionTracker pollutionTracker;
    private PopularityTracker popularityTracker;
    private EconomyTracker economyTracker;  

    private MapExterior mapExterior;
    private JLabel economy;

    /**
     * Constructeur de la fenêtre Metropolis.
     * Initialise la caméra, le gestionnaire de grille, le moteur, puis construit
     * l'interface (fenêtre, panneaux, boutons, contrôleurs).
     */
    public Metropolis() {
        initGame();
        initWindow();
        initStatView();
        this.gridController = new GridController(grilleManager.getGrille(), grilleManager.getEconomy());
        destructionMode = false ;    
        time = new Time(30); // cycle de 30 secondes
        pollutionTracker = new PollutionTracker();
        pollutionTracker.startTracking(this, time);
        popularityTracker = new PopularityTracker(); 
        popularityTracker.startTracking(this, time);
        economyTracker = new EconomyTracker() ; 
        economyTracker.startTracking(this, time); 
        time.startTimeCycles();    
        mapExterior = new MapExterior();
    }

    /**
     * Initialise la fenêtre pleine écran sans bordure, les panneaux et les boutons.
     */
    private void initWindow() {
        setResizable(false);
    
        setUndecorated(false);
        setSize(1200,750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        leftPanel.setPreferredSize(new Dimension(150,900));
        leftPanel.setBackground(new Color(82, 106, 80));
        leftPanel.setOpaque(true);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        dateTimePanel = new JPanel();
        dateTimePanel.setLayout(new BoxLayout(dateTimePanel, BoxLayout.Y_AXIS));
        dateTimePanel.setOpaque(false);

        dateLabel = new JLabel();
        dateLabel.setFont(new Font("Serif", Font.BOLD | Font.ITALIC, 20));
        dateLabel.setForeground(new Color(160, 182, 153));
        dateLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        timeLabel = new JLabel();
        timeLabel.setFont(new Font("Monospaced", Font.PLAIN, 18));
        timeLabel.setForeground(new Color(177,200,170));
        timeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        dateTimePanel.add(dateLabel);
        dateTimePanel.add(timeLabel);

        leftPanel.add(dateTimePanel);
        leftPanel.add(Box.createVerticalStrut(10));

        economy = new JLabel(grilleManager.getEconomy().getBudget() + " $");

        add(layeredPane);
    
        screen = new Screen(this);
        screen.setOpaque(true);
        screen.setBounds(0, 0,1200, 750);
        layeredPane.add(screen, BorderLayout.CENTER);

        render = new Render(this);
        menu = new Menu(this);
        begin = new Begin(this);
        



        //  Initialisation du panneau d'infos des bâtiments
        buildingInfoPanel = new BuildingInfoPanel();
        buildingInfoPanel.setVisible(false);
        layeredPane.add(buildingInfoPanel, BorderLayout.CENTER); // Ajout dans une couche au-dessus du jeu
        // === Panneau sélection de zone ===
        zoneSelectionPanel = new ZoneSelectionPanel(this);
        zoneSelectionPanel.setBounds(0, 670, 1050, 40);
        layeredPane.add(zoneSelectionPanel, BorderLayout.CENTER);

        zoneSelectionController = new ZoneSelectionController(this);
        screen.addMouseListener(zoneSelectionController);

        // 1. Chargement robuste des images
        loadIcons();

        // 2. Création des boutons (identique à votre version originale)
        initButtons();

        // 3. Positionnement (identique à votre version)
        positionTimerButtons();

        // Masquage initial (comme dans votre version)
        hideButtons();

        // Actions (garder les mêmes)
        initButtonsListener();

        initActionButton();
        
        setVisible(true);

        // initialisation du chrono simulé
        lastRealMs = System.currentTimeMillis();
        updateDateTimeLabel();  // affichage à T=0

        // Swing Timer toutes les 100 ms
        clockTimer = new javax.swing.Timer(100, e -> updateDateTimeLabel());
        clockTimer.start();

    }

    public void initWindow2() {
        layeredPane.remove(screen);
        layeredPane.remove(buildingInfoPanel);
        layeredPane.remove(zoneSelectionPanel);
        rightPanel.add(screen, JLayeredPane.DEFAULT_LAYER, 0);
        rightPanel.add(buildingInfoPanel, JLayeredPane.PALETTE_LAYER, 0);
        rightPanel.add(zoneSelectionPanel, JLayeredPane.PALETTE_LAYER, 0);
        layeredPane.add(leftPanel, BorderLayout.WEST);
        layeredPane.add(rightPanel, BorderLayout.CENTER);
        screen.setFocusable(true);
        screen.requestFocusInWindow();     // pour que les touches soient captées

    }
    
    private void loadIcons() {
        try {
            // Chemin relatif depuis la racine du projet
            pauseIcon = loadScaledIcon(findValidPath("asset/Arrêter.png"));
            playIcon = loadScaledIcon(findValidPath("asset/Relancer.png"));
            forwardIcon = loadScaledIcon(findValidPath("asset/Avancer.png"));
            placeIcon = loadScaledIcon(findValidPath("asset/Positionner.png"));
            destroyIcon = loadScaledIcon(findValidPath("asset/Detruire.png"));
            roadIcon = loadScaledIcon(findValidPath("asset/Route.png"));
            citizenIcon = loadScaledIcon(findValidPath("asset/Citoyen.png")); // icône provisoire
        } catch (Exception e) {
            System.err.println("Erreur chargement icônes: " + e.getMessage());
        }
    }

    private ImageIcon loadScaledIcon(String path) {
        try {
            BufferedImage originalImage = ImageIO.read(new File(path));
            if (originalImage == null) return null;
            
            // Redimensionnement de haute qualité
            BufferedImage scaledImage = new BufferedImage(ICON_SIZE, ICON_SIZE, BufferedImage.TYPE_INT_ARGB);
            Graphics2D g2d = scaledImage.createGraphics();
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2d.drawImage(originalImage, 0, 0, ICON_SIZE, ICON_SIZE, null);
            g2d.dispose();
            
            return new ImageIcon(scaledImage);
        } catch (IOException e) {
            System.err.println("Erreur chargement icône: " + e.getMessage());
            return null;
        }
    }
    

    private JButton createButton(ImageIcon icon, String text) {
        JButton button = new JButton();
        
        // Style minimal
        button.setBorderPainted(false);
        button.setContentAreaFilled(false);
        button.setFocusPainted(false);
        button.setOpaque(false);
        button.setFocusable(false);
        
        // Taille fixe
        button.setPreferredSize(new Dimension(BUTTON_SIZE, BUTTON_SIZE));
        
        if (icon != null) {
            // Redimensionnement simple
            Image img = icon.getImage();
            Image scaledImg = img.getScaledInstance(ICON_SIZE, ICON_SIZE, Image.SCALE_SMOOTH);
            button.setIcon(new ImageIcon(scaledImg));
        } else {
            button.setText(text);
            button.setFont(new Font("Arial", Font.BOLD, 14));
        }
        
        return button;
    }

    private void positionTimerButtons() {
        
        toggleTimerButton.setSize(40, 40);
        advanceTimeButton.setSize(40, 40);
        placeBuildingButton.setSize(40, 40);
        destroyBuildingButton.setSize(40,40);
        roadButton.setSize(40, 40);
        addCitizenButton.setSize(40, 40);
        citizenManagerButton.setSize(40, 40);
        economy.setSize(40, 40);


        toggleTimerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        advanceTimeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        placeBuildingButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        destroyBuildingButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        roadButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addCitizenButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        citizenManagerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        economy.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Réorganisation des couches
        leftPanel.remove(toggleTimerButton);
        leftPanel.remove(advanceTimeButton);
        leftPanel.remove(placeBuildingButton);
        leftPanel.remove(destroyBuildingButton);
        leftPanel.remove(roadButton);
        leftPanel.remove(addCitizenButton);
        leftPanel.remove(citizenManagerButton);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        leftPanel.add(toggleTimerButton);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(advanceTimeButton);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(placeBuildingButton);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(destroyBuildingButton);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(roadButton);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(citizenManagerButton);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(addCitizenButton);
        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(economy);
        
        // Force la mise à jour
        leftPanel.revalidate();
        leftPanel.repaint();
    }

    private void initActionButton() {
        actionButton = new ActionButton(this);
        layeredPane.add(ActionButton.getFactoryPanel(), BorderLayout.CENTER);
        ActionButton.getFactoryPanel().setVisible(false);
        layeredPane.add(ActionButton.getResidentialPanel(), BorderLayout.CENTER);
        ActionButton.getResidentialPanel().setVisible(false);
        layeredPane.add(ActionButton.getTransportPanel(), BorderLayout.CENTER);
        ActionButton.getTransportPanel().setVisible(false);
    }

    private void initButtonsListener() {
        toggleTimerButton.addActionListener(e -> toggleTimer());
        advanceTimeButton.addActionListener(e -> { 
            advanceTime(24);
            advanceOneDay();
        });
        placeBuildingButton.addActionListener(e -> {
            if(grilleManager.getSelectedBuilding() != null){
                grilleManager.setSelectedBuilding(null);
            }
            else{
                if (!grilleManager.isPlacingRoad()) {
                    openBuildingSelector();
                }
            }
        });
        destroyBuildingButton.addActionListener(e ->{
            destructionMode = !destructionMode ;
            if(destructionMode){
            AlertMessage.showAlert("Warning : Destruction Mode !", this,true);
            }else{
                AlertMessage.hidePersistentAlert();
            }
        });
        roadButton.addActionListener(e -> {if (grilleManager.getSelectedBuilding() == null) {grilleManager.setPlacingRoad(!grilleManager.isPlacingRoad());}});
        addCitizenButton.addActionListener(e -> {if (!grilleManager.isPlacingRoad() && grilleManager.getSelectedBuilding() == null) {openNewCitizenManagerDialog();}});
        citizenManagerButton.addActionListener(e -> {if (!grilleManager.isPlacingRoad() && grilleManager.getSelectedBuilding() == null) {openCitizenManagerDialog();}});
    }

    private void initButtons() {
        toggleTimerButton = createButton(pauseIcon, "Arrêter");
        advanceTimeButton = createButton(forwardIcon, "+1 jour");
        placeBuildingButton = createButton(placeIcon, "Placer");
        destroyBuildingButton = createButton(destroyIcon, "Détruire");
        roadButton = createButton(roadIcon, "Route");
        addCitizenButton = createButton(citizenIcon, "Ajouter citoyen");
        citizenManagerButton = createButton(citizenIcon, "Gérer citoyens");
    }

    private void hideButtons() {
        toggleTimerButton.setVisible(false);
        advanceTimeButton.setVisible(false);
        placeBuildingButton.setVisible(false);
        destroyBuildingButton.setVisible(false);
        roadButton.setVisible(false);
        addCitizenButton.setVisible(false);
        citizenManagerButton.setVisible(false);
    }

    private void repositionButtons() {
        toggleTimerButton.setSize(BUTTON_SIZE, BUTTON_SIZE);
        if (isTimerRunning) {
            advanceTimeButton.setSize(BUTTON_SIZE, BUTTON_SIZE);
        }
        placeBuildingButton.setSize(50, 50);
        destroyBuildingButton.setSize(50,50);
        roadButton.setSize(50, 50);
        addCitizenButton.setSize(50, 50);
        citizenManagerButton.setSize(50, 50);
    }
    
    /**
     * Crée le panneau de statistiques semi-transparent :
     * - Sections économie/population/satisfaction/infrastructure
     * - Données liées aux managers via {@link GrilleManager}
     * - Positionné dans PALETTE_LAYER au-dessus du jeu
     */
    private void initStatView() {
        statView = new StatGeneralView(grilleManager);
        statView.setBounds(100, 100, 400, 500);
        statView.setVisible(false);
        rightPanel.add(statView, JLayeredPane.PALETTE_LAYER);
    }


    /**
     * Bascule la visibilité du panneau de stats.
     * Replace le focus sur le jeu après l'action.
     */
    public void togglestatView() {
        statView.setVisible(!statView.isVisible());
        screen.requestFocusInWindow(); // Force le focus sur le Screen
        rightPanel.revalidate();
        rightPanel.repaint();
        
    }



    private void initGame() {
        camera = new Camera(0, 0);
        layeredPane = new JPanel(new BorderLayout());
        rightPanel = new JLayeredPane();
        leftPanel = new JPanel();
        event = new JPanel();
        problem = new JPanel();
        grilleManager = new GrilleManager(this);
        gameEngine = new GameEngine(this);
        publicTransport = new PublicTransport(this);
    }

    private void openBuildingSelector() {
        new BuildingSelectorDialog(this);
    }

    public void openCitizenManagerDialog() {
        new CitizenManagerDialog(this) ;
    }

    private void openNewCitizenManagerDialog() {
        newCitizenManagerDialogOpen = true;
        new NewCitizenManagerDialog(this);
    }

    public boolean isNewCitizenManagerDialogOpen() {
        return newCitizenManagerDialogOpen;
    }

    public void setNewCitizenManagerDialogOpen(boolean newCitizenManagerDialogOpen) {
        this.newCitizenManagerDialogOpen = newCitizenManagerDialogOpen;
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
            clockTimer.stop();
            // Changement vers Relancer
            if (playIcon != null) {
                toggleTimerButton.setIcon(playIcon);
            } else {
                toggleTimerButton.setText("Relancer");
            }
            advanceTimeButton.setVisible(false);
        } else {
            grilleManager.startTimeCycles2();
            lastRealMs = System.currentTimeMillis();
            clockTimer.start();
            // Changement vers Arrêter
            if (pauseIcon != null) {
                toggleTimerButton.setIcon(pauseIcon);
            } else {
                toggleTimerButton.setText("Arrêter");
            }
            advanceTimeButton.setVisible(true);
        }
        isTimerRunning = !isTimerRunning;
    }

    private void advanceTime(int seconds) {
        // Implémentez la logique pour avancer le temps
        System.out.println("Avance le temps de " + seconds + " secondes");
        // Exemple : déclencher manuellement les actions du timer
        grilleManager.getGameTime().executeCycleActions2();
        // Raccourcir seulement 50 % du saut sur les désastres naturels
        int effectiveReduction = (int)(seconds * 0.5);
        grilleManager.reduceActiveEventsDuration(effectiveReduction);
        // Raccourcir l'affichage du panneau d'event de la même façon
        grilleManager.getEventController().reduceDisplayTime(effectiveReduction);
        updateDateTimeLabel();
    }

    public void advanceOneDay() {
        // 1) Ajoute 1 jour de simulation = 86 400 s → 86 400 000 ms simulés
        totalSimMillis += 86_400_000.0;

        // 2) Recharge tout de suite l'affichage
        updateDateTimeLabel();

        // 3) Recalage : on dit à lastRealMs qu'on a déjà "mangé" ce jour
        if (isTimerRunning) {
            lastRealMs = System.currentTimeMillis();
        }
    }


    public void showTimerButtons() {
        toggleTimerButton.setVisible(true);
        if (isTimerRunning) {
            advanceTimeButton.setVisible(true);
        }
        repositionButtons();
        destroyBuildingButton.setVisible(true);
        placeBuildingButton.setVisible(true);
        roadButton.setVisible(true);
        addCitizenButton.setVisible(true);
        citizenManagerButton.setVisible(true);
        leftPanel.revalidate();
        leftPanel.repaint();
    }

    public void hideTimerButtons() {
        toggleTimerButton.setVisible(false);
        advanceTimeButton.setVisible(false);
        leftPanel.revalidate();
        leftPanel.repaint();
    }

    public void setTimerRunning(boolean running) {
        this.isTimerRunning = running;
        advanceTimeButton.setVisible(running);
        repositionButtons();
    }

    // Getters
    public GridController getGridController() { return gridController; }
    public void setGridController(GridController gridController) { this.gridController = gridController; }
    public JButton getPlaceBuildingButton() { return placeBuildingButton; }
    public JButton getRoadButton() {
        return roadButton;
    }

    public void afficherEvent (String titre, String description) {
        rightPanel.remove(problem);
        event.removeAll();
        event.setLayout(new BorderLayout());
        event.setBackground(new Color(240, 240, 240));
        event.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        event.setSize(400,200);

        int marginX = 10;
        int marginY = 10;
        int x = rightPanel.getWidth() - 400 - marginX;
        event.setBounds(x, marginY, 400, 200);
        event.setOpaque(true);

        
        // Titre de l'événement
        JLabel titleLabel = new JLabel(titre, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        event.add(titleLabel, BorderLayout.NORTH);

        // Description de l'événement
        JTextArea descriptionArea = new JTextArea(description);
        descriptionArea.setEditable(false);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setFont(new Font("Arial", Font.PLAIN, 14));
        descriptionArea.setBackground(new Color(240, 240, 240));
        event.add(new JScrollPane(descriptionArea), BorderLayout.CENTER);
        
        rightPanel.add(event,JLayeredPane.POPUP_LAYER);
        rightPanel.moveToFront(event);
        event.setVisible(true);

        rightPanel.revalidate();
        rightPanel.repaint();
    }



    public void effacerEvent() {
        rightPanel.remove(event);
        rightPanel.revalidate();
        rightPanel.repaint();
    } 

    public void afficherProblem (String description) {
        problem.removeAll();
        problem.setLayout(new BorderLayout());
        problem.setBackground(new Color(240, 240, 240));
        problem.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        problem.setSize(400,200);

        int marginX = 10;
        int marginY = 10;
        int x = rightPanel.getWidth() - 400 - marginX;
        problem.setBounds(x, marginY, 400, 200);
        problem.setOpaque(true);

        
        // Titre de l'événement
        JLabel titleLabel = new JLabel("Aïe aïe aïe...", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        problem.add(titleLabel, BorderLayout.NORTH);

        // Description de l'événement
        JTextArea descriptionArea = new JTextArea(description);
        descriptionArea.setEditable(false);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descriptionArea.setFont(new Font("Arial", Font.PLAIN, 14));
        descriptionArea.setBackground(new Color(240, 240, 240));
        problem.add(new JScrollPane(descriptionArea), BorderLayout.CENTER);
        
        rightPanel.add(event,JLayeredPane.POPUP_LAYER);
        rightPanel.moveToFront(problem);
        problem.setVisible(true);

        rightPanel.revalidate();
        rightPanel.repaint();
    }

    public void effacerProblem() {
        rightPanel.remove(problem);
        rightPanel.revalidate();
        rightPanel.repaint();
    }

    public void updateDateTimeLabel() {
        // 1) Calculer combien de ms de simulation sont passés
        long realNow = System.currentTimeMillis();
        long deltaReal = realNow - lastRealMs;
        lastRealMs = realNow;

        totalSimMillis += deltaReal * SIM_MS_PER_REAL_MS;

        // 2) Convertir en jours + secondes dans la journée
        long totalSimSec = (long)(totalSimMillis / 1000);
        long days       = totalSimSec / 86_400;
        int  secOfDay   = (int)(totalSimSec % 86_400);

        // 3) Construire date + time
        LocalDate currentDate = SIM_START_DATE.plusDays(days);
        LocalTime currentTime = LocalTime.ofSecondOfDay(secOfDay);

        // 4) Afficher
        dateLabel.setText(currentDate.format(DATE_FMT));
        timeLabel.setText(currentTime.format(TIME_FMT));
    }

    public LocalDate getSimulationDate() {
        long totalSec = (long)(totalSimMillis/1000);
        long days     = totalSec / 86_400L;
        return SIM_START_DATE.plusDays(days);
    }

    public Render getRender() {
        return render;
    }

    public GameEngine getGameEngine() {
        return gameEngine;
    }

       public Begin getBegin() {
        return begin;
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
        rightPanel.revalidate();
        rightPanel.repaint();
    }
    
    public Menu getMenu() {
        return menu;
    }

    public JLayeredPane getRightPanel() {
        return rightPanel;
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

    public static String findValidPath2(String path)
    {
        for (String pre : Constants.PATH_PREFIXES)
        {
            String fullPath = pre+path ;
            File file = new File(fullPath);
            if (file.exists())
            {
                return pre ;
            }
        }
        return null ;
    }

    // Getters
    public JButton getDestroyBuildingButton() { return destroyBuildingButton; }
    public ZoneSelectionPanel getZoneSelectionPanel() { return zoneSelectionPanel; }
    public ZoneSelectionController getZoneSelectionController() { return zoneSelectionController; }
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
        metropolis.screen.initInputs(); 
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

    public PollutionTracker getPollutionTracker() {
       return pollutionTracker;
    }

    public PopularityTracker getPopularityTracker() {
        return popularityTracker;
    }

    public EconomyTracker getEconomyTracker() {
       return economyTracker;
    }

    public MapExterior getMapExterior() {
        return mapExterior;
    }

    public void updateEconomy() {
        economy.setText(grilleManager.getEconomy().getBudget() + " $");
    }

    public JPanel getLeftPanel() {
        return leftPanel;
    }
    
}
