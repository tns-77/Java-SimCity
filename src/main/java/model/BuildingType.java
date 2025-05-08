package main.java.model;

import java.awt.Image;
import javax.swing.ImageIcon;
import main.java.view.Metropolis;

/**
 * Enumération représentant tous les batiments dans le jeu. Il y a au total 32 batiments
 */

 public enum BuildingType {

    /** Représente une usine chimique. */
    FACTORY_CHEMICAL("asset/V1/FACTORY_CHEMICAL_1.png"),

    /** Représente une usine d'électronique. */
    FACTORY_ELECTRONICS("asset/V1/FACTORY_ELECTRONICS_1.png"),

    /** Représente un immeuble de logements sociaux. */
    SOCIALHOUSING("asset/V1/SOCIALHOUSING_1.png"),

    /** Représente un bâtiment d'habitations. */
    HOUSEBUILDING("asset/V1/HOUSEBUILDING_1.png"),

    /** Représente un pavillon résidentiel. */
    HOUSE("asset/V1/HOUSE_1_1.png"),

    /** Représente la mairie de la ville. */
    MAYOR("asset/V1/MAYOR_1.png"),

    /** Représente un poste de police. */
    POLICE("asset/V1/POLICE_1.png"),

    /** Représente une prison. */
    PRISON("asset/V1/PRISON_1.png"),

    /** Représente un bureau de poste. */
    POST("asset/V1/POST_1.png"),

    /** Représente une bibliothèque publique. */
    LIBRARY("asset/V1/LIBRARY_1.png"),

    /** Représente une caserne de pompiers. */
    FIRE_STATION("asset/V1/FIRE_STATION_1.png"),

    /** Représente un hôpital. */
    HOSPITAL("asset/V1/HOSPITAL_1.png"),

    /** Représente une école. */
    SCHOOL("asset/V1/SCHOOL_1.png"),

    /** Représente un centre commercial. */
    MALL("asset/V1/MALL_1.png"),

    /** Représente une boutique ou un magasin. */
    STORE("asset/V1/STORE_1.png"),

    /** Représente un restaurant. */
    RESTAURANT("asset/V1/RESTAURANT_1.png"),

    /** Représente un hôtel. */
    HOTEL("asset/V1/HOTEL_1.png"),

    /** Représente un cinéma. */
    CINEMA("asset/V1/CINEMA_1.png"),

    /** Représente un musée. */
    MUSEUM("asset/V1/MUSEUM_1.png"),

    /** Représente un stade. */
    STADIUM("asset/V1/STADIUM_1.png"),

    /** Représente une centrale électrique. */
    POWER_PLANT("asset/V1/POWER_PLANT_1.png"),

    /** Représente un château d'eau. */
    WATER_TOWER("asset/V1/WATER_TOWER_1.png"),

    /** Représente une éolienne. */
    WINDTURBINE("asset/V1/WIND-TURBINE_1.png"),

    /** Représente une station d'épuration. */
    WATER_TREATMENT("asset/V1/WATER_TREATMENT_1.png"),

    /** Représente un parc. */
    PARK("asset/V1/PARK_1.png"),

    /** Représente un jardin public. */
    GARDEN("asset/V1/GARDEN_1.png"),

    /** Représente un cimetière. */
    GRAVEYARD("asset/V1/GRAVEYARD_1.png"),

    /** Représente une université. */
    UNIVERSITY("asset/V1/UNIVERSITY_1.png"),

    /** Représente une préfecture. */
    PREFECTURE("asset/V1/PREFECTURE_1.png"),

    /** Représente une banque. */
    BANK("asset/V1/BANK_1.png"),

    /** Représente un aéroport. */
    AIRPORT("asset/V1/AIRPORT.png"),

    /** Représente un arrêt de bus ou une station de bus. */
    BUSSTATION("asset/V1/BUS_STATION.png"),

    /** Représente une station de métro. */
    SUBWAY("asset/V1/ROAD_0.png"),

    /** Représente une route. */
    ROAD("asset/V1/ROAD_0.png"),

    ELECTRIC_POLEBIG("asset/V1/ElectricPole.png"),
    ELECTRIC_POLE("asset/V1/ElectricPoleSmall.png");
  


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
