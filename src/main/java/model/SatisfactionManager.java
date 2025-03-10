/**
 * La classe {@code SatisfactionManager} gère le niveau de satisfaction des
 * habitants de la ville en fonction de divers facteurs, tels que les services
 * publics, l'accès aux utilités et la capacité résidentielle. Elle calcule et
 * met à jour le pourcentage de satisfaction global des habitants.
 *
 * <p>
 * Les différents éléments pris en compte pour déterminer la satisfaction
 * incluent :</p>
 * <ul>
 * <li>La couverture des services publics tels que la police, les pompiers,
 * l'éducation, et la santé.</li>
 * <li>L'accès aux utilités comme l'électricité et l'eau.</li>
 * <li>La capacité de logement et la demande résidentielle.</li>
 * </ul>
 * <p>
 * La satisfaction globale des habitants est calculée comme une moyenne de ces
 * différents facteurs.</p>
 */
package main.java.model;

public class SatisfactionManager {

    private static int satisfaction;  // Pourcentage de satisfaction des habitants

    /**
     * Constructeur par défaut de {@code SatisfactionManager}. Initialise la
     * satisfaction à 80%.
     */
    public SatisfactionManager() {
        SatisfactionManager.satisfaction = 80;
    }

    /**
     * Calcule la satisfaction liée aux services publics.
     *
     * <p>
     * La satisfaction est basée sur la moyenne de la couverture des services
     * suivants :</p>
     * <ul>
     * <li>Police</li>
     * <li>Pompiers</li>
     * <li>Éducation</li>
     * <li>Santé</li>
     * </ul>
     *
     * @param serviceManager Le gestionnaire des services publics pour obtenir
     * les couvertures des services.
     * @return Le pourcentage moyen de satisfaction des services publics.
     */
    private int calculateServiceSatisfaction(ServiceManager serviceManager) {
        int average = (int) ((serviceManager.getPoliceCoverage() + serviceManager.getFireCoverage()
                + serviceManager.getEducationCoverage() + serviceManager.getHealthCoverage()) / 4);
        return average;
    }

    /**
     * Calcule la satisfaction liée aux utilités (électricité et eau).
     *
     * <p>
     * La satisfaction est attribuée en fonction de la présence d'électricité et
     * d'eau.</p>
     *
     * @param utilityManager Le gestionnaire des utilités pour obtenir l'état de
     * l'électricité et de l'eau.
     * @return Le pourcentage de satisfaction lié aux utilités.
     */
    private int calculateUtilitySatisfaction(UtilityManager utilityManager) {
        int count = 0;
        if (utilityManager.hasElectricity()) {
            count += 50;
        } else if (utilityManager.hasWater()) {
            count += 50;
        }
        return count;
    }

    /**
     * Calcule la satisfaction liée à la population, en fonction de la demande
     * résidentielle et de la capacité de logement.
     *
     * <p>
     * La satisfaction est calculée en fonction du nombre de personnes ayant un
     * logement par rapport à la demande.</p>
     *
     * @param populationManager Le gestionnaire de la population pour obtenir
     * les informations sur la demande et la capacité résidentielle.
     * @return Le pourcentage de satisfaction de la population en fonction de la
     * capacité de logement.
     */
    private int calculatePopulationSatisfaction(PopulationManager populationManager) {
        int average = 0;
        int population = populationManager.getPopulation();
        int residentialDemand = populationManager.getResidentialDemand();
        int residentialZoneCapacity = populationManager.getResidentialZoneCapacity();
        int residentialZoneConstructed = populationManager.getResidentialZoneConstructed();

        if (residentialDemand <= 0) {
            average = 100;
        } else {
            // Le produit pour calculer le nombre de personnes ayant un logement
            average = (int) (((residentialZoneCapacity * residentialZoneConstructed) / (double) population) * 100);
        }
        return average;
    }

    /**
     * Met à jour le pourcentage de satisfaction des habitants en fonction des
     * services, des utilités et de la population.
     *
     * <p>
     * Cette méthode calcule la satisfaction pour chacun de ces domaines et met
     * à jour la satisfaction globale en prenant la moyenne de ces valeurs.</p>
     *
     * @param serviceManager Le gestionnaire des services publics pour mettre à
     * jour la satisfaction liée aux services.
     * @param utilityManager Le gestionnaire des utilités pour mettre à jour la
     * satisfaction liée aux utilités.
     * @param populationManager Le gestionnaire de la population pour mettre à
     * jour la satisfaction liée à la population.
     */
    public void update(ServiceManager serviceManager, UtilityManager utilityManager, PopulationManager populationManager) {
        int serviceAverage = calculateServiceSatisfaction(serviceManager);
        int utilityAverage = calculateUtilitySatisfaction(utilityManager);
        int populationAverage = calculatePopulationSatisfaction(populationManager);
        int average = (int) ((serviceAverage + utilityAverage + populationAverage) / 3);
        satisfaction = average;
        satisfaction = Math.max(0, Math.min(satisfaction, 100));
    }

    /**
     * Retourne le pourcentage de satisfaction des habitants.
     *
     * @return Le pourcentage de satisfaction.
     */
    public static int getSatisfaction() {
        return SatisfactionManager.satisfaction;
    }

    /**
     * Définit le pourcentage de satisfaction des habitants.
     *
     * @param satisfaction Le pourcentage de satisfaction à définir.
     */
    public void setSatisfaction(int satisfaction) {
        SatisfactionManager.satisfaction = satisfaction;
    }
}
