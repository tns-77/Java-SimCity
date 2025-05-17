package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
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
    
    public static void hireStaff(Building b, Citizen c) {
        if (b.getHumanCapacity() > b.getEmployees().size()) {
            b.addEmployee(c);
            c.setJob(JobType.EMPLOYEE);
        }
    }

    public static void fireStaff(ArrayList<Building> bList, Citizen c) {
        for (Building b : bList) {
            fireStaffFromBuilding(b, c);
        }
        c.setJob(JobType.UNEMPLOYED);
    }

    private static void fireStaffFromBuilding(Building b, Citizen c) {
        b.getEmployees().remove(c);
    }


    //Ancienne classe qui sera à enlever lors le d'épuration
    /**
    

     * Calcul le niveau de hapiness d'un batiment résidentiel 
     * Le bonheur est maintenant la moyenne des niveaux de bonheur des résidents.
     *
     * @param building Le bâtiment résidentiel dont on met à jour le bonheur.
     
    private void calculateHapiness(ResidentialBuilding building) {
        double totalHappiness = 0.0;
        int residentCount = building.getHumanCapacity();

        // Calculer la moyenne des niveaux de bonheur des citoyens
        for (Citizen citizen : building.getResidents()) {
            totalHappiness += citizen.getHappiness();
        }

        // Calcul de la moyenne de bonheur
        if (residentCount > 0) {
            building.setHappinessLevel(totalHappiness / residentCount);
        } else {
            building.setHappinessLevel(0.5); // Par défaut si aucun résident
        }

        // Assurer que le bonheur reste entre 0 et 1
        building.setHappinessLevel(Math.max(0.0, Math.min(1.0, building.getHappinessLevel())));

    }

    /**
    * Met à jour le niveau de bonheur de chaque résident d'un bâtiment résidentiel
    * en fonction des conditions du bâtiment (accès à l'eau, à l'électricité, et surpopulation).
    * Ensuite, elle met à jour le niveau de bonheur moyen du bâtiment.
    *
    * @param building Le bâtiment résidentiel dont on met à jour le bonheur.
    
    private static void updateHappiness(ResidentialBuilding building) {
        double baseHappiness = 0.5; // Valeur de référence

        // Mise à jour du bonheur de chaque résident en fonction des conditions du bâtiment
        for (Citizen citizen : building.getResidents()) {
            double residentHappiness = baseHappiness;

            
            // Vérification de l'accès à l'électricité pour ajuster le bonheur
            if (building.isAccesElectricity()) {
                residentHappiness += 0.05; // Bonus si l'électricité est disponible
            } else {
                residentHappiness -= 0.05; // Pénalité si pas d'électricité
            }

            // Vérification de la surpopulation pour ajuster le bonheur
            if (building.getResidents().size() > building.getHumanCapacity() * 0.95) {
                residentHappiness -= 0.1; // Pénalité si la population est proche de la capacité max
            }

            // Mise à jour du bonheur du résident via le setter
            citizen.setHappiness((int) Math.max(0, Math.min(100, residentHappiness * 100))); // Assurer que le bonheur est entre 0 et 100
        }

        // Calcul du bonheur moyen des résidents et mise à jour du niveau de bonheur du bâtiment
        double totalHappiness = 0.0;
        int residentCount = building.getResidents().size();

        for (Citizen citizen : building.getResidents()) {
            totalHappiness += citizen.getHappiness();
        }

        if (residentCount > 0) {
            building.setHappinessLevel(totalHappiness / residentCount); // Mise à jour du bonheur moyen du bâtiment
        } else {
            building.setHappinessLevel(0.5); // Si aucun résident, bonheur par défaut
        }

         // Assurer que le bonheur du bâtiment reste entre 0 et 1
        building.setHappinessLevel(Math.max(0.0, Math.min(1.0, building.getHappinessLevel())));

    }
    
    */

     /**
     * Ajoute un résident à une habitation et met à jour le bonheur.
     *
     * @param building Le bâtiment résidentiel où les résidents sont ajoutés.
     * @param citizen Le citoyen à ajouter.
     */
    public static void addResidents(ResidentialBuilding building, Citizen citizen) {
        int maxCapacity = building.getMaxResidents();  // Capacité maximale de résidents dans le batiment 
        if (building.getResidents().size() < maxCapacity) {
            building.getResidents().add(citizen); // Ajout du citoyen à la liste des résidents
            citizen.setAddress(building.getAddress());
            citizen.setHome(building);
            citizen.setHomeless(false);
            System.out.println(citizen.getId() + " a été ajouté en tant que résident. Population actuelle : " + building.getResidents().size());
        } else {
            System.out.println("Capacité maximale atteinte. Impossible d'ajouter " + citizen.getId());
        }
    }

    public static void removeResidents(ResidentialBuilding building, Citizen citizen) {
        if (building.getResidents().contains(citizen)) {
            building.getResidents().remove(citizen); // Retrait du citoyen de la liste des résidents
            citizen.setAddress(0);
            citizen.setHome(null);
            citizen.setHomeless(true);
            System.out.println(citizen.getId() + " a quitté le bâtiment. Population actuelle : " + building.getResidents().size());
        } else {
            System.out.println("Le citoyen " + citizen.getId() + " n'est pas un résident de ce bâtiment.");
        }
    }

    /**
     * Enlève un résident de ce bâtiment et met à jour le bonheur.
     *
     * @param building Le bâtiment résidentiel où les résidents sont retirés.
     * @param citizens La liste des citoyens de la ville.
     * @param citizen Le citoyen à retirer.
     */
    public void removeResidents(ResidentialBuilding building, List<Citizen> citizens, Citizen citizen) {
        if (building.getResidents().contains(citizen)) {
            building.getResidents().remove(citizen); // Retrait du citoyen de la liste des résidents
            citizen.setAddress(0);
            citizen.setHomeless(true);
            System.out.println(citizen.getId() + " a quitté le bâtiment. Population actuelle : " + building.getResidents().size());
        } else {
            System.out.println("Le citoyen " + citizen.getId() + " n'est pas un résident de ce bâtiment.");
        }
    }

    public static void applyStructuralHappinessEffects(ResidentialBuilding building) {
        for (Citizen c : building.getResidents()) {
            double h = c.getHappiness();
    
            if (!building.isAccesElectricity()) h -= 0.1;
            else h += 0.1;
    
            if (building.getResidents().size() > building.getHumanCapacity() * 0.95) h -= 5;
    
            c.setHappiness((int) Math.max(0, Math.min(100, h)));
        }
    
        double total = 0.0;
        for (Citizen c : building.getResidents()) total += c.getHappiness();
    
        if (!building.getResidents().isEmpty()) {
            building.setHappinessLevel(total / (100.0 * building.getResidents().size()));
        } else {
            building.setHappinessLevel(0.5);
        }
    }
    


}
