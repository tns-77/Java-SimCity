package main.java.model;
import java.util.*;
import main.java.model.Building.*;

/**
 * Cette classe est responsable du calcul du niveau d'éducation global de la ville
 * basé sur les bâtiments éducatifs présents et la population.
 * Elle utilise un système de poids pour chaque type de bâtiment éducatif afin de
 * déterminer l'impact de chaque bâtiment sur l'éducation.
 */
public class EducationStatCalculator {

    // Map de poids associés aux types de bâtiments éducatifs
    private static final Map<BuildingType, Double> POIDS_EDUCATIFS = Map.of(
        BuildingType.SCHOOL, 1.5,
        BuildingType.UNIVERSITY, 2.0,
        BuildingType.LIBRARY, 1.0,
        BuildingType.MUSEUM, 1.2,
        BuildingType.CINEMA, 0.8
    );

    /**
     * Calcule le pourcentage d'éducation global de la ville.
     * Le calcul se base sur la population et le niveau des bâtiments éducatifs (écoles, universités, bibliothèques, etc.).
     *
     * @param grilleManager l'instance de GrilleManager permettant d'accéder à la population et aux bâtiments
     * @return un pourcentage entre 0 et 100 représentant le niveau d'éducation de la ville
     */
    public static double calculerEducation(GrilleManager grilleManager) {
        // Vérification de la validité du paramètre
        if (grilleManager == null) return 0;

        // Récupération de la population via GrilleManager
        int population = grilleManager.getPopulation().size();

        // Si la population est nulle ou inférieure à zéro, retourne 0
        if (population <= 0) return 0;

        // Récupérer la liste des bâtiments à partir de GrilleManager
        List<Building> buildings = grilleManager.getBuildings();

        double scoreTotal = 0;

        // Parcours de tous les bâtiments pour calculer leur contribution éducative
        for (Building building : buildings) {
            BuildingType type = building.getBuildingType(); // Utilisation de l'attribut buildingType

            // Si le type de bâtiment est éducatif, on calcule sa contribution
            if (POIDS_EDUCATIFS.containsKey(type)) {
                int niveau = building.getLevel(); // Récupération du niveau du bâtiment
                double poids = POIDS_EDUCATIFS.get(type); // Récupération du poids pour ce type de bâtiment
                scoreTotal += niveau * poids; // Contribution du bâtiment au score total
            }
        }

        // Calcul du besoin éducatif basé sur la population (5% de la population)
        double besoin = population * 0.05;
        
        // Si le besoin éducatif est nul (population de 0), retournez 0
        if (besoin == 0) return 0;

        // Calcul du score d'éducation, avec un plafonnement à 100
        double education = (scoreTotal / besoin) * 100;
        
        // Retourne le score d'éducation plafonné à 100 si nécessaire
        return Math.min(education, 100);
    }
}


