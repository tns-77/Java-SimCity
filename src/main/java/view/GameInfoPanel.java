package main.java.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JPanel;

/**
 * Classe GameInfoPanel : affiche les objectifs de la partie selon la difficulté sélectionnée.
 *
 */
public class GameInfoPanel extends JPanel {
    /** Référence à la classe Metropolis pour récupérer dimensions et état. */
    private final Metropolis metropolis;
    /** Référence au panel Begin pour obtenir la difficulté choisie. */
    private final Begin begin;

    /**
     * Constructeur.
     *
     * @param metropolis instance de l'application principale
     * @param begin      panel Begin contenant la valeur de difficulté
     */
    public GameInfoPanel(Metropolis metropolis, Begin begin) {
        this.metropolis = metropolis;
        this.begin = begin;
        setOpaque(false); // transparent pour laisser voir le fond
    }

    /**
     * Surcharge de paintComponent pour dessiner le panneau d'objectifs.
     *
     * @param g contexte graphique fourni par Swing
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        int w = getWidth();
        int h = getHeight();

        // 1) Fond semi-transparent
        g2.setColor(new Color(0, 0, 0, 150));
        g2.fillRect(50, 50, 400, 700);

        // 2) Titre "OBJECTIFS" centré dans le rectangle
        g2.setFont(new Font("Arial", Font.BOLD, 32));
        g2.setColor(Color.WHITE);
        String title = "OBJECTIFS";
        int tw = g2.getFontMetrics().stringWidth(title);
        g2.drawString(title, 50 + (400 - tw) / 2, 120);

        // 3) Sous-titre selon la difficulté
        int diff = begin.getDifficulte();
        String modeLabel;
        switch (diff) {
            case 1 -> modeLabel = "Mode PAISIBLE";
            case 2 -> modeLabel = "Mode NORMALE";
            case 3 -> modeLabel = "Mode DIFFICILE";
            default -> modeLabel = "Mode inconnu";
        }
        g2.setFont(new Font("Arial", Font.ITALIC, 20));
        int sw = g2.getFontMetrics().stringWidth(modeLabel);
        g2.drawString(modeLabel, 50 + (400 - sw) / 2, 160);

        // 4) Objectifs selon la difficulté
        g2.setFont(new Font("Arial", Font.PLAIN, 18));
        int x0 = 70;
        int y0 = 200;
        int lineHeight = 30;
        String[] objs;
        if (diff == 1) {
            objs = new String[] {
                "- Atteindre les 20 Habitants.",
                "- Ne pas descendre en dessous de 50% de popularité."
            };
        } else if (diff == 2) {
            objs = new String[] {
                "- Atteindre les 30 Habitants.",
                "- Ne pas descendre en dessous de 50% de popularité.",
                "- Créer 4 zones différentes."
            };
        } else if (diff == 3) {
            objs = new String[] {
                "- Chaque zone est autosuffisante.",
                "- Pollution globale inférieure à 50%.",
                "- Satisfaction globale au-dessus de 50%."
            };
        } else {
            objs = new String[] { "- Aucune difficulté sélectionnée." };
        }
        for (int i = 0; i < objs.length; i++) {
            g2.drawString(objs[i], x0, y0 + i * lineHeight);
        }
    }
}
