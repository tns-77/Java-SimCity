package main.java.model.Building;

import java.util.ArrayList;
import java.util.List;
import main.java.model.BuildingType;
import main.java.model.Case;
import main.java.model.Citizen;
import main.java.model.Grille;

/**
 * Classe abstraite représentant un bâtiment dans le jeu.
 * <p>
 * Cette classe contient les informations de base sur un bâtiment, telles que sa position,
 * ses dimensions, son état de santé, sa capacité humaine, son niveau d'évolution, et son accès
 * aux ressources comme l'eau et l'électricité. Chaque type spécifique de bâtiment devra hériter
 * de cette classe et définir son propre comportement, notamment en matière d'évolution via la méthode
 * abstraite {@link #levelUp()}.
 * </p>
 */
public abstract class Building {

    private BuildingType BuildingType;
    /**
     * Zone d'effet du batiment 
    */
    private int coverage ; 
    /**
     * Position X du bâtiment sur la carte du jeu.
     */
    private int xpos;
    /*
     * Position Y du bâtiment sur la carte du jeu.
     */
    private int ypos;
    /**
     * Indique si le bâtiment a accès à l'eau.
     */
    private boolean accesWater;
    /**
     * Indique si le bâtiment a accès à l'électricité.
     */
    private boolean accesElectricity;
    /**
     * Coût de construction du bâtiment en unités de la monnaie du jeu.
     */
    private int costBuilding;
    /**
     * Coût de maintenance du bâtiment ( exemple : coût mensuel)
     */
    private int costMaintainingBuilding;
    /**
     * Santé actuelle du bâtiment (entre 0 et 100).
     */
    private int health;
    /**
     * Capacité humaine maximale que peut accueillir le bâtiment.
     */
    private int humanCapacity;
    /**
     * Niveau actuel du bâtiment (commence à 1).
     */
    private int level;
    /**
     * Niveau amaximal
     */
    private int MaxLevel;
    /**
     * Indique si le bâtiment est détruit.
     */
    private boolean isDestroyed;
    /**
     * Indique si le bâtiment est dans une zone de danger.
     */
    private boolean isInDisasterZone;
    /**
     * Liste des employés du bâtiment.
     */
    private List<Citizen> employees; 
    /**
     * Le taux de pollution du batiment.
     */
    private double polution ; 


    /**
     * Constructeur de la classe Building. Initialise les valeurs par défaut pour la position,
     * le niveau, l'accès aux ressources et la santé du bâtiment.
     *
     * @param xpos La position X du bâtiment sur la carte.
     * @param ypos La position Y du bâtiment sur la carte.
     */
    public Building(int xpos, int ypos) {
        this.xpos = xpos;
        this.ypos = ypos;
        this.level = 1;
        this.isDestroyed = false;
        this.accesWater = false;
        this.accesElectricity = false;
        this.health = 100;
        this.employees = new ArrayList<>();
        this.polution = 50 ; 
        this.coverage = 50 ; 

    }

    /**
     * Constructeur permettant de spécifier les dimensions et les coûts du bâtiment.
     *
     * @param xpos La position X du bâtiment sur la carte.
     * @param ypos La position Y du bâtiment sur la carte.
     * @param width Largeur du bâtiment.
     * @param height Hauteur du bâtiment.
     * @param costBuilding Coût de construction du bâtiment.
     * @param costMaintainingBuilding Coût de maintenance du bâtiment.
     * @param humanCapacity Capacité humaine maximale du bâtiment.
     */
    public Building(int xpos, int ypos, int costBuilding, int costMaintainingBuilding, int humanCapacity) {
        this.xpos = xpos;
        this.ypos = ypos;
        this.costBuilding = costBuilding;
        this.costMaintainingBuilding = costMaintainingBuilding;
        this.humanCapacity = humanCapacity;
        this.level = 1;
        this.isDestroyed = false;
        this.accesWater = false;
        this.accesElectricity = false;
        this.health = 100;
        this.employees = new ArrayList<>();
        this.polution = 50 ;
        this.coverage = 50 ; 
    }


    

    public void applyEffects(Grille grille) {
        List<Case> casesInSquare = grille.getCasesInSquare(xpos, ypos, coverage);
        double radiusSquared = coverage * coverage;
    
        for (Case targetCase : casesInSquare) {
            Building targetBuilding = targetCase.getBuilding();
            if (targetBuilding == null) continue;
    
            int dx = targetBuilding.getXpos() - xpos;
            int dy = targetBuilding.getYpos() - ypos;
    
            if (dx * dx + dy * dy <= radiusSquared) {
                applyEffect(targetCase, targetBuilding, dx, dy);
            }
        }
    }
    
    private void applyEffect(Case targetCase, Building targetBuilding, int dx, int dy) {
        double distance = Math.sqrt(dx * dx + dy * dy);
        double distanceFactor = Math.max(0, Math.min(1, 1 - (distance / coverage)));
        BuildingType targetType = targetCase.getBuildingType();
    
        switch (this.BuildingType) {
    
            // ======== INDUSTRIE =========
            case FACTORY_MANUFACTURING:
                targetCase.setPolution(boundInt(targetCase.getPolution() + (int)(25 * distanceFactor)));
                if (targetType == BuildingType.WATER_TOWER)
                    affectServiceBuilding(targetBuilding, -15 * distanceFactor);
                affectResidentialBuilding(targetBuilding, -5 * distanceFactor, -0.05 * distanceFactor);
                break;
    
            case FACTORY_CHEMICAL:
                targetCase.setPolution(boundInt(targetCase.getPolution() + (int)(50 * distanceFactor)));
                if (targetType == BuildingType.WATER_TOWER)
                    affectServiceBuilding(targetBuilding, -40 * distanceFactor);
                affectResidentialBuilding(targetBuilding, -20 * distanceFactor, -0.15 * distanceFactor);
                break;
    
            // ======== SERVICES =========
            case POLICE:
                targetCase.setCriminalite(boundInt(targetCase.getCriminalite() - (int)(35 * distanceFactor)));
                affectResidentialBuilding(targetBuilding, 0, 0.1 * distanceFactor);
                break;
    
            case HOSPITAL:
                affectResidentialBuilding(targetBuilding, 30 * distanceFactor, 0.15 * distanceFactor);
                break;
    
            case FIRE_STATION:
                if (targetBuilding instanceof ResidentialBuilding residential) {
                    //residential.setFireRisk(boundInt(residential.getFireRisk() - (int)(60 * distanceFactor)));
                }
                break;
    
            case POWER_PLANT:
                targetCase.setElectricityCable(true);
                targetCase.setPolution(boundInt(targetCase.getPolution() + (int)(15 * distanceFactor)));
                affectResidentialBuilding(targetBuilding, -5 * distanceFactor, -0.05 * distanceFactor);
                break;
    
            // ======== LOISIRS / CULTURE =========
            case MALL:
                affectResidentialBuilding(targetBuilding, 0, 0.3 * distanceFactor);
                affectCompanyBuilding(targetBuilding, 0.2 * distanceFactor);
                break;
    
            case STORE:
                affectResidentialBuilding(targetBuilding, 0, 0.15 * distanceFactor);
                break;
    
            case CINEMA:
                affectResidentialBuilding(targetBuilding, 0, 0.25 * distanceFactor);
                targetCase.setCriminalite(boundInt(targetCase.getCriminalite() + (int)(5 * distanceFactor)));
                break;
    
            case STADIUM:
                affectResidentialBuilding(targetBuilding, 0, 0.4 * distanceFactor);
                targetCase.setPolution(boundInt(targetCase.getPolution() + (int)(20 * distanceFactor)));
                break;
    
            case GARDEN:
                targetCase.setPolution(boundInt(targetCase.getPolution() - (int)(15 * distanceFactor)));
                affectResidentialBuilding(targetBuilding, 5 * distanceFactor, 0.3 * distanceFactor);
                break;
    
            // ======== ÉDUCATION =========
            case SCHOOL:
                affectResidentialBuilding(targetBuilding, 0, 0.1 * distanceFactor);
                break;
    
            case UNIVERSITY:
                affectResidentialBuilding(targetBuilding, 0, 0.2 * distanceFactor);
                break;
    
            // ======== AUTRES =========
            case BANK:
                affectCompanyBuilding(targetBuilding, 0.25 * distanceFactor);
                break;
    
            case AIRPORT:
                targetCase.setPolution(boundInt(targetCase.getPolution() + (int)(40 * distanceFactor)));
                if (targetType == BuildingType.HOTEL)
                    affectCompanyBuilding(targetBuilding, 0.5 * distanceFactor);
                affectResidentialBuilding(targetBuilding, -10 * distanceFactor, -0.3 * distanceFactor);
                break;
    
            case WATER_TOWER:
                affectResidentialBuilding(targetBuilding, 10 * distanceFactor, 0.05 * distanceFactor);
                break;
    
            case PRISON:
                targetCase.setCriminalite(boundInt(targetCase.getCriminalite() - (int)(50 * distanceFactor)));
                affectResidentialBuilding(targetBuilding, 0, -0.25 * distanceFactor);
                break;
    
            default:
                break;
        }
    }
    
    
    private void affectResidentialBuilding(Building building, double healthEffect, double happinessEffect) {
        if (building instanceof ResidentialBuilding residential) {
            if (healthEffect != 0) {
                residential.setHealth(boundInt(residential.getHealth() + (int)healthEffect));
            }
            if (happinessEffect != 0) {
                residential.setHappinessLevel(boundDouble(residential.getHappinessLevel() + happinessEffect));
            }
        }
    }
    
    private void affectServiceBuilding(Building building, double qualityEffect) {
        if (building instanceof ServiceBuilding service) {
            service.setServiceQuality(boundDouble(service.getServiceQuality() + qualityEffect));
        }
    }
    
    private void affectCompanyBuilding(Building building, double revenueEffect) {
        if (building instanceof CompanyBuilding company) {
            company.setRevenue(company.getRevenue() * (1 + revenueEffect));
        }
    }
    
    private int boundInt(int value) {
        return Math.max(0, Math.min(100, value));
    }
    
    private double boundDouble(double value) {
        return Math.max(0, Math.min(1, value));
    }
    
    

    /**
     * Méthode abstraite permettant d'améliorer le bâtiment (par exemple, augmenter sa capacité, 
     * améliorer ses caractéristiques, etc.). Chaque sous-classe de {@link Building} doit définir
     * son propre comportement d'évolution.
     */
    public abstract void levelUp();

    // Getters et Setters

    /**
     * Retourne la position X du bâtiment.
     *
     * @return La position X du bâtiment.
     */
    public int getXpos() {
        return xpos;
    }

    /**
     * Modifie la position X du bâtiment.
     *
     * @param xpos La nouvelle position X du bâtiment.
     */
    public void setXpos(int xpos) {
        this.xpos = xpos;
    }

    
    /**
     * Retourne la position Y du bâtiment.
     *
     * @return La position Y du bâtiment.
     */
    public int getYpos() {
        return ypos;
    }

    /**
     * Modifie la zone d'effet Y du bâtiment.
     *
     * @param coverage La nouvelle zone d'effet  du bâtiment.
     */
    public void setcoverage(int coverage) {
        this.coverage = coverage;
    }

     /**
     * Retourne la zone d'effet du batiment .
     *
     * @return La nouvelle zone d'effet.
     */
    public int getCoverage() {
        return coverage;
    }

    /**
     * Modifie la position Y du bâtiment.
     *
     * @param ypos La nouvelle position Y du bâtiment.
     */
    public void setYpos(int ypos) {
        this.ypos = ypos;
    }

    /**
     * Vérifie si le bâtiment a accès à l'eau.
     *
     * @return true si le bâtiment a accès à l'eau, false sinon.
     */
    public boolean isAccesWater() {
        return accesWater;
    }

    /**
     * Modifie l'accès à l'eau pour ce bâtiment.
     *
     * @param accesWater true si le bâtiment doit avoir accès à l'eau, false sinon.
     */
    public void setAccesWater(boolean accesWater) {
        this.accesWater = accesWater;
    }

    /**
     * Vérifie si le bâtiment a accès à l'électricité.
     *
     * @return true si le bâtiment a accès à l'électricité, false sinon.
     */
    public boolean isAccesElectricity() {
        return accesElectricity;
    }

    /**
     * Modifie l'accès à l'électricité pour ce bâtiment.
     *
     * @param accesElectricity true si le bâtiment doit avoir accès à l'électricité, false sinon.
     */
    public void setAccesElectricity(boolean accesElectricity) {
        this.accesElectricity = accesElectricity;
    }

    /**
     * Retourne le coût de construction du bâtiment.
     *
     * @return Le coût de construction du bâtiment.
     */
    public int getCostBuilding() {
        return costBuilding;
    }

    /**
     * Modifie le coût de construction du bâtiment.
     *
     * @param costBuilding Le nouveau coût de construction du bâtiment.
     */
    public void setCostBuilding(int costBuilding) {
        this.costBuilding = costBuilding;
    }

    /**
     * Retourne le coût de maintenance du bâtiment.
     *
     * @return Le coût de maintenance du bâtiment.
     */
    public int getCostMaintainingBuilding() {
        return costMaintainingBuilding;
    }

    /**
     * Modifie le coût de maintenance du bâtiment.
     *
     * @param costMaintainingBuilding Le nouveau coût de maintenance du bâtiment.
     */
    public void setCostMaintainingBuilding(int costMaintainingBuilding) {
        this.costMaintainingBuilding = costMaintainingBuilding;
    }

    /**
     * Retourne la santé actuelle du bâtiment.
     *
     * @return La santé actuelle du bâtiment.
     */
    public int getHealth() {
        return health;
    }

    /**
     * Modifie la santé du bâtiment.
     *
     * @param health La nouvelle santé du bâtiment.
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Retourne la capacité humaine maximale du bâtiment.
     *
     * @return La capacité humaine maximale.
     */
    public int getHumanCapacity() {
        return humanCapacity;
    }

    /**
     * Modifie la capacité d'employés maximale du bâtiment.
     *
     * @param humanCapacity La nouvelle capacité humaine du bâtiment ( d'employés ).
     */
    public void setHumanCapacity(int humanCapacity) {
        this.humanCapacity = humanCapacity;
    }

    /**
     * Retourne le niveau actuel du bâtiment.
     *
     * @return Le niveau du bâtiment.
     */
    public int getLevel() {
        return level;
    }

    /**
     * Modifie le niveau du bâtiment.
     *
     * @param level Le nouveau niveau du bâtiment.
     */
    public void setLevel(int level) {
        this.level = level;
    }

    /**
     * Vérifie si le bâtiment est détruit.
     *
     * @return true si le bâtiment est détruit, false sinon.
     */
    public boolean isDestroyed() {
        return isDestroyed;
    }

    /**
     * Modifie l'état de destruction du bâtiment.
     *
     * @param isDestroyed true si le bâtiment est détruit, false sinon.
     */
    public void setDestroyed(boolean isDestroyed) {
        this.isDestroyed = isDestroyed;
    }

   

    /**
     * Retourne la liste des employés travaillant dans ce bâtiment.
     *
     * @return une liste de {@link Citizen} représentant les employés de ce bâtiment.
     */
    public List<Citizen> getEmployees() {
        return employees;
    }

    /**
     * Ajoute un citoyen à la liste des employés du bâtiment.
     *
     * @param citizen le citoyen à embaucher et ajouter à la liste des employés.
     */
    public void addEmployee(Citizen citizen) {
        employees.add(citizen);
    }

    /**
     * Retire un citoyen de la liste des employés du bâtiment.
     *
     */
    public void removeEmployee() {
        employees.remove(0);
    }

    public boolean isInDisasterZone() {
        return isInDisasterZone;
    }

    public void reduceHealth(int damageIntensity) {
        health-=damageIntensity;
    }

    /**
     * Retourne le taux de polution du bâtiment.
     *
     * @return Le coût de construction du bâtiment.
     */
    public double  getPolution() {
        return polution;
    }

    /**
     * Modifie le taux de polution.
     *
     * @param costBuilding Le nouveau taux de polution du bâtiment.
     */
    public void setPolution(double polution) {
        this.polution = polution;
    }

     /**
     * Retourne le niveau maximal du bâtiment.
     *
     * @return Le niveau du bâtiment.
     */
    public int getMaxLevel() {
        return MaxLevel;
    }

    

    /**
     * Modifie le niveau maximal du bâtiment.
     *
     * @param level Le nouveau niveau du bâtiment.
     */
    public void setMaxLevel(int MaxLevelevel) {
        this.MaxLevel = MaxLevelevel;
    }


    public BuildingType getBuildingType() {
        return BuildingType;
    }

    public void setBuildingType(BuildingType BuildingType) {
        this.BuildingType = BuildingType;
    }

}

