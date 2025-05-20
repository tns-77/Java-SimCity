package main.java.model;

import java.util.*;

/**
 * Cette classe est responsable du calcul de la pollution globale de la carte en fonction des zones.
 * La pollution globale est ensuite calculée en faisant une moyenne pondérée selon la superficie de chaque zone.
 */
public class PollutionGlobalStatCalculator {

    /**
     * Calcule la pollution globale de la carte en fonction des zones.
     * La pollution globale est calculée en faisant une moyenne pondérée par la superficie de chaque zone.
     * La formule utilisée est :
     * pollutionGlobale = (Σ (tauxPollution_zone × superficie_zone)) / superficie_totale
     * 
     * @param grilleManager L'instance de GrilleManager permettant d'accéder aux zones de la carte.
     * @return La pollution globale de la carte sous forme d'un pourcentage entre 0 et 100.
     */
    public static double calculerPollutionGlobale(GrilleManager grilleManager) {
        // Vérification de la validité de l'instance GrilleManager
        if (grilleManager == null) {
            return 0; // Si GrilleManager est null, retourner 0
        }

        List<ZoneStatistique> zones = grilleManager.getZones(); // Récupérer la liste des zones
        double sommePollution = 0;
        double superficieTotale = 0;

        // Parcours de chaque zone pour calculer la pollution
        for (ZoneStatistique zone : zones) {
            // Calcul de la superficie de la zone
            double superficie = zone.getWidth() * zone.getHeight();
            
            // Calcul de la pollution pour chaque zone (taux de pollution * superficie)
            double pollutionZone = (zone.getTauxPollution() ) * superficie;
            
            // Ajout de la pollution de cette zone au total
            sommePollution += pollutionZone;
            
            // Ajout de la superficie de la zone au total
            superficieTotale += superficie;
        }

        // Si la superficie totale est nulle (éviter division par zéro), retourner 0
        if (superficieTotale == 0) {
            return 0;
        }

        // Calcul de la pollution globale en pourcentage
        double pollutionGlobale = (sommePollution / superficieTotale) * 100;

        // La pollution ne peut pas dépasser 100%
        return Math.min(pollutionGlobale, 100);
    }
}
