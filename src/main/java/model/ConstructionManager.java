package main.java.model;
// Gère la construction de structures dans une grille de jeu.
public class ConstructionManager {
    
    private int posX;
    private int posY;
    private CaseType targetTileType;
    private int cost;
    private boolean isInitialized;



    public ConstructionManager(){
        this.posX=0;
        this.posY=0;
        this.cost=0;
    }
    //nitialise le processus de construction et si il est faisable ou non.
    public boolean initializeConstruction(int x, int y, int TILE_SIZE, Grille grille, CaseType newTileType,Economy economy) {
        posX = x / TILE_SIZE;
        posY = y / TILE_SIZE;
    
        if (newTileType != CaseType.EMPTY && GameConfig.structureSizes.containsKey(newTileType)) {
            Integer structureSize = GameConfig.structureSizes.get(newTileType);
            int originX = posX;
            int originY = posY;
    
            int limitX = originX + structureSize - 1;
            int limitY = originY + structureSize - 1;
    
            // verif des limites de la grille
            if (limitX >= grille.getWidth() || limitY >= grille.getHeight()) {
                isInitialized=false;
                return false;
            }
    
            // verif que les cases sont vides
            for (int dy = originY; dy <= limitY; dy++) {
                for (int dx = originX; dx <= limitX; dx++) {
                    if (grille.getCase(dx, dy).getCaseType() != CaseType.EMPTY) {
                        isInitialized=false;
                        return false;
                    }
                }
            }
            this.cost = GameConfig.tileCost.get(newTileType); //coût de construction
            if (!economy.canAfford(cost)) {
                System.out.println("construction impossible : fonds insuffisants.");//ce qu'on devra afficher au joueur
                this.isInitialized=false;
                return false;
            }
    
            isInitialized = true;
            targetTileType = newTileType;
            
            return true;
        } else {
            this.isInitialized=false;
            return false;
        }
    }
    //Execution de processus de construction
    public void executeConstruction(Grille grille, Economy economy, ServiceManager serviceManager,
                                    PopulationManager populationManager) {
        if (!isInitialized) {
            System.out.println("Construction non initialisée. impossible d'exécuter la construction."); //ce qu'on devra afficher 
            return;
        }

        economy.spend(cost);
        Integer structureSize = GameConfig.structureSizes.get(targetTileType);
        int originX = posX;
        int originY = posY;

            for (int dy = originY; dy < originY + structureSize; dy++) {
                for (int dx = originX; dx < originX + structureSize; dx++) {
                    grille.setCase(dx, dy, targetTileType);
                }
            }

        processConstructionEffects(serviceManager, targetTileType, populationManager, grille);
            
    }
    //Traite les effets de la construction sur les services
    private void processConstructionEffects(ServiceManager serviceManager, CaseType newTileType,
                                       PopulationManager populationManager, Grille grille) {
    switch (newTileType) {
        case POLICE_STATION:
            serviceManager.setPolicePresent(serviceManager.getPolicePresent() + 1);
            serviceManager.calculatePoliceCoverage(grille, populationManager.getPopulation());
            break;
        case FIRE_STATION:
            serviceManager.setFirePresent(serviceManager.getFirePresent() + 1);
            serviceManager.calculateFireCoverage(grille, populationManager.getPopulation());
            break;
        case HOSPITAL:
            serviceManager.setHealthPresent(serviceManager.getHealthPresent() + 1);
            serviceManager.calculateHealthCoverage(grille, populationManager.getPopulation());
            break;
        case SCHOOL:
            serviceManager.setEducationPresent(serviceManager.getEducationPresent() + 1);
            serviceManager.calculateEducationCoverage(grille, populationManager.getPopulation());
            break;
        default:
            System.out.println("Type de structure non géré dans les effets de construction."); 
            break;
    }
}



    public CaseType getTargetTileType() {
        return targetTileType;
    }

    public void setTargetTileType(CaseType targetTileType) {
        this.targetTileType = targetTileType;
    }

    public void deductCost(Economy economy) {
        economy.spend(cost);
    }
    

    


}
