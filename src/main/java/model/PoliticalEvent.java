package main.java.model;

public class PoliticalEvent extends Event {

    private int duration;
    private float taxReduction;

    public PoliticalEvent(float taxReduction) {
        this.name = "Réforme fiscale";
        this.description = "Baisse des taxes de " + taxReduction * 100 + "%";
        this.taxReduction = taxReduction;
    }

    @Override
    public void trigger() {
        isActive = true;
        ResourceManager resourceManager = Game.getResourceManager();
        resourceManager.setTaxRate(resourceManager.getTaxRate() - taxReduction);
        resourceManager.increaseGlobalSatisfaction(15);
    }

    @Override
    public void resolve() {
        isActive = false;
        Game.getResourceManager().resetTaxRate();
        Game.getEventManager().notifyPlayer("La réforme fiscale a expiré.");
    }
}
