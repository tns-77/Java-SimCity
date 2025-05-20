package main.java.view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import main.java.model.*;
import main.java.model.Building.Building;

/**
 * {@code StatGeneralView} est un panneau Swing affichant les statistiques générales
 * de la ville : économie, population, satisfaction et infrastructures.
 * Il s'auto-rafraîchit toutes les 300 ms pour maintenir les données à jour.
 */
public class StatGeneralView extends JPanel {

    private final GrilleManager grilleManager;
    private final javax.swing.Timer refreshTimer;
    private long oldBuget;
    private long totalDepenses;
    private int homeless = 0;
    private int population = 0;
    private int zones = 0;
    private int zonesR = 0;
    private int zonesI = 0;
    private int zonesC = 0;
    private int zonesA = 0;
    private int batiments = 0;

    /**
     * Construit un panneau de statistiques générales pour une ville.
     *
     * @param grilleManager le gestionnaire de la grille contenant les données de la ville
     */
    public StatGeneralView(GrilleManager grilleManager) {
        this.grilleManager = grilleManager;
        configurePanel();
        initUIComponents();
        oldBuget = grilleManager.getEconomy().getBudget();
        this.refreshTimer = new javax.swing.Timer(300, e -> refreshStats());
        refreshTimer.start();
    }

    /**
     * Configure l'apparence générale du panneau.
     */
    private void configurePanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(0, 0, 0, 220));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setPreferredSize(new Dimension(400, 700));
    }

    /**
     * Initialise et ajoute les composants graphiques du panneau.
     */
    private void initUIComponents() {
        // Section Économie
        if(grilleManager.getMetropolis().getBegin().getDifficulte()==1) {
            totalDepenses = 100000000 - grilleManager.getEconomy().getBudget();
        } else if (grilleManager.getMetropolis().getBegin().getDifficulte()==2) {
            totalDepenses = 20000000 - grilleManager.getEconomy().getBudget();
        } else if (grilleManager.getMetropolis().getBegin().getDifficulte()==3) {
            totalDepenses = 1000000 - grilleManager.getEconomy().getBudget();
        }
        add(createSectionPanel("ÉCONOMIE",
            createStatLine("Budget", grilleManager.getEconomy().getBudget() + " $"),
            createStatLine("Dépenses", totalDepenses + " $/mois")
        ));

        add(Box.createVerticalStrut(15));

        // Section Population
        homeless = 0;
        population = 0;
        zones = 0;
        for (Citizen citoyen : grilleManager.getPopulation()) {
            if(citoyen.isHomeless()) {
                homeless++;
            }
            population++;
        }
        add(createSectionPanel("POPULATION",
            createStatLine("Habitants", population),
            createStatLine("Demande logements", homeless),
            createStatLine("Zones", getZonesInfo()),
            createStatLine("Criminalité", CriminaliteGlobalStatCalculator.calculerCriminaliteGlobale(grilleManager) + "%"),
            createStatLine("Santé", HealthStatCalculator.calculerSante(grilleManager) + "%"),
            createStatLine("Education", EducationStatCalculator.calculerEducation(grilleManager) + "%")
        ));

        add(Box.createVerticalStrut(15));

        // Section Satisfaction
        add(createSectionPanel("SATISFACTION",
            createStatLine("Générale", PopularityCalculator.calculerPopularite(grilleManager) + "%")
        ));

        add(Box.createVerticalStrut(15));

        // Section Infrastructure
        batiments = 0;
        for (Building batiment : grilleManager.getBuildings()) {
            batiments++;
        }
        add(createSectionPanel("INFRASTRUCTURE",
            createStatLine("Électricité", grilleManager.getUtilityManager().hasElectricity() ? "✔" : "✘"),
            createStatLine("Bâtiments", batiments),
            createStatLine("Pollution", PollutionGlobalStatCalculator.calculerPollutionGlobale(grilleManager) + "%")
        ));
    }

    /**
     * Crée une section avec un titre et plusieurs lignes de statistiques.
     *
     * @param title le titre de la section
     * @param lines les lignes de statistiques
     * @return un panneau contenant les lignes
     */
    private JPanel createSectionPanel(String title, JComponent... lines) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(createTitledBorder(title));
        panel.setOpaque(false);

        for (JComponent line : lines) {
            panel.add(line);
        }
        return panel;
    }

    /**
     * Crée une bordure avec un titre stylisé.
     *
     * @param title le titre à afficher
     * @return la bordure avec style
     */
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
     * Crée une ligne de statistique avec un libellé et une valeur.
     *
     * @param label le nom de la statistique
     * @param value la valeur à afficher
     * @return un panneau contenant le label et la valeur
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

    /**
     * Change la visibilité du panneau et (dés)active le rafraîchissement en conséquence.
     *
     * @param visible {@code true} pour rendre visible, {@code false} sinon
     */
    @Override
    public void setVisible(boolean visible) {
        super.setVisible(visible);
        if (visible) refreshTimer.start();
        else refreshTimer.stop();
    }

    /**
     * Rafraîchit toutes les statistiques affichées à l'écran.
     */
    public void refreshStats() {
        // Économie
        if(grilleManager.getMetropolis().getBegin().getDifficulte()==1) {
            totalDepenses = 100000000 - grilleManager.getEconomy().getBudget();
        } else if (grilleManager.getMetropolis().getBegin().getDifficulte()==2) {
            totalDepenses = 20000000 - grilleManager.getEconomy().getBudget();
        } else if (grilleManager.getMetropolis().getBegin().getDifficulte()==3) {
            totalDepenses = 1000000 - grilleManager.getEconomy().getBudget();
        }
        refreshSection(0, 0, grilleManager.getEconomy().getBudget() + " $");
        refreshSection(0, 1, totalDepenses + " $/mois");
        // Populationhomeless = 0;
        population = 0;
        for (Citizen citoyen : grilleManager.getPopulation()) {
            if(citoyen.isHomeless()) {
                homeless++;
            }
            population++;
        }
        refreshSection(1, 0, population);
        refreshSection(1, 1, homeless);
        refreshSection(1, 2, getZonesInfo());
        refreshSection(1, 3, CriminaliteGlobalStatCalculator.calculerCriminaliteGlobale(grilleManager) + "%");
        refreshSection(1, 4, HealthStatCalculator.calculerSante(grilleManager) + "%");
        refreshSection(1, 5, EducationStatCalculator.calculerEducation(grilleManager) + "%");
        // Satisfaction
        refreshSection(2, 0, PopularityCalculator.calculerPopularite(grilleManager) + "%");
        // Infrastructure
        batiments = 0;
        for (Building batiment : grilleManager.getBuildings()) {
            batiments++;
        }
        refreshSection(3, 0, grilleManager.getUtilityManager().hasElectricity() ? "✔" : "✘");
        refreshSection(3, 1, batiments);
        refreshSection(3, 2, PollutionGlobalStatCalculator.calculerPollutionGlobale(grilleManager) + "%");
    }

    /**
     * Met à jour une valeur dans une ligne d'une section.
     *
     * @param sectionIndex index de la section
     * @param lineIndex    index de la ligne dans la section
     * @param value        nouvelle valeur à afficher
     */
    private void refreshSection(int sectionIndex, int lineIndex, Object value) {
        Component section = getComponent(sectionIndex * 2); // Compte les Box.createVerticalStrut()
        if (section instanceof JPanel) {
            Component line = ((JPanel) section).getComponent(lineIndex);
            if (line instanceof JPanel) {
                Component valueComp = ((JPanel) line).getComponent(1);
                if (valueComp instanceof JTextArea) {
                    ((JTextArea) valueComp).setText(value.toString());
                }
            }
        }
    }

    /**
     * Retourne une chaîne représentant les zones résidentielles, commerciales et industrielles construites.
     *
     * @return description des zones
     */
    private String getZonesInfo() {
        zonesR = 0;
        zonesI = 0;
        zonesC = 0;
        zonesA = 0;
        for (ZoneStatistique zone : grilleManager.getZones()) {
            if(zone.getType().equals("RESIDENTIEL")) {
                zonesR++;
            } else if(zone.getType().equals("INDUSTRIEL")) {
                zonesI++;
            } else if(zone.getType().equals("COMMERCIAL")) {
                zonesC++;
            } else if(zone.getType().equals("AFFAIRES")) {
                zonesA++;
            }
        }
        return String.format("R: %d | C: %d | I: %d | A : %d",
            zonesR,
            zonesC,
            zonesI,
            zonesA
        );
    }

    /**
     * Retourne une description de la couverture des services de police et de pompiers.
     *
     * @return couverture des services
     */
    private String getServicesInfo() {
        return String.format("Police: %d%% | Pompiers: %d%%",
            grilleManager.getServiceManager().getPoliceCoverage(),
            grilleManager.getServiceManager().getFireCoverage());
    }

    /**
     * Retourne une description du nombre d’écoles et d’hôpitaux présents.
     *
     * @return infrastructures publiques
     */
    private String getPublicBuildingsInfo() {
        return String.format("Écoles: %d | Hôpitaux: %d",
            grilleManager.getServiceManager().getEducationPresent(),
            grilleManager.getServiceManager().getHealthPresent());
    }

    /**
     * Inverse la visibilité actuelle du panneau.
     */
    public void toggleVisibility() {
        setVisible(!isVisible());
    }

    /**
     * Force un rafraîchissement graphique du panneau.
     */
    public void updateStats() {
        this.revalidate();
        this.repaint();
    }
}
