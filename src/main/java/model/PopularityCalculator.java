package main.java.model;

import java.util.List;

/**
 * Classe utilitaire pour calculer la popularité du maire en fonction de différents facteurs 
 * mesurés dans la ville.
 * 
 * La popularité est calculée à partir de :
 * <ul>
 *   <li>La satisfaction des habitants, mesurée comme la moyenne du niveau de bonheur (happinessLevel) des citoyens.</li>
 *   <li>Le niveau de pollution globale (inversé, car la pollution diminue la popularité).</li>
 *   <li>Le niveau de criminalité globale (inversé, car la criminalité diminue la popularité).</li>
 *   <li>Le niveau de santé globale (augmente la popularité).</li>
 * </ul>
 * 
 * Chaque facteur est pondéré par un poids relatif pour calculer un score final entre 0 et 100.
 */
public class PopularityCalculator {

    /** Poids relatif de la satisfaction dans le calcul global (60%). */
    private static final double POIDS_SATISFACTION = 0.6;

    /** Poids relatif de la pollution dans le calcul global (15%). */
    private static final double POIDS_POLLUTION = 0.15;

    /** Poids relatif de la criminalité dans le calcul global (15%). */
    private static final double POIDS_CRIMINALITE = 0.15;

    /** Poids relatif de la santé dans le calcul global (10%). */
    private static final double POIDS_SANTE = 0.10;

    /**
     * Calcule la popularité du maire sous forme d'un pourcentage entre 0 et 100.
     * 
     * La popularité est une moyenne pondérée des facteurs suivants :
     * <ul>
     *   <li>Moyenne du niveau de bonheur (happinessLevel) des citoyens de la ville (population).</li>
     *   <li>Niveau global de santé de la ville.</li>
     *   <li>Niveau global de pollution, inversé pour pénaliser la pollution.</li>
     *   <li>Niveau global de criminalité, inversé pour pénaliser la criminalité.</li>
     * </ul>
     * 
     * @param grilleManager Instance de {@link GrilleManager} fournissant les données de la ville.
     * @return Un double entre 0 et 100 représentant la popularité du maire.
     *         Retourne 0 si la population est vide ou grilleManager est nul.
     */
    public static double calculerPopularite(GrilleManager grilleManager) {
        if (grilleManager == null) return 0;

        List<Citizen> population = grilleManager.getPopulation();
        if (population == null || population.isEmpty()) return 0;

        // Calcul de la satisfaction comme moyenne du bonheur des citoyens
        double sommeHappiness = 0;
        for (Citizen c : population) {
            sommeHappiness += c.getHappiness();
        }
        double satisfaction = sommeHappiness / population.size();

        // Récupération des autres indicateurs via leurs calculateurs respectifs
        double pollution = PollutionGlobalStatCalculator.calculerPollutionGlobale(grilleManager);
        double criminalite = CriminaliteGlobalStatCalculator.calculerCriminaliteGlobale(grilleManager);
        double sante = HealthStatCalculator.calculerSante(grilleManager);

        // Calcul de la popularité pondérée
        double score = 0;
        score += POIDS_SATISFACTION * satisfaction;
        score += POIDS_SANTE * sante;
        score += POIDS_POLLUTION * (100 - pollution);
        score += POIDS_CRIMINALITE * (100 - criminalite);

        // Retourne le score borné entre 0 et 100
        return Math.max(0, Math.min(score, 100));
    }
}
