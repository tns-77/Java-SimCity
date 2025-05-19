package main.java.view;

import java.awt.*;
import javax.swing.*;

public class ZoneSelectionPanel extends JPanel {
    private Metropolis metropolis;
    private String selectedZoneType = null;

    public ZoneSelectionPanel(Metropolis metropolis) {
        this.metropolis = metropolis;
        setLayout(new FlowLayout());
        setBackground(new Color(50, 50, 50, 200)); // Fond semi-transparent
        setPreferredSize(new Dimension(metropolis.getWidth(), 50)); // Hauteur de la barre

        // Création des boutons
        add(createZoneButton("🏠 Résidentiel", "RESIDENTIEL"));
        add(createZoneButton("🏬 Commercial", "COMMERCIAL"));
        add(createZoneButton("🏭 Industriel", "INDUSTRIEL"));
        add(createZoneButton("📈 Affaires", "AFFAIRES"));
        add(createStatButton("Objectifs")); 
    }

    private JButton createZoneButton(String label, String type) {
        JButton button = new JButton(label);
        button.addActionListener(e -> {
            System.out.println("Zone sélectionnée : " + type);
            metropolis.getZoneSelectionController().activatezone(type);
            metropolis.getScreen().requestFocusInWindow();

        });
        return button;
    }

    private JButton createStatButton( String type) {
        JButton statButton = new JButton(type);
        statButton.addActionListener(e -> {
    JFrame statsFrame = new JFrame("Statistiques");
    statsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // ferme juste la fenêtre stats

    GameInfoPanel gameInfoPanel = new GameInfoPanel(metropolis, metropolis.getBegin()); // tu peux passer Metropolis si besoin
    statsFrame.add(gameInfoPanel);

    statsFrame.pack(); // adapte la taille à ton panel
    statsFrame.setLocationRelativeTo(null); // centre la fenêtre
    statsFrame.setVisible(true);
    statsFrame.setResizable(false);

    });
    return statButton; 
    }

    
    

    public String getSelectedZoneType() {
        return selectedZoneType;
    }
}
