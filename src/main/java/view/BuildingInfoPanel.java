package main.java.view;

import java.awt.*;
import javax.swing.*;
import main.java.model.Building.*;

public class BuildingInfoPanel extends JPanel {
    private final JLabel titleLabel = new JLabel();
    private final JTextArea detailsArea = new JTextArea();
    private final JButton btnGeneralStats = new JButton("📊 Stats Générales");
    private final JButton btnSpecificStats = new JButton("🔍 Détails Spécifiques");
    private Building currentBuilding;
    private boolean showingGeneralStats = true;

    public BuildingInfoPanel() {
        setLayout(new BorderLayout());
        setOpaque(true);
        setBackground(new Color(30, 30, 30, 220));
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(80, 80, 80, 150)),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        setPreferredSize(new Dimension(280, 240));

        // Configuration du titre
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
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
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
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
        if (building == null) return;
        this.currentBuilding = building;
        titleLabel.setText(building.getClass().getSimpleName() + " (Niv. " + building.getLevel() + ")");
        toggleStats(showingGeneralStats);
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
            if (currentBuilding instanceof CompanyBuilding cb) {
                info.append("\n🏢 [Entreprise]\n");
                info.append("💵 Revenus: ").append(cb.getRevenue()).append(" $/mois\n");
                info.append("📉 Coûts: ").append(cb.getOperationalCost()).append(" $/mois\n");
                info.append("📊 Profit: ").append(cb.calculateProfit()).append(" $/mois\n");
                info.append("🌍 Pollution: ").append(cb.getPollutionLevel()).append("\n");
            } else if (currentBuilding instanceof ResidentialBuilding rb) {
                info.append("\n🏠 [Bâtiment Résidentiel]\n");
                info.append("😊 Bonheur: ").append(String.format("%.2f", rb.getHappinessLevel() * 100)).append("%\n");
                info.append("👨‍👩‍👧‍👦 Résidents: ").append(rb.getResidents().size()).append("/").append(rb.getMaxResidents()).append("\n");
            } else if (currentBuilding instanceof ResourceBuilding rb) {
                info.append("\n🏭 [Usine]\n");
                info.append("🔄 Ressource: ").append(rb.getResourceType() != null ? rb.getResourceType().toString() : "N/A").append("\n");
                info.append("⚙️ Production: ").append(rb.getProductionRate()).append(" unités/cycle\n");
            } else if (currentBuilding instanceof ServiceBuilding sb) {
                info.append("\n🏢 [Service Public]\n");
                info.append("🏆 Service: ").append(sb.getServiceType() != null ? sb.getServiceType().toString() : "N/A").append("\n");
                info.append("📈 Qualité: ").append(String.format("%.2f", sb.getServiceQuality() * 100)).append("%\n");
                info.append("📡 Couverture: ").append(sb.getCoverageArea()).append(" blocs\n");
            }
        }

        detailsArea.setText(info.toString());
        detailsArea.setCaretPosition(0); // 🔥 S'assure que le texte commence en haut
        detailsArea.revalidate();
        detailsArea.repaint();
    }
}
