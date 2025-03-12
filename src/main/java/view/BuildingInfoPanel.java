package main.java.view;

import java.awt.*;
import javax.swing.*;
import main.java.model.Building.Building;
import main.java.model.Building.CompanyBuilding;
import main.java.model.Building.ResidentialBuilding;
import main.java.model.Building.ResourceBuilding;
import main.java.model.Building.ServiceBuilding;

public class BuildingInfoPanel extends JPanel {
    private final JLabel titleLabel = new JLabel();
    private final JTextArea detailsArea = new JTextArea();
    private final JButton btnGeneralStats = new JButton("📊 Stats Générales");
    private final JButton btnSpecificStats = new JButton("🔍 Détails Spécifiques");
    private Building currentBuilding;
    private boolean showingGeneralStats = true; // Par défaut, on affiche les stats générales

    public BuildingInfoPanel() {
        setLayout(new BorderLayout());
        setOpaque(true);
        setBackground(new Color(30, 30, 30, 220));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 80, 80, 150)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        setPreferredSize(new Dimension(260, 220)); // Taille ajustée

        // Configuration du titre
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(titleLabel, BorderLayout.NORTH);

        // Configuration des détails
        detailsArea.setEditable(false);
        detailsArea.setOpaque(true);
        detailsArea.setBackground(new Color(30, 30, 30)); // Fond foncé
        detailsArea.setForeground(Color.WHITE);
        detailsArea.setFont(new Font("Arial", Font.PLAIN, 12));
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(detailsArea);
        scrollPane.setOpaque(true);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBackground(new Color(30, 30, 30)); // Cohérence avec le fond du panel
        add(scrollPane, BorderLayout.CENTER);

        // Boutons pour changer d'affichage
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2));
        buttonPanel.setOpaque(false);
        buttonPanel.add(btnGeneralStats);
        buttonPanel.add(btnSpecificStats);
        add(buttonPanel, BorderLayout.SOUTH);

        // Ajout des actions aux boutons
        btnGeneralStats.addActionListener(e -> toggleStats(true));
        btnSpecificStats.addActionListener(e -> toggleStats(false));
    }

    public void updateInfo(Building building) {
        this.currentBuilding = building;
        titleLabel.setText(building.getClass().getSimpleName() + " (Niv. " + building.getLevel() + ")");
        toggleStats(showingGeneralStats); // Met à jour selon l'affichage actuel
    }

    private void toggleStats(boolean showGeneral) {
        if (currentBuilding == null) return;

        showingGeneralStats = showGeneral;
        StringBuilder info = new StringBuilder();

        if (showGeneral) {
            info.append("📍 Position: (").append(currentBuilding.getXpos()).append(", ").append(currentBuilding.getYpos()).append(")\n");
            info.append("🔹 Taille: ").append(currentBuilding.getWidth()).append(" x ").append(currentBuilding.getHeight()).append("\n");
            info.append("📶 Niveau: ").append(currentBuilding.getLevel()).append("\n");
            info.append("❤ Santé: ").append(currentBuilding.getHealth()).append("%\n");
            info.append("👥 Employés: ").append(currentBuilding.getEmployees().size()).append("/").append(currentBuilding.getHumanCapacity()).append("\n");
            info.append("⚡ Électricité: ").append(currentBuilding.isAccesElectricity() ? "✔" : "✘").append("\n");
            info.append("💧 Eau: ").append(currentBuilding.isAccesWater() ? "✔" : "✘").append("\n");
            info.append("💰 Coût de maintenance: ").append(currentBuilding.getCostMaintainingBuilding()).append("$/mois\n");
        } else {
            if (currentBuilding instanceof CompanyBuilding) {
                CompanyBuilding cb = (CompanyBuilding) currentBuilding;
                info.append("\n🏢 [Entreprise]\n");
                info.append("💵 Revenus: ").append(cb.getRevenue()).append(" $/mois\n");
                info.append("📉 Coûts: ").append(cb.getOperationalCost()).append(" $/mois\n");
                info.append("📊 Profit: ").append(cb.calculateProfit()).append(" $/mois\n");
                info.append("🌍 Pollution: ").append(cb.getPollutionLevel()).append("\n");
            } else if (currentBuilding instanceof ResidentialBuilding) {
                ResidentialBuilding rb = (ResidentialBuilding) currentBuilding;
                info.append("\n🏠 [Bâtiment Résidentiel]\n");
                info.append("😊 Bonheur: ").append(rb.getHappinessLevel() * 100).append("%\n");
                info.append("👨‍👩‍👧‍👦 Résidents: ").append(rb.getResidents().size()).append("/").append(rb.getMaxResidents()).append("\n");
            } else if (currentBuilding instanceof ResourceBuilding) {
                ResourceBuilding rb = (ResourceBuilding) currentBuilding;
                info.append("\n🏭 [Usine]\n");
                info.append("🔄 Ressource: ").append(rb.getResourceType()).append("\n");
                info.append("⚙️ Production: ").append(rb.getProductionRate()).append(" unités/cycle\n");
            } else if (currentBuilding instanceof ServiceBuilding) {
                ServiceBuilding sb = (ServiceBuilding) currentBuilding;
                info.append("\n🏢 [Service Public]\n");
                info.append("🏆 Service: ").append(sb.getServiceType()).append("\n");
                info.append("📈 Qualité: ").append(sb.getServiceQuality() * 100).append("%\n");
                info.append("📡 Couverture: ").append(sb.getCoverageArea()).append(" blocs\n");
            }
        }

        detailsArea.setText(info.toString());
        detailsArea.revalidate();
        detailsArea.repaint();
    }
}
