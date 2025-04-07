package main.java.model;

import java.awt.Image;
import javax.swing.ImageIcon;

/**
 * Énumération représentant les différents métiers que peuvent exercer les citoyens.
 * Chaque métier possède une icône associée.
 */

public enum JobType {
    UNEMPLOYED(""),
    GENERAL_WORKER(""),
    ENGINEER(""),
    EMPLOYEE("");

    private String imagePath;
    private Image image;

    JobType(String imagePath) {
        this.imagePath = imagePath;
        ImageIcon imageIcon = new ImageIcon(imagePath);
        this.image = imageIcon.getImage();
    }

    /**
     * Retourne le chemin de l'image associée au métier.
     * @return Chemin de l'image.
     */
    public String getImagePath() {
        return this.imagePath;
    }

    /**
     * Retourne l'image associée au métier.
     * @return Image du métier.
     */
    public Image getImage() {
        return this.image;
    }
}















































































