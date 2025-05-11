package main.java.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

/**
 * La classe Begin représente le panneau de sélection du mode de jeu  du jeu SimCity.
 * Elle permet à l'utilisateur de chosir les conditions d'une partie  .
 */
public class Begin extends JPanel {

    /** Référence à la fenêtre principale de l'application. */
    private Metropolis metropolis;

    /** Image d'arrière-plan du menu. */
    private Image backGroundImage;

    /** Rectangle représentant le bouton "retour". */
    private Rectangle retour;

    /** Descriptions (3 lignes) pour chaque mode. */
    private String[][] modeDescriptions = {
        { "Ligne 1 paisible", "Ligne 2 paisible", "Ligne 3 paisible" },
        { "Ligne 1 normale", "Ligne 2 normale", "Ligne 3 normale" },
        { "Ligne 1 hardcore", "Ligne 2 hardcore", "Ligne 3 hardcore" }
    };

    /** Titres des modes affichés en haut des panels. */
    private String[] modeNames = { "Paisible", "Normale", "Hardcore" };

        /** Sous-panneaux Swing pour chaque mode. */
    private final JPanel panelPaisible;
    private final JPanel panelNormale;
    private final JPanel panelHardcore;

    /**
     * Constructeur du menu principal.
     *
     * @param metropolis Référence à l'objet principal de l'application, utilisé pour les dimensions et le changement d'état.
     */
    public Begin(Metropolis metropolis) {

        backGroundImage = new ImageIcon(Metropolis.findValidPath("asset/V1/SimCity.png")).getImage();
        
        retour  = new Rectangle(40, 40, 120, 40);


         // Crée et positionne les sous-panneaux
        panelPaisible = createModePanel( modeNames[0], modeDescriptions[0]);
        panelNormale  = createModePanel( modeNames[1], modeDescriptions[1]);
        panelHardcore = createModePanel( modeNames[2], modeDescriptions[2]);

        // Positionnement des panels
        int panelWidth = 300;
        int panelHeight = 400;
        int gap = 50;
        int startX = (metropolis.getWidth() - (3 * panelWidth + 2 * gap)) / 2;
        
        panelPaisible.setBounds(startX, 150, panelWidth, panelHeight);
        panelNormale.setBounds(startX + panelWidth + gap, 150, panelWidth, panelHeight);
        panelHardcore.setBounds(startX + 2 * (panelWidth + gap), 150, panelWidth, panelHeight);

        this.add(panelPaisible);
        this.add(panelNormale);
        this.add(panelHardcore);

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
        if (retour.contains(x, y)) {
            GameStates.gameState = GameStates.MENU;
        }
    }

    /**
     * Méthode appelée pour afficher le mode begin  à l'écran.
     *
     * @param g Contexte graphique utilisé pour dessiner les éléments du menu.
     */
    public void render(Graphics g) {
        g.drawImage(backGroundImage, 0, 0, metropolis.getWidth(), metropolis.getHeight(), null);

        g.setColor(Color.ORANGE);
        g.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 42));
        String title = "Choisir la difficulté : ";
        int titleWidth = g.getFontMetrics().stringWidth(title);
        g.drawString(title, (metropolis.getWidth() - titleWidth) / 2, 100);

        drawButton(g, retour, "Retour");


    }


        /**
     * Dessine les boutons "Choisir" dans les sous-panels (en bas à droite)
     */
    private void drawPanelButton(Graphics g, Rectangle button, String text) {
        g.setColor(new Color(200, 230, 255)); // Couleur différente pour les boutons de panel
        g.fillRect(button.x, button.y, button.width, button.height);

        g.setColor(Color.darkGray);
        g.drawRect(button.x, button.y, button.width, button.height);
        g.drawRect(button.x + 1, button.y + 1, button.width - 2, button.height - 2);

        g.setFont(new Font("Tahoma", Font.BOLD, 14));
        int textWidth = g.getFontMetrics().stringWidth(text);
        int textHeight = g.getFontMetrics().getHeight();
        g.drawString(text, 
                    button.x + (button.width - textWidth) / 2,
                    button.y + (button.height + textHeight / 2) / 2);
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

/**
     * Crée un panel de mode avec son contenu et son bouton
     */
    private JPanel createModePanel(String title, String[] content) {
        return new JPanel() {
            private final Rectangle choisirBtn = new Rectangle(0, 0, 120, 40); // Taille du bouton
            
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                
                // Fond du panel
                g.setColor(new Color(255, 255, 255, 220));
                g.fillRect(0, 0, getWidth(), getHeight());
                
                // Bordure
                g.setColor(Color.BLACK);
                g.drawRect(0, 0, getWidth() - 1, getHeight() - 1);
                
                // Titre
                g.setColor(Color.BLUE);
                g.setFont(new Font("Tahoma", Font.BOLD, 24));
                int titleWidth = g.getFontMetrics().stringWidth(title);
                g.drawString(title, (getWidth() - titleWidth) / 2, 40);
                
                // Contenu
                g.setColor(Color.BLACK);
                g.setFont(new Font("Tahoma", Font.PLAIN, 14));
                for (int i = 0; i < content.length; i++) {
                    int lineWidth = g.getFontMetrics().stringWidth(content[i]);
                    g.drawString(content[i], (getWidth() - lineWidth) / 2, 100 + i * 30);
                }
                
                // Positionnement du bouton en bas à droite
                choisirBtn.setBounds(
                    getWidth() - choisirBtn.width - 20,  // 20px du bord droit
                    getHeight() - choisirBtn.height - 20, // 20px du bas
                    choisirBtn.width, 
                    choisirBtn.height
                );
                
                drawPanelButton(g, choisirBtn, "Choisir");
            }
        };
    }
}
    

