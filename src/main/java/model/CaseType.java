package main.java.model;

import java.awt.Image;
import javax.swing.ImageIcon;
import main.java.view.Metropolis;


/**
 * Enum représentant les différents types de cases dans le jeu.
 */
public enum CaseType {

    /**
     * La case est sauvage, c'est-à-dire qu'elle n'a pas été nettoyée et est prête à être transformée.
     */
    WILD("asset/V1/CLEARED1.png"),

    /**
     * La case est nettoyée et prête pour être construite.
     */
    CLEARED("asset/V1/CLEARED2.png"),

    TREE("asset/V1/forest.png") ,

    /**
     * La case est occupée par une construction (bâtiment).
     */
    OCCUPIED("asset/V1/CLEARED2.png");


    // Chemin de l'image associée à chaque type de case
    private String imagePath;

    // Image représentant le type de la case
    private Image image;

    /**
     * Constructeur de l'énumération, qui charge l'image associée à chaque type de case.
     * 
     * @param imagePath Le chemin de l'image à charger.
     */
    CaseType(String imagePath) {
        this.imagePath = Metropolis.findValidPath(imagePath);
        if (this.imagePath != null)
        {
            ImageIcon imageIcon = new ImageIcon(this.imagePath);
            this.image = imageIcon.getImage();
        }
    }

    /**
     * Retourne le chemin de l'image associée à ce type de case.
     * 
     * @return Le chemin de l'image.
     */
    public String getImagePath() {
        return this.imagePath;
    }

    /**
     * Retourne l'image associée à ce type de case.
     * 
     * @return L'image du type de case.
     */
    public Image getImage() {
        return this.image;
    }
    
}
