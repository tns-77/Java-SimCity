package main.java.model;

import javax.swing.ImageIcon;
import java.awt.Image;
import java.io.File;


/**
 * Enum représentant les différents types de cases dans le jeu.
 */
public enum CaseType {

    /**
     * La case est sauvage, c'est-à-dire qu'elle n'a pas été nettoyée et est prête à être transformée.
     */
    WILD("asset/V1/EMPTY.png"),

    /**
     * La case est nettoyée et prête pour être construite.
     */
    CLEARED("asset/V1/EMPTY.png"),

    TREE("asset/V1/forest.png") ,

    /**
     * La case est occupée par une construction (bâtiment).
     */
    OCCUPIED("asset/images/empty.jpeg");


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
        this.imagePath = findValidPath(imagePath);
        if (this.imagePath != null)
        {
            ImageIcon imageIcon = new ImageIcon(this.imagePath);
            this.image = imageIcon.getImage();
        }
        
    }

    private String findValidPath(String path)
    {
        for (String pre : Constants.PATH_PREFIXES)
        {
            String fullPath = pre+path ;
            File file = new File (fullPath) ;
            if (file.exists())
            {
                return fullPath ;
            }
        }   
        return null ;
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
