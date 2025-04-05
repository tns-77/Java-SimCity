package main.java.model;

import java.awt.Image;
import java.io.File;

import javax.swing.ImageIcon;

/**
 * Enumération représentant tous les batiments dans le jeu.
 */

public enum BuildingType {

    /**
     * Usine de production manufacturière.
     */
    FACTORY_MANUFACTURING("asset/V1/FACTORY_MANUFACTURING_1.png"),     //image à modifier
    /**
     * Usine de traitement des matières premières.
     */
    FACTORY_PROCESSING("asset/V1/FACTORY_PROCESSING_1.png"),       //image à modifier 
    /**
     * Usine chimique.
     */
    FACTORY_CHEMICAL("asset/V1/FACTORY_CHEMICAL_1.png"),
    /**
     * Usine électronique.
     */
    FACTORY_ELECTRONICS("asset/V1/FACTORY_ELECTRONICS_1.png"),
    /**
     * HLM.
     */
    SOCIALHOUSING("asset/V1/SOCIALHOUSING_1.png"),
    /**
     * Pavillon.
     */
    HOUSE("asset/V1/HOUSE_1.png"),
    /**
     * MAirie.
     * 
    */
    MAYOR("asset/V1/MAYOR_1.png"),
    /**
     * Police.
     */
    POLICE("asset/V1/POLICE_1.png"),
    /**
     * La prison.
     */
    PRISON("asset/V1/PRISON_1.png"),
    /**
     * La poste.
     */
    POST("asset/V1/POST_1.png"),
    /**
     * Bibliothèque.
     */
    LIBRARY("asset/V1/LIBRARY_1.png"),
    /**
     * Pompier.
     */
    FIRE_STATION("asset/V1/FIRE_STATION_1.png"),
    /**
     * hopital.
     */
    HOSPITAL("asset/V1/HOSPITAL_1.png"),
    /**
     * Ecole.
     * 
    */
    SCHOOL("asset/V1/SCHOOL_1.png"),

    /**
     * Centre commercial
     */
    MALL("asset/V1/MALL_1.png"),
    /**
     * Central éléctrique
     */
    POWER_PLANT("asset/V1/POWER_PLANT_1.png"),
    /**
     * Chateau d'eau
     */
    WATER_TOWER("asset/V1/WATER_TOWER_1.png");




    private String imagePath;
    private Image image;

    BuildingType(String imagePath) {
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
            File file = new File(fullPath);
            if (file.exists())
            {
                return fullPath ;
            }
        }
        return null ;
    }

    public String getImagePath() {
        return this.imagePath;
    }

    public Image getImage() {
        return this.image;
    }

}
