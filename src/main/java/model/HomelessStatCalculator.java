package main.java.model;

import java.util.*;

/**
 * Cette classe est responsable du calcul de la pollution globale de la carte en fonction des zones.
 * La pollution globale est ensuite calculée en faisant une moyenne pondérée selon la superficie de chaque zone.
 */
public class HomelessStatCalculator {

    public static int calculerHomeless(GrilleManager grilleManager) {
        // Vérification de la validité de l'instance GrilleManager
        if (grilleManager == null) {
            return 0; // Si GrilleManager est null, retourner 0
        }

        List<Citizen> citizens = grilleManager.getPopulation();
        int homeless = 0;

        for (Citizen citizen : citizens) {
            if (citizen.isHomeless()) {
                homeless++;
            }
        }

        return homeless;
    }
}

