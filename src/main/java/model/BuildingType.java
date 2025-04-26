package main.java.model;

import java.awt.Image;
import javax.swing.ImageIcon;
import main.java.view.Metropolis;

/**
 * Enumération représentant tous les batiments dans le jeu. Il y a au total 32 batiments
 */

public enum BuildingType {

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
     * Batiment d'habitations.
     */
    HOUSEBUILDING("asset/V1/HOUSEBUILDING_1.png"),
    /**
     * Pavillon.
     */
    HOUSE("asset/V1/HOUSE_1_1.png"),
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
    WATER_TOWER("asset/V1/WATER_TOWER_1.png"),
    WINDTURBINE("asset/V1/WIND-TURBINE_1.png"),
    /*
    * banque
     */
    BANK("asset/V1/BANK_1.png"),
    /*
    * Cimetière
     */
    GRAVEYARD("asset/V1/GRAVEYARD_1.png"),
    /*
     * Université
     */
    UNIVERSITY("asset/V1/UNIVERSITY_1.png"),
    /*
     * Prefecture
     */
    PREFECTURE("asset/V1/PREFECTURE_1.png"),
    /**
    *Musée
    */
    MUSEUM("asset/V1/MUSEUM_1.png"),
    /**
     *Cinéma
     */
    CINEMA("asset/V1/CINEMA_1.png"),
    /**
     * Stade
     */
    STADIUM("asset/V1/STADIUM_1.png"),
    /**
     * Jardin
     */
    GARDEN("asset/V1/GARDEN_1.png"),
    /**
    *Magasin
     */
    STORE("asset/V1/STORE_1.png"),
    /**
     *AEROPORT
    */
    AIRPORT("asset/V1/AIRPORT.png"),
    /**
     * Restaurant
     */
    RESTAURANT("asset/V1/RESTAURANT_1.png"),
    /**
     * Hotel
     */
    HOTEL("asset/V1/HOTEL_1.png"),
    PARK("asset/V1/PARK_1.png"),
    WATER_TREATMENT("asset/V1/WATER_TREATMENT_1.png"),

    BUS("asset/V1/HOTEL_1.png"),
    SUBWAY("asset/V1/HOTEL_1.png"),
    ROAD("asset/V1/ROAD_0.png");


    private String imagePath;
    private Image image;



    BuildingType(String imagePath) {
        this.imagePath = Metropolis.findValidPath(imagePath);
        if (this.imagePath != null)
        {
            ImageIcon imageIcon = new ImageIcon(this.imagePath);
            this.image = imageIcon.getImage();
        }
    }



    public String getImagePath() {
        return this.imagePath;
    }

    public Image getImage() {
        return this.image;
    }

}
