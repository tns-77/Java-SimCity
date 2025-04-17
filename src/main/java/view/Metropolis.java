package main.java.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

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
import javax.swing.plaf.metal.MetalBorders.PaletteBorder;

import main.java.GameEngine;
import main.java.controller.GridController;
import main.java.controller.ZoneSelectionController;
import main.java.model.Building.CompanyBuilding;
import main.java.model.BuildingType;
import main.java.model.Camera;
import main.java.model.Constants;
import main.java.model.GrilleManager;
import main.java.model.PublicTransport;

public class Metropolis extends JFrame {
    private JPanel layeredPane;
    private Screen screen;
    private GameEngine gameEngine;
    private Render render;
    private JPanel statMenu;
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
    private boolean isTimerRunning = false; // État du timer
    private static final int BUTTON_SIZE = 100; // Taille carrée des boutons
    private static final int ICON_SIZE = 100;  // Taille des icônes
    private ZoneSelectionPanel zoneSelectionPanel;
    private ZoneSelectionController zoneSelectionController;
    private JButton placeBuildingButton;
    private JButton destroyBuildingButton ;
    private GridController gridController ;

    private Menu menu;
    private BuildingInfoPanel buildingInfoPanel;

    private JButton roadButton;
    private JButton citizenManagerButton;
    private JButton addCitizenButton;
    private ActionButton actionButton;

    private PublicTransport publicTransport;

    private boolean destructionMode ;

    public Metropolis() {
        camera = new Camera(0, 0);
        layeredPane = new JPanel(new BorderLayout());
        rightPanel = new JLayeredPane();
        leftPanel = new JPanel();
        event = new JPanel();
        problem = new JPanel();
        initGame();
        initWindow();
        initStatView();
        this.gridController = new GridController(grilleManager.getGrille(), grilleManager.getEconomy());
        initTestBuilding();
        destructionMode = false ;        
    }

    private void initWindow() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
    
        GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
        setUndecorated(true);
        setSize(gd.getDisplayMode().getWidth(), gd.getDisplayMode().getHeight());
        
        leftPanel.setPreferredSize(new Dimension(200,gd.getDisplayMode().getHeight()));
        leftPanel.setBackground(Color.WHITE);
        leftPanel.setOpaque(true);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        add(layeredPane);
    
        screen = new Screen(this);
        screen.setOpaque(true);
        screen.setBounds(0, 0, getWidth(), getHeight());
        layeredPane.add(screen, BorderLayout.CENTER);

        render = new Render(this);
        menu = new Menu(this);

        //  Initialisation du panneau d'infos des bâtiments
        buildingInfoPanel = new BuildingInfoPanel();
        buildingInfoPanel.setVisible(false);
        layeredPane.add(buildingInfoPanel, BorderLayout.CENTER); // Ajout dans une couche au-dessus du jeu

        // === Panneau sélection de zone ===
        zoneSelectionPanel = new ZoneSelectionPanel(this);
        zoneSelectionPanel.setBounds(0, getHeight() - 120, getWidth(), 50);
        layeredPane.add(zoneSelectionPanel, BorderLayout.CENTER);

        zoneSelectionController = new ZoneSelectionController(this);
        screen.addMouseListener(zoneSelectionController);

        // === Bouton placement bâtiment ===
        placeBuildingButton = new JButton();
        placeBuildingButton.setFocusable(false);
        
        ImageIcon icon1 = new ImageIcon(BuildingType.HOUSE.getImagePath());
        Image scaledImage1 = icon1.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        placeBuildingButton.setIcon(new ImageIcon(scaledImage1));

        destroyBuildingButton = new JButton();
        destroyBuildingButton.setFocusable(false);
        ImageIcon icon2 = new ImageIcon(Metropolis.findValidPath("asset/V1/demolish.png"));
        Image scaledImage2 = icon2.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        destroyBuildingButton.setIcon(new ImageIcon(scaledImage2));


        roadButton = new JButton();
        roadButton.setFocusable(false);
        roadButton.setIcon(new ImageIcon(BuildingType.ROAD.getImagePath()));

        addCitizenButton = new JButton();
        addCitizenButton.setFocusable(false);
        ImageIcon icon4 = new ImageIcon(BuildingType.HOUSE.getImagePath());
        Image scaledImage4 = icon4.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        addCitizenButton.setIcon(new ImageIcon(scaledImage4));        

        citizenManagerButton = new JButton();
        citizenManagerButton.setFocusable(false);
        ImageIcon icon3 = new ImageIcon(BuildingType.HOUSE.getImagePath());
        Image scaledImage3 = icon3.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
        citizenManagerButton.setIcon(new ImageIcon(scaledImage3));     

        // 1. Chargement robuste des images
        loadIcons();

        // 2. Création des boutons (identique à votre version originale)
        toggleTimerButton = createButton(pauseIcon, "Arrêter");
        advanceTimeButton = createButton(forwardIcon, "+1 jour");

        // 3. Positionnement (identique à votre version)
        positionTimerButtons();

        // Masquage initial (comme dans votre version)
        toggleTimerButton.setVisible(false);
        advanceTimeButton.setVisible(false);
        placeBuildingButton.setVisible(false);
        destroyBuildingButton.setVisible(false);
        roadButton.setVisible(false);
        addCitizenButton.setVisible(false);
        citizenManagerButton.setVisible(false);

        // Actions (garder les mêmes)
        toggleTimerButton.addActionListener(e -> toggleTimer());
        advanceTimeButton.addActionListener(e -> advanceTime(5));
        placeBuildingButton.addActionListener(e -> {if (!grilleManager.isPlacingRoad()) {openBuildingSelector();}});
        destroyBuildingButton.addActionListener(e ->{
            destructionMode = true ;
        });
        roadButton.addActionListener(e -> {if (grilleManager.getSelectedBuilding() == null) {grilleManager.setPlacingRoad(!grilleManager.isPlacingRoad());}});
        addCitizenButton.addActionListener(e -> grilleManager.addCitizen());
        citizenManagerButton.addActionListener(e -> {if (!grilleManager.isPlacingRoad() && grilleManager.getSelectedBuilding() == null) {openCitizenManagerDialog();}});

        actionButton = new ActionButton(this);
        layeredPane.add(ActionButton.getCompanyPanel(), BorderLayout.CENTER);
        ActionButton.getCompanyPanel().setVisible(false);
        layeredPane.add(ActionButton.getResidentialPanel(), BorderLayout.CENTER);
        ActionButton.getResidentialPanel().setVisible(false);
        layeredPane.add(ActionButton.getTransportPanel(), BorderLayout.CENTER);
        ActionButton.getTransportPanel().setVisible(false);

        publicTransport = new PublicTransport(this);

        setVisible(true);
    }

    public void initWindow2() {
        layeredPane.remove(screen);
        layeredPane.remove(buildingInfoPanel);
        layeredPane.remove(zoneSelectionPanel);
        rightPanel.add(screen, JLayeredPane.DEFAULT_LAYER);
        rightPanel.add(buildingInfoPanel, JLayeredPane.PALETTE_LAYER);
        rightPanel.add(zoneSelectionPanel, JLayeredPane.PALETTE_LAYER);
        layeredPane.add(leftPanel, BorderLayout.WEST);
        layeredPane.add(rightPanel, BorderLayout.CENTER);
    }
    
    private void loadIcons() {
        try {
            // Chemin relatif depuis la racine du projet
            String basePath = "asset/";
            pauseIcon = loadScaledIcon(basePath + "Arrêter.png");
            playIcon = loadScaledIcon(basePath + "Relancer.png");
            forwardIcon = loadScaledIcon(basePath + "Avancer.png");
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
        
        toggleTimerButton.setSize(BUTTON_SIZE, BUTTON_SIZE);
        advanceTimeButton.setSize(BUTTON_SIZE, BUTTON_SIZE);
        placeBuildingButton.setSize(50, 50);
        destroyBuildingButton.setSize(50,50);
        roadButton.setSize(50, 50);
        addCitizenButton.setSize(50, 50);
        citizenManagerButton.setSize(50, 50);

        toggleTimerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        advanceTimeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        placeBuildingButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        destroyBuildingButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        roadButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        addCitizenButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        citizenManagerButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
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
        leftPanel.add(addCitizenButton);
        leftPanel.add(Box.createVerticalStrut(10));
        leftPanel.add(citizenManagerButton);
        leftPanel.add(Box.createVerticalGlue());
        
        // Force la mise à jour
        leftPanel.revalidate();
        leftPanel.repaint();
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

    private void initTestBuilding() {
        CompanyBuilding testBuilding = new CompanyBuilding(5, 5);
        testBuilding.setCostBuilding(5000);
        testBuilding.setHumanCapacity(50);
        testBuilding.setRevenue(2000);
        testBuilding.setOperationalCost(800);
        testBuilding.setAccesElectricity(true);
        testBuilding.setAccesWater(true);

        CompanyBuilding testBuilding2 = new CompanyBuilding(20, 20);
        testBuilding2.setCostBuilding(2000);
        testBuilding2.setHumanCapacity(10);
        testBuilding2.setRevenue(500);
        testBuilding2.setOperationalCost(100);
        testBuilding2.setAccesElectricity(true);
        testBuilding2.setAccesWater(false);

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
        rightPanel.revalidate();
        rightPanel.repaint();
        
    }

    private void initGame() {
        grilleManager = new GrilleManager(this);
        gameEngine = new GameEngine(this);
        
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
            // Changement vers Relancer
            if (playIcon != null) {
                toggleTimerButton.setIcon(playIcon);
            } else {
                toggleTimerButton.setText("Relancer");
            }
            advanceTimeButton.setVisible(false);
        } else {
            grilleManager.startTimeCycles2();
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

    public void startGame() {
        gameEngine.start();
    }

    public void startGame2() {
        grilleManager.startTimeCycles();
    }

    public void stopGame() {
        gameEngine.stop();
        grilleManager.stopTimeCycles2();
    }

    public void afficherEvent (String titre, String description) {
        rightPanel.remove(problem);
        event.removeAll();
        event.setLayout(new BorderLayout());
        event.setBackground(new Color(240, 240, 240));
        event.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        event.setSize(400,200);

        int x = (getWidth() - 400) / 2;
        int y = (getHeight() - 200) / 2;
        event.setBounds(x,y,400,200);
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

        int x = (getWidth() - 400) / 2;
        int y = (getHeight() - 200) / 2;
        problem.setBounds(x,y,400,200);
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

    private void openBuildingSelector() {
        new BuildingSelectorDialog(this);
    }

    public void openCitizenManagerDialog() {
        new CitizenManagerDialog(this);
    }

    public ZoneSelectionController getZoneSelectionController() { return zoneSelectionController; }

    public static void main(String[] args) {
        Metropolis metropolis = new Metropolis();
        metropolis.screen.initInputs(); 
        metropolis.startGame();
    }
}
