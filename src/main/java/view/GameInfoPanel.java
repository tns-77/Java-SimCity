package main.java.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Classe GameInfoPanel : affiche les objectifs de la partie selon la difficulté sélectionnée.
 *
 * <p>Ce panneau Swing est construit dans le constructeur et utilise des composants
 * JLabel pour afficher le titre, le sous-titre et les objectifs.</p>
 */
public class GameInfoPanel extends JPanel {
    private final Metropolis metropolis;
    private final Begin begin;

    /**
     * Constructeur.
     *
     * @param metropolis instance principale contenant les dimensions et l'état du jeu
     * @param begin      panel Begin contenant la valeur de difficulté
     */
    public GameInfoPanel(Metropolis metropolis, Begin begin) {
        this.metropolis = metropolis;
        this.begin = begin;
        configurePanel();
        initUIComponents();
    }

    /**
     * Configure l'apparence générale du panneau.
     */
    private void configurePanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(0, 0, 0, 150));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        setPreferredSize(new Dimension(600, 300));
    }

    /**
     * Initialise et ajoute les composants graphiques du panneau.
     */
    private void initUIComponents() {
        // Titre
        JLabel title = new JLabel("OBJECTIFS");
        title.setFont(new Font("Arial", Font.BOLD, 32));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(CENTER_ALIGNMENT);
        add(title);
        add(Box.createVerticalStrut(15));

        // Sous-titre selon difficulté
        int diff = begin.getDifficulte();
        String modeLabel;
        switch (diff) {
            case 1 -> modeLabel = "Mode PAISIBLE";
            case 2 -> modeLabel = "Mode NORMALE";
            case 3 -> modeLabel = "Mode DIFFICILE";
            default -> modeLabel = "Mode inconnu";
        }
        JLabel subtitle = new JLabel(modeLabel);
        subtitle.setFont(new Font("Arial", Font.ITALIC, 20));
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setAlignmentX(CENTER_ALIGNMENT);
        add(subtitle);
        add(Box.createVerticalStrut(20));

        // Objectifs
        String[] objs;
        if (diff == 1) {
            objs = new String[]{
                "Atteindre les 20 Habitants.",
                "Ne pas descendre en dessous de 50% de popularité."
            };
        } else if (diff == 2) {
            objs = new String[]{
                "Atteindre les 30 Habitants" + "(en cours : )" + metropolis.getGrilleManager().getNewPopulation().size(),
                "Ne pas descendre en dessous de 50% de popularité.",
                "Créer 4 zones différentes."
            };
        } else if (diff == 3) {
            objs = new String[]{
                "Chaque zone est autosuffisante.",
                "Pollution globale inférieure à 50%.",
                "Satisfaction globale au-dessus de 50%."
            };
        } else {
            objs = new String[]{"Aucune difficulté sélectionnée."};
        }
        for (String obj : objs) {
            JLabel objLabel = new JLabel("- " + obj);
            objLabel.setFont(new Font("Arial", Font.PLAIN, 18));
            objLabel.setForeground(Color.WHITE);
            objLabel.setAlignmentX(LEFT_ALIGNMENT);
            add(objLabel);
            add(Box.createVerticalStrut(10));
        }
    }
}
