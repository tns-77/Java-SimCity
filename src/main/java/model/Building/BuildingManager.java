package main.java.model.Building;

import java.util.Map;

import main.java.model.Citizen;
import main.java.model.JobType;

/**
 * Classe qui gère les actions liées aux bâtiments, comme l'infligement de dégâts et la réparation.
 * Cette classe agit comme un gestionnaire d'état pour les objets de type Building.
 */
public class BuildingManager {

    /**
     * Répare un bâtiment, le rétablissant à sa santé maximale (100) si ce n'est pas déjà détruit.
     *
     * @param building Le bâtiment à réparer.
     */
    public void repairBuilding(Building building) {
        if (!building.isDestroyed()) {
            building.setHealth(100); // Répare le bâtiment à sa santé maximale
        }
    }

    /**
     * Inflige des dégâts à un bâtiment, ce qui peut entraîner sa destruction si sa santé atteint zéro.
     *
     * @param building Le bâtiment à endommager.
     * @param damage Quantité de dégâts à infliger.
     */
    public void takeDamage(Building building, int damage) {
        building.setHealth(Math.max(0, building.getHealth() - damage)); // Réduit la santé
        if (building.getHealth() == 0) {
            building.setDestroyed(true); // Marque le bâtiment comme détruit si sa santé atteint zéro
        }
    }

    /**
    * Recrute un certain nombre de citoyens pour un bâtiment en fonction de son type.
    * 
    * @param citizens   Dictionnaire contenant les citoyens disponibles, avec leur métier comme clé et leur nombre comme valeur.
    * @param building   Bâtiment où les citoyens seront recrutés.
    * @param quantity   Nombre de citoyens à recruter.
    */
    public void hireStaff(Map<JobType, Integer> citizens, Building building, int quantity) {
        JobType requiredJob = null ; 

        // Vérification du type de bâtiment et rôle à recruter
        if (building instanceof CompanyBuilding) {
          requiredJob = JobType.GENERAL_WORKER;
        } else if (building instanceof FactoryBuilding) {
            requiredJob = JobType.ENGINEER;
        } else if (building instanceof ResidentialBuilding) {
            requiredJob = JobType.GENERAL_WORKER;
        }

         // Vérification de la quantité disponible pour ce rôle
         if (citizens.containsKey(requiredJob) && citizens.get(requiredJob) >= quantity) {
          // Recrutement
        for (int i = 0; i < quantity; i++) {
            Citizen newEmployee = new Citizen(requiredJob);
            building.addEmployee(newEmployee);
        }

        // Réduction du nombre de citoyens de ce type
        citizens.put(requiredJob, citizens.get(requiredJob) - quantity);
        } else {
            System.out.println("Pas assez de citoyens disponibles pour le rôle " + requiredJob);
        }
    }

    /**
     * Licencie un certain nombre de citoyens d'un bâtiment et les rend au chômage.
     * 
     * @param citizens   Dictionnaire contenant les citoyens disponibles, avec leur métier comme clé et leur nombre comme valeur.
     * @param building   Bâtiment où les citoyens seront licenciés.
     * @param quantity   Nombre de citoyens à licencier.
     */
    public void fireStaff(Map<JobType, Integer> citizens, Building building, int quantity) {
        JobType requiredJob = null;

        // Détermination du métier des employés du bâtiment
        if (building instanceof CompanyBuilding) {
            requiredJob = JobType.GENERAL_WORKER;
        } else if (building instanceof FactoryBuilding) {
            requiredJob = JobType.ENGINEER;
        } else if (building instanceof ResidentialBuilding) {
            requiredJob = JobType.GENERAL_WORKER;
        }

        // Vérification du nombre d'employés pouvant être licenciés
        if (building.getEmployees().size() >= quantity) {
            // Licenciement des citoyens
            for (int i = 0; i < quantity; i++) {
                building.removeEmployee();
                // Augmentation du nombre de citoyens au chômage
                citizens.put(JobType.UNEMPLOYED, citizens.getOrDefault(JobType.UNEMPLOYED, 0) + 1);
            }
        } else {
            System.out.println("Pas assez d'employés dans le bâtiment pour le rôle " + requiredJob);
        }
    }



    

}
