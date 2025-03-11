package main.java.model;

public class EnergeticCrisis  extends PoliticalEvent {
    
    public EnergeticCrisis(Grille grille, Map map, ResourceManager resourceManager) {
        super("Crise Énergetique",grille,120,0,5,0,5,0,10,true,false,map,resourceManager);
    }

}
