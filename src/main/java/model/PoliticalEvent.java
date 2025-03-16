package main.java.model;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class PoliticalEvent extends Event {

    private int taxReduction;
    private int taxIncrease;
    private int priceReduction;
    private int priceIncrease;
    private int expenditureReduction;
    private int expenditureIncrease;
    private Boolean areLocalConsequences;
    private Boolean areGlobalConsequences;
    private GrilleManager grilleManager;
    private ResourceManager resourceManager;


    public PoliticalEvent(String name, Grille grille, int duration, int taxReduction, int taxIncrease, int priceReduction, int priceIncrease, int expenditureReduction, int expenditureIncrease, Boolean areLocalConsequences, Boolean areGlobalConsequences, GrilleManager grilleManager, ResourceManager resourceManager) {
        super(name,duration,false,grille);
        this.taxReduction = taxReduction;
        this.taxIncrease = taxIncrease;
        this.priceReduction = priceReduction;
        this.priceIncrease = priceIncrease;
        this.expenditureReduction = expenditureReduction;
        this.expenditureIncrease = expenditureIncrease;
        this.areLocalConsequences = areLocalConsequences;
        this.areGlobalConsequences = areGlobalConsequences;
        this.grilleManager = grilleManager;
        this.resourceManager = resourceManager;
    }

    @Override
    public void trigger() {
        System.out.println("Déclenchement de l'événement politique : " + name);
        isActive = true;
        ScheduledExecutorService eventScheduler = Executors.newScheduledThreadPool(1);

        if (areLocalConsequences) {
            System.out.println("Conséquences locales activées pour " + duration + " secondes.");

            // Calculer les impacts par intervalle
            int happinessImpactPerInterval = 0;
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
            int taxRateChangePerInterval = (int) totalTaxRateChange / duration;

            final int finalHappinessImpactPerInterval = happinessImpactPerInterval;

            // Planifier des impacts toutes les secondes
            eventScheduler.scheduleAtFixedRate(() -> {
                System.out.println("Application des impacts locaux");
                // Appliquer les impacts sur le bonheur
                for (Citizen citizen : grilleManager.getPopulation()) {
                    citizen.setHappiness(citizen.getHappiness() + finalHappinessImpactPerInterval);
                }

                // Appliquer les changements de taux de taxe
                resourceManager.setTaxRate(resourceManager.getTaxRate() + taxRateChangePerInterval);
            }, 0, 1, TimeUnit.SECONDS); // Toutes les secondes

            // Arrêter le scheduler après la durée de l'événement
            eventScheduler.schedule(() -> {
                eventScheduler.shutdown();
                isActive = false;
                System.out.println("Fin de l'événement politique : " + name);
            }, duration, TimeUnit.SECONDS);

        } else if (areGlobalConsequences) {
            // Logique pour les conséquences globales (à implémenter si nécessaire)
            System.out.println("Conséquences globales activées pour " + duration + " secondes.");
        }
    }

    @Override
    public void resolve() {
        isActive = false;
    }

    @Override
    public String getDescription() {
        StringBuilder description = new StringBuilder();    
        if (taxIncrease > 0) {
            description.append("Augmentation des taxes de ").append(taxIncrease).append(" %\n");
        }
        if (taxReduction > 0) {
            description.append("Réduction des taxes de ").append(taxReduction).append(" %\n");
        }
        if (priceIncrease > 0) {
            description.append("Augmentation des prix de ").append(priceIncrease).append(" %\n");
        }
        if (priceReduction > 0) {
            description.append("Réduction des prix de ").append(priceReduction).append(" %\n");
        }
        if (expenditureIncrease > 0) {
            description.append("Augmentation des dépenses de ").append(expenditureIncrease).append(" %\n");
        }
        if (expenditureReduction > 0) {
            description.append("Réduction des dépenses de ").append(expenditureReduction).append(" %\n");
        }
        return description.toString();
    }
}
