package main.java.view;

import java.awt.*;
import javax.swing.*;
import main.java.model.Building.Building;

public class BuildingInfoPanel extends JPanel {
    private final JLabel titleLabel = new JLabel();
    private final JTextArea detailsArea = new JTextArea();

    public BuildingInfoPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false); // Permet la transparence
        setBackground(new Color(30, 30, 30, 220)); // RGBA (A = transparence)
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 80, 80, 150)), // Bordure semi-transparente
            BorderFactory.createEmptyBorder(5, 10, 5, 10) // Marge interne
        ));
        setPreferredSize(new Dimension(200, 100));

        // Configuration du titre
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(titleLabel);

        // Configuration des détails
        detailsArea.setEditable(false);
        detailsArea.setOpaque(false);
        detailsArea.setForeground(Color.WHITE);
        detailsArea.setFont(new Font("Arial", Font.PLAIN, 12));
        add(detailsArea);
    }

    public void updateInfo(Building building) {
        titleLabel.setText(building.getClass().getSimpleName() + " (Niv. " + building.getLevel() + ")");
        detailsArea.setText(
            "Santé: " + building.getHealth() + "%\n" +
            "Employés: " + building.getEmployees().size() + "/" + building.getHumanCapacity() + "\n" +
            "Électricité: " + (building.isAccesElectricity() ? "✔" : "✘") + "\n" +
            "Eau: " + (building.isAccesWater() ? "✔" : "✘") + "\n" +
            "Maintenance: " + building.getCostMaintainingBuilding() + "$/mois"
        );
    }
}