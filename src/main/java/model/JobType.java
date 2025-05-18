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


    public double generateSalaire() {
        return switch (this) {
            case ENGINEER -> Math.random() * 15000 + 45000;       // 45k à 60k €
            case EMPLOYEE -> Math.random() * 10000 + 30000;       // 30k à 40k €
            case GENERAL_WORKER -> Math.random() * 8000 + 22000;  // 22k à 30k €
            case UNEMPLOYED -> 5000 ;// RSA
        };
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















































































