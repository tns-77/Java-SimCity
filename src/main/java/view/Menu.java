package main.java.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

/**
 * La classe {@code Menu} représente l'écran de menu principal du jeu SimCity.
 * Elle permet à l'utilisateur de lancer une partie, d'accéder aux options ou de quitter le jeu.
 * Elle gère également l'affichage graphique du menu ainsi que les clics de souris sur les boutons.
 */
public class Menu extends JPanel {

    /** Référence à la fenêtre principale de l'application. */
    private Metropolis metropolis;

    /** Image d'arrière-plan du menu. */
    private Image backGroundImage;

    /** Rectangle représentant le bouton "Play". */
    private Rectangle bPlay;

    /** Rectangle représentant le bouton "Option". */
    private Rectangle bOption;

    /** Rectangle représentant le bouton "Quit". */
    private Rectangle bQuit;

    /**
     * Constructeur du menu principal.
     *
     * @param metropolis Référence à l'objet principal de l'application, utilisé pour les dimensions et le changement d'état.
     */
    public Menu(Metropolis metropolis) {
        backGroundImage = new ImageIcon(Metropolis.findValidPath("asset/V1/SimCity.png")).getImage();
        bPlay = new Rectangle(metropolis.getWidth() / 2 - 150 / 2, metropolis.getHeight() / 4 - 50 / 2, 150, 50);
        bOption = new Rectangle(metropolis.getWidth() / 2 - 150 / 2, 2 * metropolis.getHeight() / 4 - 50 / 2, 150, 50);
        bQuit = new Rectangle(metropolis.getWidth() / 2 - 150 / 2, 3 * metropolis.getHeight() / 4 - 50 / 2, 150, 50);
        this.metropolis = metropolis;
    }

    /**
     * Méthode appelée lorsqu'un clic de souris est détecté.
     * Elle vérifie si le clic est à l'intérieur d'un des boutons et agit en conséquence :
     * démarrer le jeu, ouvrir les options ou quitter l'application.
     *
     * @param x Position X du clic de souris.
     * @param y Position Y du clic de souris.
     */
    public void mouseClicked(int x, int y) {
        if (bPlay.contains(x, y)) {
            GameStates.gameState = GameStates.GAME;
            metropolis.initWindow2();
            metropolis.showTimerButtons();
            metropolis.setTimerRunning(true);
            metropolis.getScreen().requestFocus();
        }
        else if (bOption.contains(x, y)) {
            GameStates.gameState = GameStates.OPTION;
        } else if (bQuit.contains(x, y)) {
            System.exit(0);
        }
    }

    /**
     * Méthode appelée pour afficher le menu à l'écran.
     *
     * @param g Contexte graphique utilisé pour dessiner les éléments du menu.
     */
    public void render(Graphics g) {
        g.drawImage(backGroundImage, 0, 0, metropolis.getWidth(), metropolis.getHeight(), null);

        g.setColor(Color.ORANGE);
        g.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 42));
        String title = "SimCity";
        int titleWidth = g.getFontMetrics().stringWidth(title);
        g.drawString(title, (metropolis.getWidth() - titleWidth) / 2, 100);

        drawButton(g, bPlay, "Play");
        drawButton(g, bOption, "Option");
        drawButton(g, bQuit, "Quit");
    }

    /**
     * Méthode utilitaire pour dessiner un bouton avec son texte.
     *
     * @param g      Contexte graphique.
     * @param button Rectangle représentant le bouton.
     * @param text   Texte à afficher au centre du bouton.
     */
    private void drawButton(Graphics g, Rectangle button, String text) {
        g.setColor(Color.white);
        g.fillRect(button.x, button.y, button.width, button.height);

        g.setColor(Color.black);
        g.drawRect(button.x, button.y, button.width, button.height);
        g.drawRect(button.x + 1, button.y + 1, button.width - 2, button.height - 2);

        g.drawString(text, button.x - g.getFontMetrics().stringWidth(text) / 2 + button.width / 2,
                     button.y + g.getFontMetrics().getHeight() / 3 + button.height / 2);
    }
}
/*        choisirP = new JButton(100, 200, 300, 450);
        choisirN = new JButton(450, 200, 300, 450);
        choisirH = new JButton(800, 200, 300, 450); */