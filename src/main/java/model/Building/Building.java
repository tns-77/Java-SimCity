package main.java.model.Building;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import main.java.model.*;

public abstract class Building {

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
    private int humanCapacity = 10;
    /**
     * Niveau actuel du bâtiment (commence à 1).
     */
    private int level;
    /**
     * Niveau amaximal
     */
    private int MaxLevel = 5;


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

    protected transient GrilleManager grilleManager;

    protected transient Time gameTime;

    protected BuildingType buildingType;

    private double revenue;

    private double accumulatedFloatRevenue = 0.0;

    private int dayCounter = 0;

    private double revenueThisMonth = 0.0;

    private final Random random = new Random();

    private double totalrevenue = 0.0;

    private double funds = 0.0;
    private boolean actif=false;

    /**
     * Le taux de pollution du batiment.
     */
    public Building(int xpos, int ypos , BuildingType buildingType) {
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
        this.buildingType = buildingType ;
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

    protected Building(String[] parts, ArrayList<Citizen> employee) {
        int xpos = Integer.parseInt(parts[0]);
        int ypos = Integer.parseInt(parts[1]);
        int coverage = Integer.parseInt(parts[2]);
        boolean accesWater = Boolean.parseBoolean(parts[3]);
        boolean accesElectricity = Boolean.parseBoolean(parts[4]);
        int costBuilding = Integer.parseInt(parts[5]);
        int costMaintainingBuilding = Integer.parseInt(parts[6]);
        int health = Integer.parseInt(parts[7]);
        int humanCapacity = Integer.parseInt(parts[8]);
        int level = Integer.parseInt(parts[9]);
        int maxLevel = Integer.parseInt(parts[10]);
        boolean isDestroyed = Boolean.parseBoolean(parts[11]);
        boolean isInDisasterZone = Boolean.parseBoolean(parts[12]);
        double polution = Double.parseDouble(parts[13]);
        BuildingType buildingType = Enum.valueOf(BuildingType.class, parts[14]);
        double revenue = Double.parseDouble(parts[15]);
        double accumulatedFloatRevenue = Double.parseDouble(parts[16]);
        int dayCounter = Integer.parseInt(parts[17]);
        double revenueThisMonth = Double.parseDouble(parts[18]);
        double totalrevenue = Double.parseDouble(parts[19]);
        double funds = Double.parseDouble(parts[20]);

        this.xpos = xpos;
        this.ypos = ypos;
        this.coverage = coverage;
        this.accesWater = accesWater;
        this.accesElectricity = accesElectricity;
        this.costBuilding = costBuilding;
        this.costMaintainingBuilding = costMaintainingBuilding;
        this.health = health;
        this.humanCapacity = humanCapacity;
        this.level = level;
        MaxLevel = maxLevel;
        this.isDestroyed = isDestroyed;
        this.isInDisasterZone = isInDisasterZone;
        this.polution = polution;
        this.buildingType = buildingType;
        this.revenue = revenue;
        this.accumulatedFloatRevenue = accumulatedFloatRevenue;
        this.dayCounter = dayCounter;
        this.revenueThisMonth = revenueThisMonth;
        this.totalrevenue = totalrevenue;
        this.funds = funds;
        this.employees = employee;
    }


    public void applyEffects(Grille grille) {
        List<Case> casesInSquare = grille.getCasesInSquare(xpos, ypos, coverage);
        double radius = ((double) coverage) / GrilleManager.TILE_SIZE;

        double radiusSquared = radius * radius;
    
        Set<Building> buildingsDéjàTouchés = new HashSet<>();

            for (Case targetCase : casesInSquare) {
                int dx = targetCase.getX() - xpos;
                int dy = targetCase.getY() - ypos;
                if (dx * dx + dy * dy <= radiusSquared) {
                    Building targetBuilding = targetCase.getBuilding();
                    if (targetBuilding != null && buildingsDéjàTouchés.contains(targetBuilding)) continue;

                    applyEffect(targetCase, targetBuilding, dx, dy);

                    if (targetBuilding != null)
                        buildingsDéjàTouchés.add(targetBuilding);
                }
            }

        
    }

    public double generateSkillPoints(GrilleManager grille) {
        return 0;
    }

 
        public int countCitizensInRadius(List<Building> allBuildings) {
            double radiusInTiles = getCoverage() / (double) GrilleManager.TILE_SIZE;
            double radiusSquared = radiusInTiles * radiusInTiles;
            int count = 0;

            for (Building other : allBuildings) {
                // On ne parcourt que les bâtiments résidentiels
                if (other instanceof ResidentialBuilding res) {
                    double dx = other.getXpos() - this.getXpos();
                    double dy = other.getYpos() - this.getYpos();
                    // distance au carré en tuiles
                    if (dx*dx + dy*dy <= radiusSquared) {
                        count += res.getResidents().size();
                    }
                }
            }
            return count;
        }

    
    private void applyEffect(Case targetCase, Building targetBuilding, int dx, int dy) {
        double distance = Math.sqrt(dx * dx + dy * dy);
        double distanceFactor = Math.max(0, Math.min(1, 1 - (distance / getCoverage())));
    
        for (InfluenceEffect effect : getInfluenceProfile()) {
            if (effect.appliesTo(targetBuilding)) {
                System.out.printf("Effet %s appliqué à distance %.2f sur %s%n",
                effect.getType(), distanceFactor, targetBuilding);
                effect.apply(targetCase, targetBuilding, distanceFactor);
            }
        }
    }
   
    

    
    
    
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(); 
    }
    
    
    
    
    private void affectResidentialBuilding(Building building, double healthEffect, double happinessEffect) {
        if (building instanceof ResidentialBuilding residential) {
            if (healthEffect != 0) {
                residential.setHealth(boundInt(residential.getHealth() + (int) healthEffect));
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

    
    

    public void performMonthlyFinancialUpdate(Economy economy, List<Building> allBuildings, double taxRate, double subsidyAmount) {
        if (isDestroyed()) return;
    
        double cost = getCostMaintainingBuilding();
        double revenue = isAccesElectricity() ? getRevenueBasedOnNearbyCitizens(allBuildings) : 0;
    
        // Mise à jour de l'état actif
        this.actif = funds > 0 && isAccesElectricity();
    
        if (isRevenueGenerating()) {
            if (funds <= 0 && revenue < cost) {
                double missing = cost - revenue;
                economy.spend((int) Math.round(missing));
            } else {
                double profit = revenue - cost;
                this.addFunds(profit);
    
                if (profit > 0) {
                    double tax = profit * taxRate;
                    this.removeFunds(tax);
                    economy.earn((int) Math.round(tax));
                }
            }
    
        } else {
            this.addFunds(subsidyAmount);
            this.removeFunds(cost);
            economy.spend((int) Math.round(subsidyAmount));
        }
    }
    

    public double getRevenueBasedOnNearbyCitizens(List<Building> allBuildings) {
        double radiusSquared = (getCoverage() / (double) GrilleManager.TILE_SIZE);
        radiusSquared *= radiusSquared;
    
        int nearbyCitizens = 0;
    
        for (Building b : allBuildings) {
            if (b instanceof ResidentialBuilding res) {
                double dx = b.getXpos() - this.getXpos();
                double dy = b.getYpos() - this.getYpos();
                double dist2 = dx * dx + dy * dy;
    
                if (dist2 <= radiusSquared) {
                    nearbyCitizens += res.getResidents().size();
                }
            }
        }
    
        // Exemple : chaque citoyen = 2 crédits
        return nearbyCitizens * 2.0;
    }

    public double getRevenueFromNearbyCitizenIncomes(List<Building> allBuildings, double incomeTaxRate) {
        double radiusSquared = Math.pow(getCoverage() / (double) GrilleManager.TILE_SIZE, 2);
        double totalCitizenIncome = 0;
    
        for (Building b : allBuildings) {
            if (b instanceof ResidentialBuilding res) {
                double dx = b.getXpos() - this.getXpos();
                double dy = b.getYpos() - this.getYpos();
                double dist2 = dx * dx + dy * dy;
    
                if (dist2 <= radiusSquared) {
                    for (Citizen c : res.getResidents()) {
                        
                        totalCitizenIncome += c.getRevenu();
                        System.out.println(c.getLastName()+"la somme des valeurs salariales"+totalCitizenIncome);
                    }
                }
            }
        }
    
        return totalCitizenIncome * incomeTaxRate; // ex : 0.05 = 5%
    }
    
    
    
    
    
    public boolean isRevenueGenerating() {
        return false;
    }

    public void addFunds(double amount) {
        this.funds += amount;
    }
    
    public void removeFunds(double amount) {
        this.funds -= amount;
    }

    public double getFunds() {
        return funds;
    }
    
    public void setFunds(double funds) {
        this.funds = funds;
    }

    /**
     * Méthode abstraite permettant d'améliorer le bâtiment (par exemple, augmenter sa capacité, 
     * améliorer ses caractéristiques, etc.). Chaque sous-classe de {@link Building} doit définir
     * son propre comportement d'évolution.
     */
    public abstract void levelUp();

    // Getters et Setters

    public void setGrilleManager(GrilleManager grilleManager) {
        this.grilleManager = grilleManager;
    }

    public void setGameTime(Time gameTime) {
        this.gameTime = gameTime;
    }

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
     * Modifie la position Y du bâtiment.
     *
     * @param ypos La nouvelle position Y du bâtiment.
     */
    public void setYpos(int ypos) {
        this.ypos = ypos;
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

    public void updateDailyRevenue() {
        if (isDestroyed || grilleManager == null) return;
    
        dayCounter++;
        double dailyBase = revenue / 30.0;
    
        double variance = dailyBase * 0.2; // +/-20% de variation
        double min = dailyBase - variance;
        double max = dailyBase + variance;
    
        double todayRevenue;
    
        if (dayCounter < 30) {
            // Tirage aléatoire réaliste
            todayRevenue = min + (max - min) * random.nextDouble();
            revenueThisMonth += todayRevenue;
        } else {
            // 30e jour → ajustement pour corriger l'écart
            todayRevenue = revenue - revenueThisMonth;
            revenueThisMonth = 0;
            dayCounter = 0;
        }

        totalrevenue += todayRevenue;
    
        grilleManager.getEconomy().earn((int) todayRevenue);
        accumulatedFloatRevenue += todayRevenue - (int) todayRevenue; // stocker les centimes
    
        // Transfert des centimes dès qu'on atteint un euro entier
        int centimes = (int) accumulatedFloatRevenue;
        if (centimes >= 1) {
            grilleManager.getEconomy().earn(centimes);
            accumulatedFloatRevenue -= centimes;
        }
    }
    
    

    /* Retourne la liste des employés travaillant dans ce bâtiment.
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
        return buildingType;
    }

    public void setBuildingType(BuildingType buildingType) {
        this.buildingType = buildingType;
    }

    public int getElectricityDemand() {
        return 0; // Par défaut, pas consommateur
    }
    
    
    
    public int getEnergyOutput() {
        return 0; // Par défaut, pas producteur
    }
    


    public double getRevenue() {
        return revenue;
    }

    public void setRevenue(double revenue) {
        this.revenue = revenue;
    }

    public double getTotalrevenue() {
        return totalrevenue;
    }

    public void setTotalrevenue(double totalrevenue) {
        this.totalrevenue = totalrevenue;
    }

    //Méthode utile pour la sauvegarde 
    @Override
    public String toString() {
        return  xpos +
                "," + ypos +
                "," + coverage +
                "," + accesWater +
                "," + accesElectricity +
                "," + costBuilding +
                "," + costMaintainingBuilding +
                "," + health +
                "," + humanCapacity +
                "," + level +
                "," + MaxLevel +
                "," + isDestroyed +
                "," + isInDisasterZone +
                "," + polution +
                "," + buildingType +
                "," + revenue +
                "," + accumulatedFloatRevenue +
                "," + dayCounter +
                "," + revenueThisMonth +
                "," + totalrevenue +
                "," + funds;
    }

    public String employeesToString() {
        String a = "";
        for (int i = 0; i < employees.size(); i++) {
            a += employees.get(i).getId();
            if (i != employees.size() - 1) {
                a += ";";
            }
        }
        return a;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

}

