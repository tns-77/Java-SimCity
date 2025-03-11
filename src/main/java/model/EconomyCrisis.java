package main.java.model;

import main.java.model.Building.*;

public class EconomyCrisis extends PoliticalEvent {
    
    public EconomyCrisis(Grille grille, Map map, ResourceManager resourceManager) {
        super("Crise Économique",grille,180,0,15,0,5,10,0, true, false,map,resourceManager);
    }

}
