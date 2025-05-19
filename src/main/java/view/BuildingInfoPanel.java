package main.java.view;

import java.awt.*;
import javax.swing.*;
import main.java.model.Building.*;
import main.java.model.ZoneStatistique;

public class BuildingInfoPanel extends JPanel {
    private final JLabel titleLabel = new JLabel();
    private final JTextArea detailsArea = new JTextArea();
    private final JButton btnGeneralStats = new JButton("📊 Stats Générales");
    private final JButton btnSpecificStats = new JButton("🔍 Détails Spécifiques");
    private final JButton btnConnexion = new JButton("⚡ Connexion électrique");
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

        // Titre
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 14));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(titleLabel, BorderLayout.NORTH);

        // Zone de texte
        detailsArea.setEditable(false);
        detailsArea.setOpaque(true);
        detailsArea.setBackground(new Color(30, 30, 30));
        detailsArea.setForeground(Color.WHITE);
        detailsArea.setFont(new Font("Arial", Font.PLAIN, 12));
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        JScrollPane scrollPane = new JScrollPane(detailsArea);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        add(scrollPane, BorderLayout.CENTER);

        // Boutons de stats
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2));
        buttonPanel.setOpaque(false);
        buttonPanel.add(btnGeneralStats);
        buttonPanel.add(btnSpecificStats);
        add(buttonPanel, BorderLayout.SOUTH);

        // Actions
        btnGeneralStats.addActionListener(e -> toggleStats(true));
        btnSpecificStats.addActionListener(e -> toggleStats(false));
        btnConnexion.addActionListener(e -> {
            if (currentBuilding instanceof ElectricalFactory factory) {
                showConnectionDialog(factory);
            }
        });
    }

    public void updateInfo(Building building) {
        this.currentBuilding = building;
        this.remove(btnConnexion);  // Nettoyage systématique

        if (building == null) return;

        titleLabel.setText(building.getClass().getSimpleName() + " (Niv. " + building.getLevel() + ")");
        toggleStats(showingGeneralStats);

        if (building instanceof ElectricalFactory) {
            this.add(btnConnexion, BorderLayout.EAST); // Affichage uniquement pour usine
        }

        revalidate();
        repaint();
    }

    private void toggleStats(boolean showGeneral) {
        if (currentBuilding == null) return;
        showingGeneralStats = showGeneral;

        StringBuilder info = new StringBuilder();

        if (showGeneral) {
            info.append("📍 Position: (").append(currentBuilding.getXpos()).append(", ").append(currentBuilding.getYpos()).append(")\n");
            info.append("📶 Niveau: ").append(currentBuilding.getLevel()).append("\n");
            info.append("❤ Santé: ").append(currentBuilding.getHealth()).append("%\n");
            info.append("👥 Employés: ").append(currentBuilding.getEmployees().size()).append("/").append(currentBuilding.getHumanCapacity()).append("\n");
            info.append("⚡ Électricité: ").append(currentBuilding.isAccesElectricity() ? "✔" : "✘").append("\n");
            info.append("💧 Eau: ").append(currentBuilding.isAccesWater() ? "✔" : "✘").append("\n");
            info.append("💰 Coût de maintenance: ").append(currentBuilding.getCostMaintainingBuilding()).append("$/mois\n");
            info.append("💼 Fonds disponibles: ").append(String.format("%.2f", currentBuilding.getFunds())).append(" $\n");
            info.append("⛔ Statut: ").append(currentBuilding.isActif()== false ? "À l'arrêt" : "Actif").append("\n");
        } else {
            if (currentBuilding instanceof CompanyBuilding cb) {
                info.append("\n🏢 [Entreprise]\n");
                info.append("📉 Coûts: ").append(cb.getOperationalCost()).append(" $/mois\n");
                info.append("📊 Profit: ").append(cb.calculateProfit()).append(" $/mois\n");
                info.append("🌍 Pollution: ").append(cb.getPollutionLevel()).append("\n");
            } else if (currentBuilding instanceof ResidentialBuilding rb) {
                info.append("\n🏠 [Bâtiment Résidentiel]\n");
                info.append("😊 Bonheur: ").append(String.format("%.2f", rb.getHappinessLevel() * 100)).append("%\n");
                info.append("👨‍👩‍👧‍👦 Résidents: ").append(rb.getResidents().size()).append("/").append(rb.getMaxResidents()).append("\n");
            }
            if (currentBuilding instanceof Bank || currentBuilding instanceof Mall || currentBuilding instanceof Airport || currentBuilding instanceof Cinema || currentBuilding instanceof Garden || currentBuilding instanceof Museum || currentBuilding instanceof Stadium || currentBuilding instanceof Store || currentBuilding instanceof ElectricalFactory || currentBuilding instanceof ChimicalFactory || currentBuilding instanceof CompanyBuilding || currentBuilding instanceof FactoryBuilding) {
                info.append("💵 Revenus: ").append(currentBuilding.getRevenue()).append(" $/mois\n");
                info.append("💵 Revenus Cumulés: ").append(currentBuilding.getTotalrevenue()).append(" $\n"); 
            }
            if (!currentBuilding.isRevenueGenerating()) {
                info.append("🏛 Subvention estimée: 2000 $/mois\n"); // Valeur par défaut (modifiable dans panel plus tard)
            }
        }

        detailsArea.setText(info.toString());
        detailsArea.setCaretPosition(0);
    }

    private void showConnectionDialog(ElectricalFactory factory) {
        ZoneStatistique zone = factory.getZone();
        if (zone == null) {
            JOptionPane.showMessageDialog(this, "Aucune zone associée à cette usine.", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        int fluxDispo = factory.getFluxDisponible();
        int fluxUtilise = factory.getFluxUtilise();

        for (Building b : zone.getBuildingsDansZone()) {
            if (b == factory) continue;

            int besoin = b.getElectricityDemand();
            boolean selectionne = factory.getAlimentesManuellement().contains(b);
            JCheckBox box = new JCheckBox(b.getClass().getSimpleName() + " (" + besoin + " MW)", selectionne);

            if (!selectionne && !factory.peutAjouter(b)) {
                box.setEnabled(false);
                box.setToolTipText("Capacité maximale atteinte");
            }

            box.addActionListener(e -> {
                factory.toggleAlimentation(b);
                updateInfo(factory);
            });

            panel.add(box);
        }

        JLabel fluxLabel = new JLabel("⚡ Flux utilisé : " + fluxUtilise + " / " + fluxDispo + " MW");
        fluxLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(Box.createVerticalStrut(10));
        panel.add(fluxLabel);

        JOptionPane.showMessageDialog(this, panel, "🔌 Connexions électriques", JOptionPane.PLAIN_MESSAGE);
    }
}
