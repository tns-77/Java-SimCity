package main.java.view;
import java.awt.*;
import javax.swing.*;
import main.java.model.Citizen;

/**
 * La classe Begin représente le panneau de sélection du mode de jeu  du jeu SimCity.
 * Elle permet à l'utilisateur de chosir les conditions d'une partie  .
 */
public class Begin extends JPanel {

    /** Référence à la fenêtre principale de l'application. */
    private Metropolis metropolis;

    /** Image d'arrière-plan du menu. */
    private Image backGroundImage;

    private Rectangle buttonP, buttonN, buttonH; // Les boutons "Choisir" de chaque panneau


    /** Descriptions (3 lignes) pour chaque mode. */
    private String[][] modeDescriptions = {
        { "-Budget initiale : 100 000 000 $ ", "-Popularité initiale élevée ","-Peu d'évenements aléatoires", "OBJECTIFS : ", "    - Atteindre les 20 Habitants. ","    - Ne pas déscendre au", "      dessous de 50% en popularité." },
        { "-Budget initiale : 20 000 000 $ ", "-Popularité initiale : moyenne  ","-Evenements aléatoires randomisé ", "OBJECTIFS : ", "    - Atteindre les 30 Habitants. ","    - Ne pas déscendre au", "      dessous de 50% en popularité.", "   -Créer 04 zones différentes","        aménagés" },
        { "-Budget initiale : 10 000 000 $ ", "-Popularité initiale : basse ","-Evenements aléatoires plus fréquents", "OBJECTIFS : ", "    - Chaque zone est autosuffisante" ,"       energiquement . ","     -Polution globale inférieur à 50% ","    - Redresser la satisfaction globale :", "      (au dessus de 50% en popularité.)" },
    };

    /** Titres des modes affichés en haut des panels. */
    private String[] modeNames = { "     PAISIBLE", "     NORMALE", "     DIFFICILE" };

    private  int difficulte = 0 ; 


    /**
     * Constructeur du menu principal.
     *
     * @param metropolis Référence à l'objet principal de l'application, utilisé pour les dimensions et le changement d'état.
     */
    public Begin(Metropolis metropolis) {

        backGroundImage = new ImageIcon(Metropolis.findValidPath("asset/V1/SimCity.png")).getImage();
        this.metropolis = metropolis;

        // Initialisation des trois panneaux
        buttonP = new Rectangle(100, 200, 300, 400);
        buttonN = new Rectangle(450, 200, 300, 400);
        buttonH = new Rectangle(800, 200, 300, 400);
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
        if (buttonP.contains(x, y)) {
            GameStates.gameState = GameStates.GAME;
            metropolis.initWindow2();
            metropolis.startGame2(); // Démarrer le jeu et le cycle de temps
            metropolis.showTimerButtons();
            metropolis.setTimerRunning(true);
            difficulte = 1 ;
            metropolis.getScreen().requestFocus();
            metropolis.startGame2(); // Démarrer le jeu et le cycle de temps
            metropolis.getGrilleManager().getEconomy().setBudget(100000000);  
            for (Citizen c : metropolis.getGrilleManager().getPopulation()) {
                c.setHappiness(99);
            }
        }
        else if (buttonN.contains(x, y)) {
            GameStates.gameState = GameStates.GAME;
            metropolis.initWindow2();
            metropolis.showTimerButtons();
            metropolis.setTimerRunning(true);
            metropolis.getScreen().requestFocus();
            metropolis.startGame2(); // Démarrer le jeu et le cycle de temps
            difficulte = 2 ;
            metropolis.getGrilleManager().getEconomy().setBudget(20000000);  
            for (Citizen c : metropolis.getGrilleManager().getPopulation()) {
                c.setHappiness(70);
            }

        }
        if (buttonH.contains(x, y)) {
            GameStates.gameState = GameStates.GAME;
            metropolis.initWindow2();
            metropolis.showTimerButtons();
            metropolis.setTimerRunning(true);
            metropolis.getScreen().requestFocus();
            metropolis.startGame2(); // Démarrer le jeu et le cycle de temps
            difficulte = 3 ;
            metropolis.getGrilleManager().getEconomy().setBudget(1000000);  
            for (Citizen c : metropolis.getGrilleManager().getPopulation()) {
                c.setHappiness(40);
            }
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
        String title = "CHOISIR UNE DIFFICULTE :";
        int titleWidth = g.getFontMetrics().stringWidth(title);
        g.drawString(title, (metropolis.getWidth() - titleWidth) / 2, 100);

        drawTextInRectangle(g, buttonP,0);
        drawTextInRectangle(g, buttonN,1);
        drawTextInRectangle(g, buttonH,2);

    }

    
     /**
     * Méthode pour dessiner un rectangle avec du texte venant de modeDescriptions selon l'indice i.
     * Le titre sera centré et espacé des autres lignes de texte.
     * @param g Le contexte graphique
     * @param rect Le rectangle où dessiner le texte
     * @param i L'indice du mode (0 = Paisible, 1 = Normale, 2 = Hardcore)
     */
    public void drawTextInRectangle(Graphics g, Rectangle rect, int i) {
        // Dessiner le rectangle
        g.setColor(Color.GRAY); // Choisir la couleur du rectangle
        g.fillRect(rect.x, rect.y, rect.width, rect.height); // Remplir le rectangle
        g.setColor(Color.black);
        g.drawRect(rect.x, rect.y, rect.width, rect.height);
        g.drawRect(rect.x + 1, rect.y + 1, rect.width - 2, rect.height - 2);

        // --- Titre ---
        // Définir la police et la taille pour le titre (police différente)
        Font titleFont = new Font("Arial", Font.BOLD, 20); // Titre en gras et taille 20
        g.setFont(titleFont);  // Appliquer la police pour le titre

        // Centrer le titre dans le rectangle
        FontMetrics fm = g.getFontMetrics();
        int titleWidth = fm.stringWidth(modeNames[i]);
        int titleX = rect.x + (rect.width - titleWidth) / 2;  // Centrage horizontal
        int titleY = rect.y + 20; // Position verticale du titre

        // Dessiner le titre
        g.setColor(Color.WHITE); // Choisir la couleur du texte du titre
        g.drawString(modeNames[i], titleX, titleY); // Dessiner le titre (mode)

        // --- Description ---
        // Définir la police et la taille pour la description (police différente)
        Font descriptionFont = new Font("Arial", Font.PLAIN, 16); // Description normale et taille 16
        g.setFont(descriptionFont);  // Appliquer la police pour la description

        // Dessiner les lignes de description
        int yPosition = titleY + 50; // Espacement après le titre
        for (String line : modeDescriptions[i]) {
            g.drawString(line, rect.x + 20, yPosition); // Dessiner chaque ligne de description
            yPosition += 35; // Décalage vertical pour la prochaine ligne
        }
        
    }
     
    public int getDifficulte(){
        return difficulte ; 
    }
}