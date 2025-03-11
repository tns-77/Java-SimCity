package main.java.model;

public class PoliticalEvent extends Event {

    private int taxReduction;
    private int taxIncrease;
    private int priceReduction;
    private int priceIncrease;
    private int expenditureReduction;
    private int expenditureIncrease;
    private Boolean areLocalConsequences;
    private Boolean areGlobalConsequences;
    private Map map;
    private ResourceManager resourceManager;


    public PoliticalEvent(String name, Grille grille, int duration, int taxReduction, int taxIncrease, int priceReduction, int priceIncrease, int expenditureReduction, int expenditureIncrease, Boolean areLocalConsequences, Boolean areGlobalConsequences, Map map, ResourceManager resourceManager) {
        super(name,duration,false,grille);
        this.taxReduction = taxReduction;
        this.taxIncrease = taxIncrease;
        this.priceReduction = priceReduction;
        this.priceIncrease = priceIncrease;
        this.expenditureReduction = expenditureReduction;
        this.expenditureIncrease = expenditureIncrease;
        this.areLocalConsequences = areLocalConsequences;
        this.areGlobalConsequences = areGlobalConsequences;
        this.map = map;
        this.resourceManager = resourceManager;
    }

    @Override
    public void trigger() {
        isActive = true;
        if (areLocalConsequences) {
            long startTime = System.currentTimeMillis(); // Temps de départ
            long durationMillis = duration * 1000; // Convertir la durée en millisecondes
    
            // Calculer les impacts par intervalle
            int happinessImpactPerInterval = 0;

            // Calculer le changement total de taxRate
            double totalTaxRateChange = 0;
    
            // Calculer les impacts sur le bonheur en fonction des augmentations
            if (expenditureIncrease != 0 || taxIncrease != 0) {
                totalTaxRateChange += resourceManager.getTaxRate() * (taxIncrease / 100.0);
                if (expenditureIncrease > 8 || taxIncrease > 7) {
                    happinessImpactPerInterval = -80 / duration;
                } else if (expenditureIncrease > 4 || taxIncrease > 5) {
                    happinessImpactPerInterval = -50 / duration;
                } else if (expenditureIncrease > 2 || taxIncrease > 3) {
                    happinessImpactPerInterval = -35 / duration;
                } else {
                    happinessImpactPerInterval = -15 / duration;
                }
            }
    
            // Calculer les impacts sur le bonheur en fonction des réductions
            if (expenditureReduction != 0 || taxReduction != 0) {
                totalTaxRateChange -= resourceManager.getTaxRate() * (taxReduction / 100.0);
                if (expenditureReduction > 8 || taxReduction > 7) {
                    happinessImpactPerInterval += 80 / duration;
                } else if (expenditureReduction > 4 || taxReduction > 5) {
                    happinessImpactPerInterval += 50 / duration;
                } else if (expenditureReduction > 2 || taxReduction > 3) {
                    happinessImpactPerInterval += 35 / duration;
                } else {
                    happinessImpactPerInterval += 15 / duration;
                }
            }

            // Calculer le changement par intervalle
            int taxRateChangePerInterval = (int)totalTaxRateChange / duration;
    
            // Boucle pour appliquer les effets progressivement
            while (System.currentTimeMillis() - startTime < durationMillis) {
                // Appliquer les impacts sur le bonheur
                for (Citizen citizen : map.getPopulation()) {
                    citizen.setHappiness(citizen.getHappiness() + happinessImpactPerInterval);
                }

                resourceManager.setTaxRate(resourceManager.getTaxRate() + taxRateChangePerInterval);
    
                // Pause pour éviter une boucle infinie trop rapide
                try {
                    Thread.sleep(1000); // Pause d'une seconde entre chaque itération
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
    
            // Appliquer les impacts finaux pour s'assurer que les valeurs sont exactes
            if (expenditureIncrease != 0 || taxIncrease != 0) {
                if (expenditureIncrease > 8 || taxIncrease > 7) {
                    for (Citizen citizen : map.getPopulation()) {
                        citizen.setHappiness(citizen.getHappiness() - 80);
                    }
                } else if (expenditureIncrease > 4 || taxIncrease > 5) {
                    for (Citizen citizen : map.getPopulation()) {
                        citizen.setHappiness(citizen.getHappiness() - 50);
                    }
                } else if (expenditureIncrease > 2 || taxIncrease > 3) {
                    for (Citizen citizen : map.getPopulation()) {
                        citizen.setHappiness(citizen.getHappiness() - 35);
                    }
                } else {
                    for (Citizen citizen : map.getPopulation()) {
                        citizen.setHappiness(citizen.getHappiness() - 15);
                    }
                }
            }
    
            if (expenditureReduction != 0 || taxReduction != 0) {
                if (expenditureReduction > 8 || taxReduction > 7) {
                    for (Citizen citizen : map.getPopulation()) {
                        citizen.setHappiness(citizen.getHappiness() + 80);
                    }
                } else if (expenditureReduction > 4 || taxReduction > 5) {
                    for (Citizen citizen : map.getPopulation()) {
                        citizen.setHappiness(citizen.getHappiness() + 50);
                    }
                } else if (expenditureReduction > 2 || taxReduction > 3) {
                    for (Citizen citizen : map.getPopulation()) {
                        citizen.setHappiness(citizen.getHappiness() + 35);
                    }
                } else {
                    for (Citizen citizen : map.getPopulation()) {
                        citizen.setHappiness(citizen.getHappiness() + 15);
                    }
                }
            }
        } else if (areGlobalConsequences) {

        }
    }

    @Override
    public void resolve() {
        isActive = false;
    }
}
