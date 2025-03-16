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
import main.java.model.Camera;
import main.java.model.GrilleManager;

public class Metropolis extends JFrame {
    private transient JLayeredPane layeredPane;
    private transient Screen screen;
    private GameEngine gameEngine;
    private Render render;
    private transient JPanel statMenu;
    private GrilleManager grilleManager;
    private Camera camera;
    private transient StatGeneralView statView;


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

    public static void main(String[] args) {
        Metropolis metropolis = new Metropolis();
        metropolis.screen.initInputs(); 
        metropolis.startGame();
    }
}