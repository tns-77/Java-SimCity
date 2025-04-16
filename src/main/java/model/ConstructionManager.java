package main.java.model;

/**
 * Gère la construction de structures dans une grille de jeu.
 * Cette classe vérifie si une construction est possible en fonction de la grille,
 * des finances et des règles du jeu, puis l'exécute si les conditions sont réunies.
 */
public class ConstructionManager {
    
    /** Position X en cases dans la grille. */
    private int posX;
    
    /** Position Y en cases dans la grille. */
    private int posY;
    
    /** Type de case cible à construire. */
    private BuildingType targetTileType;
    
    /** Coût de la construction. */
    private int cost;
    
    /** Indique si la construction a été initialisée correctement. */
    private boolean isInitialized;

    /**
     * Constructeur par défaut initialisant la position et le coût à 0.
     */
    public ConstructionManager() {
        this.posX = 0;
        this.posY = 0;
        this.cost = 0;
        this.isInitialized = false;
    }

    /**
     * Initialise le processus de construction et vérifie s'il est réalisable.
     * 
     * @param x          Coordonnée X en pixels.
     * @param y          Coordonnée Y en pixels.
     * @param TILE_SIZE  Taille d'une case en pixels.
     * @param grille     La grille de jeu contenant les cases.
     * @param newTileType Type de case à construire.
     * @param economy    Instance représentant l'économie du joueur.
     * @return true si la construction est réalisable, false sinon.
     */
    public boolean initializeConstruction(int x, int y, int TILE_SIZE, Grille grille, BuildingType newTileType, Economy economy) {
        posX = x / TILE_SIZE;
        posY = y / TILE_SIZE;

        if ( GameConfig.structureSizes.containsKey(newTileType)) {
            Integer structureSize = GameConfig.structureSizes.get(newTileType);
            int originX = posX;
            int originY = posY;
            int limitX = originX + structureSize - 1;
            int limitY = originY + structureSize - 1;

            // Vérification des limites de la grille
            if (limitX >= grille.getWidth() || limitY >= grille.getHeight()) {
                isInitialized = false;
                return false;
            }

            // Vérification que les cases sont libres
            for (int dy = originY; dy <= limitY; dy++) {
                for (int dx = originX; dx <= limitX; dx++) {
                    if (grille.getCase(dx, dy).getCaseType() != CaseType.CLEARED) {
                        isInitialized = false;
                        return false;
                    }
                }
            }

            // Vérification du coût de construction
            this.cost = GameConfig.tileCost.get(newTileType);
            if (!economy.canAfford(cost)) {
                //System.out.println("Construction impossible : fonds insuffisants.");
                this.isInitialized = false;
                return false;
            }

            isInitialized = true;
            targetTileType = newTileType;
            return true;
        } else {
            this.isInitialized = false;
            return false;
        }
    }

    /**
     * Exécute la construction si elle a été correctement initialisée.
     * 
     * @param grille           La grille de jeu où la construction est effectuée.
     * @param economy          L'économie du joueur, qui subira une dépense.
     * @param serviceManager   Gestionnaire des services (police, santé, éducation...).
     * @param populationManager Gestionnaire de la population.
     */
    public void executeConstruction(Grille grille, Economy economy, ServiceManager serviceManager,
                                    PopulationManager populationManager) {
        if (!isInitialized) {
            //System.out.println("Construction non initialisée. Impossible d'exécuter la construction.");
            return;
        }

        economy.spend(cost);
        Integer structureSize = GameConfig.structureSizes.get(targetTileType);
        int originX = posX;
        int originY = posY;

        for (int dy = originY; dy < originY + structureSize; dy++) {
            for (int dx = originX; dx < originX + structureSize; dx++) {
                grille.setBuildingTypeCase(dx, dy, targetTileType);
            }
        }

        processConstructionEffects(serviceManager, targetTileType, populationManager, grille);
    }

    /**
     * Traite les effets de la construction sur les services et la population.
     * 
     * @param serviceManager   Gestionnaire des services.
     * @param newTileType      Type de bâtiment construit.
     * @param populationManager Gestionnaire de la population.
     * @param grille           La grille de jeu.
     */
    private void processConstructionEffects(ServiceManager serviceManager, BuildingType newTileType,
                                            PopulationManager populationManager, Grille grille) {
        switch (newTileType) {
            case POLICE:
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
                //System.out.println("Type de structure non géré dans les effets de construction.");
                break;
        }
    }

    /**
     * Obtient le type de bâtiment en cours de construction.
     * 
     * @return Le type de case cible.
     */
    public BuildingType getTargetTileType() {
        return targetTileType;
    }

    /**
     * Définit le type de bâtiment à construire.
     * 
     * @param targetTileType Le nouveau type de case cible.
     */
    public void setTargetTileType(BuildingType targetTileType) {
        this.targetTileType = targetTileType;
    }

    /**
     * Déduit le coût de la construction de l'économie du joueur.
     * 
     * @param economy L'économie du joueur.
     */
    public void deductCost(Economy economy) {
        economy.spend(cost);
    }
}

