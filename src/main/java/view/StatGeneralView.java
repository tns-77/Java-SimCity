package main.java.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import main.java.model.GrilleManager;

/**
 * Panel autonome d'affichage des statistiques en temps réel de la ville.
 * Gère son propre rafraîchissement automatique et son layout.
 */
public class StatGeneralView extends JPanel {

    private final GrilleManager grilleManager;
    private final transient javax.swing.Timer refreshTimer;

    public StatGeneralView(GrilleManager grilleManager) {
        this.grilleManager = grilleManager;
        configurePanel();
        initUIComponents();
        this.refreshTimer = new javax.swing.Timer(300, e -> refreshStats()); 
        refreshTimer.start();
    }

    private void configurePanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(0, 0, 0, 220));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setPreferredSize(new Dimension(400, 500));
    }
    

    /**
     * Initialise et organise les composants de l'interface
     */
    private void initUIComponents() {
        // Section Économie
        add(createSectionPanel("ÉCONOMIE",
            createStatLine("Budget", grilleManager.getEconomy().getBudget() + " $"),
            createStatLine("Dépenses", grilleManager.getServiceManager().getTotalMaintenanceCost() + " $/mois")
        ));

        add(Box.createVerticalStrut(15));

        // Section Population
        add(createSectionPanel("POPULATION",
            createStatLine("Habitants", grilleManager.getPopulationManager().getPopulation()),
            createStatLine("Demande logements", grilleManager.getPopulationManager().getResidentialDemand()),
            createStatLine("Zones construites", getZonesInfo())
        ));

        add(Box.createVerticalStrut(15));

        // Section Satisfaction
        add(createSectionPanel("SATISFACTION",
            createStatLine("Générale", grilleManager.getSatisfactionManager().getSatisfaction() + "%"),
            createStatLine("Services", getServicesInfo())
        ));

        add(Box.createVerticalStrut(15));

        // Section Infrastructure
        add(createSectionPanel("INFRASTRUCTURE",
            createStatLine("Électricité", grilleManager.getUtilityManager().hasElectricity() ? "✔" : "✘"),
            createStatLine("Eau", grilleManager.getUtilityManager().hasWater() ? "✔" : "✘"),
            createStatLine("Bâtiments", getPublicBuildingsInfo())
        ));
    }

    private JPanel createSectionPanel(String title, JComponent... lines) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(createTitledBorder(title));
        panel.setOpaque(false);
        
        for(JComponent line : lines) {
            panel.add(line);
        }
        return panel;
    }
    
    private TitledBorder createTitledBorder(String title) {
        return BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(150, 150, 150, 100)),
            title,
            TitledBorder.LEFT,
            TitledBorder.TOP,
            new Font("Arial", Font.BOLD, 12),
            new Color(200, 200, 200)
        );
    }
     /**
     * Construit une ligne de statistique label+valeur
     * 
     * @param label Libellé descriptif
     * @param value Valeur à afficher
     * @return Un panel contenant les deux éléments formatés
     */
    private JPanel createStatLine(String label, Object value) {
        JPanel line = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        line.setOpaque(false);
        
        JLabel nameLabel = new JLabel(label);
        nameLabel.setForeground(new Color(180, 180, 180));
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        
        JTextArea valueArea = new JTextArea(value.toString());
        valueArea.setEditable(false);
        valueArea.setFocusable(false);
        valueArea.setForeground(Color.WHITE);
        valueArea.setFont(new Font("Arial", Font.PLAIN, 14));
        valueArea.setOpaque(false);

        line.add(nameLabel);
        line.add(valueArea);
        return line;
    }

   

    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if(visible) refreshTimer.start();
        else refreshTimer.stop();
    }
     /**
     * Déclenche une actualisation complète de toutes les statistiques affichées
     */
    public void refreshStats() {
        refreshSection(0, 0, grilleManager.getEconomy().getBudget() + " $");
        refreshSection(0, 1, grilleManager.getServiceManager().getTotalMaintenanceCost() + " $/mois");
        
        refreshSection(1, 0, grilleManager.getPopulationManager().getPopulation());
        refreshSection(1, 1, grilleManager.getPopulationManager().getResidentialDemand());
        refreshSection(1, 2, getZonesInfo());
        
        refreshSection(2, 0, grilleManager.getSatisfactionManager().getSatisfaction() + "%");
        refreshSection(2, 1, getServicesInfo());
        
        refreshSection(3, 0, grilleManager.getUtilityManager().hasElectricity() ? "✔" : "✘");
        refreshSection(3, 1, grilleManager.getUtilityManager().hasWater() ? "✔" : "✘");
        refreshSection(3, 2, getPublicBuildingsInfo());
    }
    /**
     * Met à jour une ligne spécifique dans une section donnée
     * 
     * @param sectionIndex Index de la section (0-Économie, 1-Population...)
     * @param lineIndex Index de la ligne dans la section
     * @param value Nouvelle valeur à afficher
     */
    private void refreshSection(int sectionIndex, int lineIndex, Object value) {
        Component section = getComponent(sectionIndex * 2); // Compte les espaces
        if(section instanceof JPanel) {
            Component line = ((JPanel) section).getComponent(lineIndex);
            if(line instanceof JPanel) {
                Component valueComponent = ((JPanel) line).getComponent(1);
                if(valueComponent instanceof JTextArea) {
                    ((JTextArea) valueComponent).setText(value.toString());
                }
            }
        }
    }

    // Méthodes utilitaires pour formater les données
    private String getZonesInfo() {
        return String.format("R: %d | C: %d | I: %d",
            grilleManager.getPopulationManager().getResidentialZoneConstructed(),
            grilleManager.getPopulationManager().getCommercialZoneConstructed(),
            grilleManager.getPopulationManager().getIndustrialZoneConstructed());
    }

    private String getServicesInfo() {
        return String.format("Police: %d%% | Pompiers: %d%%",
            grilleManager.getServiceManager().getPoliceCoverage(),
            grilleManager.getServiceManager().getFireCoverage());
    }

    private String getPublicBuildingsInfo() {
        return String.format("Écoles: %d | Hôpitaux: %d",
            grilleManager.getServiceManager().getEducationPresent(),
            grilleManager.getServiceManager().getHealthPresent());
    }

    public void toggleVisibility() {
        setVisible(!isVisible());
    }

    public void updateStats() {
        // Rafraîchir l'affichage du panneau de statistiques
        this.revalidate();
        this.repaint();
    }
}