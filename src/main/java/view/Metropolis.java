package main.java.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;


import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import main.java.GameEngine;
import main.java.model.BuildingType;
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
    private JButton placeBuildingButton ;
    private JLabel movingBuildingLabel;


    public Metropolis() {
        camera = new Camera(0, 0);
        layeredPane = new JLayeredPane();
        initGame();
        initWindow();
        initStatView();
        
        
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
        placeBuildingButton.setBounds(50, 50, 200, 50); // Position fixe
        placeBuildingButton.setFocusable(false);

        placeBuildingButton.addActionListener(e -> showBuildingPlacement(BuildingType.FACTORY_CHEMICAL));   //openBuildingSelector()
        
        layeredPane.add(placeBuildingButton, JLayeredPane.PALETTE_LAYER);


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







    public void showBuildingPlacement(BuildingType buildingType) {
        if (buildingType.getImage() == null) {
            System.err.println("L'image du bâtiment est null !");
            return;
        }
    
        if (movingBuildingLabel != null) {
            layeredPane.remove(movingBuildingLabel);
        }
    
        movingBuildingLabel = new JLabel(new ImageIcon(buildingType.getImage()));
        movingBuildingLabel.setSize(80, 80);
        movingBuildingLabel.setLocation(300, 300);
    
        layeredPane.add(movingBuildingLabel, JLayeredPane.DRAG_LAYER);
        layeredPane.revalidate();
        layeredPane.repaint();
    
        System.out.println("Bâtiment ajouté à l'écran !");
    

        movingBuildingLabel.setFocusable(true);
        movingBuildingLabel.requestFocusInWindow();
    
        movingBuildingLabel.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int x = movingBuildingLabel.getX();
                int y = movingBuildingLabel.getY();
                int step = 10; //Nombre de pixel a deplacer
    
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:
                        y -= step;
                        break;
                    case KeyEvent.VK_DOWN:
                        y += step;
                        break;
                    case KeyEvent.VK_LEFT:
                        x -= step;
                        break;
                    case KeyEvent.VK_RIGHT:
                        x += step;
                        break;
                }
    
                movingBuildingLabel.setLocation(x, y);
                layeredPane.repaint();
            }
        });
    }
    
    
    

        // placer définitivement 
        private void placeBuilding() {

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

    public static void main(String[] args) {
        Metropolis metropolis = new Metropolis();
        metropolis.screen.initInputs(); 
        metropolis.startGame();
    }
}