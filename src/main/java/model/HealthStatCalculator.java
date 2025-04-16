package main.java.model;
import main.java.model.Building.*;
import java.util.*;

/**
 * Cette classe est responsable du calcul du niveau de santé global de la ville,
 * basé sur les hôpitaux présents et leur niveau.
 * Elle utilise un système de poids pour chaque hôpital en fonction de son niveau
 * pour déterminer l'impact sur la santé de la population.
 */
public class HealthStatCalculator {

    // Map de poids associés aux niveaux des hôpitaux
    private static final Map<BuildingType, Double> POIDS_SANTE = Map.of(
        BuildingType.HOSPITAL, 2.0
    );

    /**
     * Calcule le pourcentage de santé global de la ville.
     * Le calcul se base sur la population et le niveau des hôpitaux présents dans la ville.
     *
     * @param grilleManager l'instance de GrilleManager permettant d'accéder à la population et aux hôpitaux
     * @return un pourcentage entre 0 et 100 représentant le niveau de santé de la ville
     */
    public static double calculerSante(GrilleManager grilleManager) {
        // Vérification de la validité du paramètre
        if (grilleManager == null) return 0;

        // Récupération de la population via GridManager
        int population = grilleManager.getPopulation().size();

        // Si la population est nulle ou inférieure à zéro, retourne 0
        if (population <= 0) return 0;

        // Récupérer la liste des bâtiments à partir de GridManager
        List<Building> buildings = grilleManager.getBuildings();

        double scoreTotal = 0;

        // Parcours de tous les bâtiments pour calculer leur contribution à la santé
        for (Building building : buildings) {
            BuildingType type = building.getBuildingType();

            // Si le type de bâtiment est un hôpital, on calcule sa contribution
            if (type == BuildingType.HOSPITAL) {
                int niveau = building.getLevel(); // Récupération du niveau de l'hôpital
                double poids = POIDS_SANTE.getOrDefault(type, 0.0); // Récupération du poids pour ce type de bâtiment

                // Contribution de cet hôpital : niveau * poids
                scoreTotal += niveau * poids;
            }
        }

        // Calcul des besoins en santé, basés sur la population (exemple : 10% des besoins de la population)
        double besoin = population * 0.1; // 10% de la population a besoin de soins

        // Si le besoin en soins est nul (population de 0), retourne 0
        if (besoin == 0) return 0;

        // Calcul du score de santé, avec un plafonnement à 100
        double sante = (scoreTotal / besoin) * 100;

        // Retourne le score de santé plafonné à 100 si nécessaire
        return Math.min(sante, 100);
    }
}
