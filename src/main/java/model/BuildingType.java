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
    FACTORY_MANUFACTURING("2025-vr1-b-metropolis/asset/V1/EMPTY.png"),
    /**
     * Usine de traitement des matières premières.
     */
    FACTORY_PROCESSING("2025-vr1-b-metropolis/asset/V1/EMPTY.png"),
    /**
     * Usine chimique.
     */
    FACTORY_CHEMICAL("2025-vr1-b-metropolis/asset/V1/FACTORY_CHEMICAL_1.png"),
    /**
     * Usine électronique.
     */
    FACTORY_ELECTRONICS("2025-vr1-b-metropolis/asset/V1/FACTORY_ELECTRONICS_1.png"),
    /**
     * HLM.
     */
    SOCIALHOUSING("2025-vr1-b-metropolis/asset/V1/residential.png"),
    /**
     * Pavillon.
     */
    HOUSE("2025-vr1-b-metropolis/asset/V1/HOUSE_1.png"),
    /**
     * MAirie.
     * 
    */
    MAYOR("2025-vr1-b-metropolis/asset/V1/MAYOR_1.png"),
    /**
     * Police.
     */
    POLICE("2025-vr1-b-metropolis/asset/V1/POLICE_1.png"),
    /**
     * La prison.
     */
    PRISON("2025-vr1-b-metropolis/asset/V1/residential.png"),
    /**
     * La poste.
     */
    POST("2025-vr1-b-metropolis/asset/V1/EMPTY.png"),
    /**
     * Bibliothèque.
     */
    LIBRARY("2025-vr1-b-metropolis/asset/V1/LIBRARY_1.png"),
    /**
     * Pompier.
     */
    FIRE_STATION("2025-vr1-b-metropolis/asset/V1/FIRE_STATION_1.png"),
    /**
     * hopital.
     */
    HOSPITAL("2025-vr1-b-metropolis/asset/V1/HOSPITAL_1.png"),
    /**
     * Ecole.
     * 
    */
    SCHOOL("2025-vr1-b-metropolis/asset/V1/SCHOOL_1.png"),

    /**
     * Centre commercial
     */
    MALL("2025-vr1-b-metropolis/asset/V1/MALL_1.png"),
    /**
     * Central éléctrique
     */
    POWER_PLANT("2025-vr1-b-metropolis/asset/V1/POWER_PLANT_1.png"),
    /**
     * Chateau d'eau
     */
    WATER_TOWER("2025-vr1-b-metropolis/asset/V1/WATER_TOWER_1.png"),
    AIRPORT(""),
    BUS(""),
    SUBWAY(""),
    ROAD("2025-vr1-b-metropolis/asset/V1/ROAD_0.png");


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
