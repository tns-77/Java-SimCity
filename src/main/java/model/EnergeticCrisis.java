package main.java.model;

public class EnergeticCrisis  extends PoliticalEvent {
    
    public EnergeticCrisis(Grille grille, ResourceManager resourceManager, GrilleManager grilleManager) {
        super("Crise Énergetique",grille,120,0,5,0,5,0,10,true,false,grilleManager,resourceManager);
    }

}
