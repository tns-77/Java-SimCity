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
    
    

    public String getSelectedZoneType() {
        return selectedZoneType;
    }
}
