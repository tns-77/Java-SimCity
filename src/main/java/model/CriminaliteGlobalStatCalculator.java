package main.java.model;

import java.util.*;

/**
 * Cette classe est responsable du calcul de la criminalité globale de la carte en fonction des zones.
 * La criminalité globale est ensuite calculée en faisant une moyenne pondérée selon la superficie de chaque zone.
 */
public class CriminaliteGlobalStatCalculator {

    /**
     * Calcule la criminalité globale de la carte en fonction des zones.
     * La criminalité globale est calculée en faisant une moyenne pondérée par la superficie de chaque zone.
     * La formule utilisée est :
     * criminaliteGlobale = (Σ (tauxCriminalite_zone × superficie_zone)) / superficie_totale
     * 
     * @param grilleManager L'instance de GrilleManager permettant d'accéder aux zones de la carte.
     * @return La criminalité globale de la carte sous forme d'un pourcentage entre 0 et 100.
     */
    public static double calculerCriminaliteGlobale(GrilleManager grilleManager) {
        // Vérification de la validité de l'instance GrilleManager
        if (grilleManager == null) {
            return 0; // Si GrilleManager est null, retourner 0
        }

        List<ZoneStatistique> zones = grilleManager.getZones(); // Récupérer la liste des zones
        double sommeCriminalite = 0;
        double superficieTotale = 0;

        // Parcours de chaque zone pour calculer la criminalité
        for (ZoneStatistique zone : zones) {
            // Calcul de la superficie de la zone
            double superficie = zone.getWidth() * zone.getHeight();
            
            // Calcul de la criminalité pour chaque zone (taux de criminalité * superficie)
            double criminaliteZone = zone.getTauxCriminalite() * superficie;
            
            // Ajout de la criminalité de cette zone au total
            sommeCriminalite += criminaliteZone;
            
            // Ajout de la superficie de la zone au total
            superficieTotale += superficie;
        }

        // Si la superficie totale est nulle (éviter division par zéro), retourner 0
        if (superficieTotale == 0) {
            return 0;
        }

        // Calcul de la criminalité globale en pourcentage
        double criminaliteGlobale = (sommeCriminalite / superficieTotale) * 100;

        // La criminalité ne peut pas dépasser 100%
        return Math.min(criminaliteGlobale, 100);
    }
}
