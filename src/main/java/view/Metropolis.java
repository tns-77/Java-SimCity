package main.java.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import main.java.GameEngine;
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

    public Metropolis() {
        camera = new Camera(0, 0);
        layeredPane = new JLayeredPane();
        initWindow();
        initGame();
        initStatMenu();
    }

    private void initWindow() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        setContentPane(layeredPane); // Définit le JLayeredPane comme contenu principal

        
        Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(1200, 1200); // Taille alignée avec Screen
        setLocation(screenSize.width/2 - 600, screenSize.height/2 - 600);

        
        screen = new Screen(this);
        screen.setBounds(0, 0, 1200, 1200);
        layeredPane.add(screen, JLayeredPane.DEFAULT_LAYER);

        
        render = new Render(this);
        setVisible(true);
    }

    private void initStatMenu() {
        statMenu = new JPanel();
        statMenu.setLayout(new GridLayout(3, 1, 10, 10));
        statMenu.setBackground(new Color(0, 0, 0, 180));
        statMenu.add(new JLabel("Statistiques"));
        statMenu.add(createNonFocusableButton("Bouton 1")); // Bouton non focusable
        statMenu.add(createNonFocusableButton("Bouton 2"));
        statMenu.setFocusable(false); // Désactive le focus 
        statMenu.setSize(400, 400);
        statMenu.setVisible(false);
        layeredPane.add(statMenu, JLayeredPane.PALETTE_LAYER);
    }

    private JButton createNonFocusableButton(String text) {
        JButton button = new JButton(text);
        button.setFocusable(false); 
        return button;
    }

    public void toggleStatMenu() {
        statMenu.setVisible(!statMenu.isVisible());
        screen.requestFocusInWindow(); // Force le focus sur le Screen
        layeredPane.revalidate();
        layeredPane.repaint();
    }

    private void initGame() {
        grilleManager = new GrilleManager(this);
        gameEngine = new GameEngine(this);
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