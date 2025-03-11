package main.java.model;

/**
 * La classe {@code DemolishManager} gère la suppression des structures dans le
 * jeu. Elle permet d'initialiser la suppression d'une structure, d'exécuter la
 * suppression en calculant les effets sur les services et la population, et de
 * traiter les remboursements.
 */
public class DemolishManager {

    private int posX;
    private int posY;
    private BuildingType targetTileType;
    private int reimbursement;

    /**
     * Constructeur par défaut de {@code DemolishManager}. Initialise les
     * coordonnées et le remboursement à zéro.
     */
    public DemolishManager() {
        this.posX = 0;
        this.posY = 0;
        this.reimbursement = 0;
    }

    /**
     * Initialise la suppression d'une structure en calculant la position et le
     * type de la tuile cible à partir des coordonnées spécifiées.
     *
     * @param x La position en x de la tuile.
     * @param y La position en y de la tuile.
     * @param TILE_SIZE La taille des tuiles sur la grille.
     * @param grille La grille de jeu.
     * @return Le type de la tuile cible.
     */
    public BuildingType initializeRemoval(int x, int y, int TILE_SIZE, Grille grille) {
        posX = x / TILE_SIZE;
        posY = y / TILE_SIZE;
        Case currentTile = grille.getCase(posX, posY);
        targetTileType = currentTile.getBuildingType();
        setTargetTileType(targetTileType);
        return targetTileType;
    }

    /**
     * Exécute la suppression de la structure située à la position spécifiée et
     * calcule les effets de cette suppression sur les services et la
     * population.
     *
     * @param grille La grille de jeu.
     * @param economy L'économie du jeu, utilisée pour calculer le
     * remboursement.
     * @param serviceManager Le gestionnaire des services pour traiter les
     * effets de la suppression.
     * @param populationManager Le gestionnaire de la population pour calculer
     * les effets sur la population.
     */
    public void executeRemoval(Grille grille, Economy economy, ServiceManager serviceManager,
            PopulationManager populationManager) {

        if (GameConfig.structureSizes.containsKey(targetTileType)) {
            Integer structureSize = GameConfig.structureSizes.get(targetTileType);
            int originX = posX;
            int originY = posY;
            while (originX > 0 && grille.getCase(originX - 1, posY).getBuildingType() == targetTileType) {
                originX--;
            }
            while (originY > 0 && grille.getCase(posX, originY - 1).getBuildingType() == targetTileType) {
                originY--;
            }

            int limitX = originX + structureSize - 1;
            int limitY = originY + structureSize - 1;

            if (limitX < grille.getWidth() && limitY < grille.getHeight()) {
                Case cell = new Case(targetTileType);
                reimbursement = economy.calculateRefund(cell);

                for (int dy = originY; dy <= limitY; dy++) {
                    for (int dx = originX; dx <= limitX; dx++) {
                        grille.setTypeCase(dx, dy, CaseType.CLEARED);
                    }
                }

                processRemovalEffects(serviceManager, targetTileType, populationManager, grille);
            }
        }
    }

    /**
     * Traite les effets de la suppression d'une structure sur les services
     * (police, pompiers, hôpitaux, écoles).
     *
     * @param serviceManager Le gestionnaire des services pour mettre à jour les
     * effets sur les services.
     * @param targetTileType Le type de la structure supprimée.
     * @param populationManager Le gestionnaire de la population pour mettre à
     * jour les effets sur la population.
     * @param grille La grille de jeu pour recalculer la couverture des services
     * si nécessaire.
     */
    public void processRemovalEffects(ServiceManager serviceManager, BuildingType targetTileType,
            PopulationManager populationManager, Grille grille) {

        if (targetTileType == BuildingType.POLICE) {
            int policePresent = serviceManager.getPolicePresent();
            int policeCoverage = serviceManager.getPoliceCoverage();
            policePresent--;
            if (policePresent == 0) {
                policeCoverage = 0;
            } else {
                serviceManager.calculatePoliceCoverage(grille, populationManager.getPopulation());
                policeCoverage = serviceManager.getPoliceCoverage();
            }
            serviceManager.setPolicePresent(policePresent);
            serviceManager.setPoliceCoverage(policeCoverage);
        } else if (targetTileType == BuildingType.FIRE_STATION) {
            int firePresent = serviceManager.getFirePresent();
            int fireCoverage = serviceManager.getFireCoverage();
            firePresent--;
            if (firePresent == 0) {
                fireCoverage = 0;
            } else {
                serviceManager.calculateFireCoverage(grille, populationManager.getPopulation());
                fireCoverage = serviceManager.getFireCoverage();
            }
            serviceManager.setFirePresent(firePresent);
            serviceManager.setFireCoverage(fireCoverage);
        } else if (targetTileType == BuildingType.HOSPITAL) {
            int healthPresent = serviceManager.getHealthPresent();
            int healthCoverage = serviceManager.getHealthCoverage();
            healthPresent--;
            if (healthPresent == 0) {
                healthCoverage = 0;
            } else {
                serviceManager.calculateHealthCoverage(grille, populationManager.getPopulation());
                healthCoverage = serviceManager.getHealthCoverage();
            }
            serviceManager.setHealthPresent(healthPresent);
            serviceManager.setHealthCoverage(healthCoverage);
        } else if (targetTileType == BuildingType.SCHOOL) {
            int educationPresent = serviceManager.getEducationPresent();
            int educationCoverage = serviceManager.getEducationCoverage();
            educationPresent--;
            if (educationPresent == 0) {
                educationCoverage = 0;
            } else {
                serviceManager.calculateEducationCoverage(grille, populationManager.getPopulation());
                educationCoverage = serviceManager.getEducationCoverage();
            }
            serviceManager.setEducationPresent(educationPresent);
            serviceManager.setEducationCoverage(educationCoverage);
        }
    }

    /**
     * Retourne le type de la tuile cible à supprimer.
     *
     * @return Le type de la tuile cible.
     */
    public BuildingType getTargetTileType() {
        return targetTileType;
    }

    /**
     * Définit le type de la tuile cible à supprimer.
     *
     * @param targetTileType Le type de la tuile cible.
     */
    public void setTargetTileType(BuildingType targetTileType) {
        this.targetTileType = targetTileType;
    }

    /**
     * Déclenche le remboursement de la suppression de la structure.
     *
     * @param economy L'économie du jeu pour ajouter le remboursement.
     */
    public void issueReimbursement(Economy economy) {
        economy.earn(reimbursement);
    }
}
