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
        add(createGraphButton("Graphes"));
    }

    private JButton createZoneButton(String label, String type) {
        JButton button = new JButton(label);
        button.addActionListener(e -> {
            // System.out.println("Zone sélectionnée : " + type);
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
    metropolis.getScreen().requestFocusInWindow();


    });
    return statButton; 
    }

private JButton createGraphButton(String type) {
    JButton graphButton = new JButton(type);
    graphButton.addActionListener(e -> {
        JFrame statsFrame = new JFrame("Graphes");
        statsFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        metropolis.getScreen().requestFocusInWindow();

        // CardLayout pour gérer le switch entre panels
        CardLayout cardLayout = new CardLayout();
        JPanel cardPanel = new JPanel(cardLayout);

        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.setBorder(BorderFactory.createTitledBorder("Graphe représentant l'évolution de la statistique Polution en fonction du temps  "));
        panel1.add(new GraphPanelTemps(metropolis.getPollutionTracker().getPollutionData()), BorderLayout.CENTER);


        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.setBorder(BorderFactory.createTitledBorder("Graphe représentant l'évolution de la statistique Popularité en fonction du temps  "));
        panel2.add(new GraphPanelTemps(metropolis.getPopularityTracker().getPopularityData()), BorderLayout.CENTER);

        JPanel panel3 = new JPanel(new BorderLayout());
        panel3.setBorder(BorderFactory.createTitledBorder("Graphe représentant l'évolution de l'économie en fonction du temps  "));
        panel3.add(new GraphPanelTemps(metropolis.getEconomyTracker().getEconomyData()), BorderLayout.CENTER);

        cardPanel.add(panel1, "panel1");
        cardPanel.add(panel2, "panel2");
        cardPanel.add(panel3, "panel3");

        // Bouton pour changer de panel
        JButton switchButton = new JButton("Changer de panel");
        final int totalPanels = 3;
        final int[] currentIndex = {1};

        switchButton.addActionListener(ev -> {
            currentIndex[0]++;
            if (currentIndex[0] > totalPanels) {
                currentIndex[0] = 1;
            }
            cardLayout.show(cardPanel, "panel" + currentIndex[0]);
        });

        statsFrame.setLayout(new BorderLayout());
        statsFrame.add(cardPanel, BorderLayout.CENTER);
        statsFrame.add(switchButton, BorderLayout.SOUTH);

        statsFrame.pack();
        statsFrame.setLocationRelativeTo(null);
        statsFrame.setVisible(true);
        statsFrame.setResizable(false);
    });
    return graphButton;
}




    
    

    public String getSelectedZoneType() {
        return selectedZoneType;
    }
}
