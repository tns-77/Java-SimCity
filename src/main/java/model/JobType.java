package main.java.model;

import javax.swing.ImageIcon;
import java.awt.Image;

/**
 * Énumération représentant les différents métiers que peuvent exercer les citoyens.
 * Chaque métier possède une icône associée.
 */

public enum JobType {
    UNEMPLOYED("assets/jobs/unemployed.png"),
    GENERAL_WORKER("assets/jobs/general_worker.png"),
    ENGINEER("assets/jobs/engineer.png"),
    POLICEMAN("assets/jobs/policeman.png");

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
