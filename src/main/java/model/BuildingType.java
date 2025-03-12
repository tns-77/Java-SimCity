package main.java.model;

import java.awt.Image;

import javax.swing.ImageIcon;

/**
 * Enumération représentant tous les batiments dans le jeu.
 */

public enum BuildingType {

    /**
     * Usine de production manufacturière.
     */
    FACTORY_MANUFACTURING("../asset/images/commercial.png"),
    /**
     * Usine de traitement des matières premières.
     */
    FACTORY_PROCESSING("../asset/images/commercial.png"),
    /**
     * Usine chimique.
     */
    FACTORY_CHEMICAL("../asset/images/commercial.png"),
    /**
     * Usine électronique.
     */
    FACTORY_ELECTRONICS("../asset/images/commercial.png"),
    /**
     * HLM.
     */
    SOCIALHOUSING("../asset/images/residential.png"),
    /**
     * Pavillon.
     */
    HOUSE("../asset/images/residential.png"),
    /**
     * MAirie.
     * 
    */
    MAYOR(""),
    /**
     * Police.
     */
    POLICE("../asset/images/police_station.png"),
    /**
     * La prison.
     */
    PRISON(""),
    /**
     * La poste.
     */
    POST(""),
    /**
     * Bibliothèque.
     */
    LIBRARY(""),
    /**
     * Pompier.
     */
    FIRE_STATION("../asset/images/fire_station.png"),
    /**
     * hopital.
     */
    HOSPITAL(""),
    /**
     * Ecole.
     * 
    */
    SCHOOL(""),

    /**
     * Centre commercial
     * MALL(""),
     */
    MALL(""),
    /**
     * Central éléctrique
     */
    POWER_PLANT("../asset/images/power_plant.png"),
    /**
     * Chateau d'eau
     */
    WATER_TOWER("../asset/images/water_tower.png");


    private String imagePath;
    private Image image;

    BuildingType(String imagePath) {
        this.imagePath = imagePath;
        ImageIcon imageIcon = new ImageIcon(imagePath);
        this.image = imageIcon.getImage();
    }


    public String getImagePath() {
        return this.imagePath;
    }

    public Image getImage() {
        return this.image;
    }

}
