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


    public PoliticalEvent(String name, int duration, int taxReduction, int taxIncrease, int priceReduction, int priceIncrease, int expenditureReduction, int expenditureIncrease, Boolean areLocalConsequences, Boolean areGlobalConsequences) {
        super(name,duration,false);
        this.taxReduction = taxReduction;
        this.taxIncrease = taxIncrease;
        this.priceReduction = priceReduction;
        this.priceIncrease = priceIncrease;
        this.expenditureReduction = expenditureReduction;
        this.expenditureIncrease = expenditureIncrease;
        this.areLocalConsequences = areLocalConsequences;
        this.areGlobalConsequences = areGlobalConsequences;
    }

    @Override
    public void trigger() {
        isActive = true;
        if (areLocalConsequences) {
            
        } else if (areGlobalConsequences) {

        }
        ResourceManager resourceManager = Game.getResourceManager();
        resourceManager.setTaxRate(resourceManager.getTaxRate() - taxReduction);
        resourceManager.increaseGlobalSatisfaction(15);
    }

    @Override
    public void resolve() {
        isActive = false;
    }
}
