package main.java.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Toolkit;
import java.util.Timer;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JLayeredPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.TitledBorder;
import main.java.GameEngine;
import main.java.model.Camera;
import main.java.model.GrilleManager;
import main.java.model.SatisfactionManager;

public class Metropolis extends JFrame {
    private JLayeredPane layeredPane;
    private Screen screen;
    private GameEngine gameEngine;
    private Render render;
    private JPanel statMenu;
    private GrilleManager grilleManager;
    private Camera camera;
    private Timer statsTimer;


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

    /**
     * Crée le panneau de statistiques semi-transparent :
     * - Sections économie/population/satisfaction/infrastructure
     * - Données liées aux managers via {@link GrilleManager}
     * - Positionné dans PALETTE_LAYER au-dessus du jeu
     */
    private void initStatMenu() {
    statMenu = new JPanel();
    statMenu.setLayout(new BoxLayout(statMenu, BoxLayout.Y_AXIS));
    statMenu.setBackground(new Color(0, 0, 0, 220));
    statMenu.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    // Section Économie
    JPanel economyPanel = createSectionPanel("ÉCONOMIE");
    economyPanel.add(createStatLine("Budget", grilleManager.getEconomy().getBudget() + " $"));
    economyPanel.add(createStatLine("Coût maintenance", grilleManager.getServiceManager().getTotalMaintenanceCost() + " $/mois"));

    // Section Population
    JPanel populationPanel = createSectionPanel("POPULATION");
    populationPanel.add(createStatLine("Habitants", grilleManager.getPopulationManager().getPopulation()));
    populationPanel.add(createStatLine("Demande résidentielle", grilleManager.getPopulationManager().getResidentialDemand()));
    populationPanel.add(createStatLine("Zones construites", 
        "R: " + grilleManager.getPopulationManager().getResidentialZoneConstructed() + " | " +
        "C: " + grilleManager.getPopulationManager().getCommercialZoneConstructed()  + " | " +
        "I: "+grilleManager.getPopulationManager().getIndustrialZoneConstructed()   ));

    // Section Satisfaction
    JPanel satisfactionPanel = createSectionPanel("SATISFACTION");
    satisfactionPanel.add(createStatLine("Générale", SatisfactionManager.getSatisfaction() + "%"));
    satisfactionPanel.add(createStatLine("Services", 
        "Police: " + grilleManager.getServiceManager().getPoliceCoverage() + "% | " +
        "Pompiers: " + grilleManager.getServiceManager().getFireCoverage() + "%"));

    // Section Infrastructure
    JPanel infrastructurePanel = createSectionPanel("INFRASTRUCTURE");
    infrastructurePanel.add(createStatLine("Électricité", grilleManager.getUtilityManager().hasElectricity() ? "✔" : "✘"));
    infrastructurePanel.add(createStatLine("Eau", grilleManager.getUtilityManager().hasWater() ? "✔" : "✘"));
    infrastructurePanel.add(createStatLine("Bâtiments publics", 
        "Écoles: "+  grilleManager.getServiceManager().getEducationPresent()+ " | " +
        "Hôpitaux: " + grilleManager.getServiceManager().getHealthPresent()));

    // Assemblage des sections
    statMenu.add(economyPanel);
    statMenu.add(Box.createVerticalStrut(10));
    statMenu.add(populationPanel);
    statMenu.add(Box.createVerticalStrut(10));
    statMenu.add(satisfactionPanel);
    statMenu.add(Box.createVerticalStrut(10));
    statMenu.add(infrastructurePanel);

    statMenu.setSize(400, 500);
    statMenu.setVisible(false);
    layeredPane.add(statMenu, JLayeredPane.PALETTE_LAYER);
}

// Méthodes utilitaires
private JPanel createSectionPanel(String title) {
    JPanel panel = new JPanel();
    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    panel.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(new Color(150, 150, 150, 100)), 
        title,
        TitledBorder.LEFT,
        TitledBorder.TOP,
        new Font("Arial", Font.BOLD, 12),
        new Color(200, 200, 200)));
    panel.setOpaque(false);
    return panel;
}

private JPanel createStatLine(String label, Object value) {
    JPanel line = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 2));
    line.setOpaque(false);
    
    JLabel nameLabel = new JLabel(label + ": ");
    nameLabel.setForeground(new Color(200, 200, 200));
    
    JTextArea valueArea = new JTextArea(value.toString());
    valueArea.setEditable(false);
    valueArea.setFocusable(false);
    valueArea.setForeground(Color.WHITE);
    valueArea.setFont(new Font("Arial", Font.PLAIN, 12));
    valueArea.setOpaque(false);

    line.add(nameLabel);
    line.add(valueArea);
    return line;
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