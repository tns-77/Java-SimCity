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
import main.java.controller.GridController;
import main.java.model.BuildingType;
import main.java.model.Camera;
import main.java.model.GrilleManager;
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
    private int mouseX = -1;
    private int mouseY = -1;
    private BuildingType selectedBuilding = null;
    private GridController gridController ;



    public Metropolis() {
        camera = new Camera(0, 0);
        layeredPane = new JLayeredPane();
        initGame();
        initWindow();
        initStatView();
        this.gridController = new GridController(grilleManager.getGrille(), grilleManager.getEconomy());
        
    }

    private void initWindow() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setContentPane(layeredPane); // Définit le JLayeredPane comme contenu principal

        
        GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
        setUndecorated(true); // Supprime la barre de titre et les bordures
        setSize(gd.getDisplayMode().getWidth(), gd.getDisplayMode().getHeight()); // Définit la taille à celle de l'écran


        
        screen = new Screen(this);
        screen.setBounds(0, 0, 1200, 1200);
        layeredPane.add(screen, JLayeredPane.DEFAULT_LAYER);

        
        render = new Render(this);

        placeBuildingButton = new JButton("Placer un bâtiment");
        placeBuildingButton.setFocusable(false);
        placeBuildingButton.setBounds(50, 50, 200, 50); 
        placeBuildingButton.setFocusable(false);

        placeBuildingButton.addActionListener(e -> openBuildingSelector());   
        
        layeredPane.add(placeBuildingButton, JLayeredPane.PALETTE_LAYER);

        addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            @Override
            public void mouseMoved(java.awt.event.MouseEvent e) {
                if (selectedBuilding != null) {
                    mouseX = e.getX();
                    mouseY = e.getY();
                    repaint(); 
                }
            }
        });
        
        addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (selectedBuilding != null) {
                    int tileSize = GrilleManager.TILE_SIZE;
                    int gridX = (e.getX() + camera.getX()) / tileSize;
                    int gridY = (e.getY() + camera.getY()) / tileSize;
                    //System.out.println(gridX);
                    //System.out.println(gridY);
                    //System.out.println(grilleManager.getGrille().getHeight());
                    //System.out.println(grilleManager.getGrille().getWidth());
                    House b = new House(gridX, gridY) ;   //A modifier 
                    if (gridController.isPlacementValid(b, gridX, gridY))
                    {
                        gridController.placerBatiment(b, gridX, gridY);
                        grilleManager.getGrille().addBatiment(b);
                    }
                    repaint();
                    selectedBuilding = null;
                    repaint();
                }
            }
        });
        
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

    private void openBuildingSelector() {
        BuildingSelectorDialog dialog = new BuildingSelectorDialog(this);
        dialog.setVisible(true);
    }

    public void startGame() {
        gameEngine.start();
    }

    public void stopGame() {
        gameEngine.stop();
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

    public BuildingType getSelectedBuilding() {
        return selectedBuilding;
    }
    
    public int getMouseX() {
        return mouseX;
    }
    
    public int getMouseY() {
        return mouseY;
    }
    
    public void setSelectedBuilding(BuildingType building) {
        this.selectedBuilding = building;
        mouseX = -1; 
        mouseY = -1;
        repaint();
    }
    

    public static void main(String[] args) {
        Metropolis metropolis = new Metropolis();
        metropolis.screen.initInputs(); 
        metropolis.startGame();
    }



    
}