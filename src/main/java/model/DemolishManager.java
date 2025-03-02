package main.java.model;

public class DemolishManager 
{
    private int posX;
    private int posY;
    private CaseType targetTileType;
    private int reimbursement;

    public DemolishManager() {
        this.posX = 0;
        this.posY = 0;
        this.reimbursement = 0;
    }

    public CaseType initializeRemoval(int x, int y, int TILE_SIZE, Grille grille) 
    {

        posX = x / TILE_SIZE;
        posY = y / TILE_SIZE;
        Case currentTile = grille.getCase(posX, posY);
        targetTileType = currentTile.getCaseType();
        setTargetTileType(targetTileType);
        return targetTileType;

    }

    public void executeRemoval(Grille grille, Economy economy, ServiceManager serviceManager,
            PopulationManager populationManager) 
    {

        if (targetTileType != CaseType.EMPTY && GameConfig.structureSizes.containsKey(targetTileType)) 
        {
            Integer structureSize = GameConfig.structureSizes.get(targetTileType);
            int originX = posX;
            int originY = posY;
            while (originX > 0 && grille.getCase(originX - 1, posY).getCaseType() == targetTileType) {
                originX--;
            }
            while (originY > 0 && grille.getCase(posX, originY - 1).getCaseType() == targetTileType) {
                originY--;
            }

            int limitX = originX + structureSize - 1;
            int limitY = originY + structureSize - 1;

            if (limitX < grille.getWidth() && limitY < grille.getHeight()) {

                reimbursement = economy.calculateRefund(targetTileType);

                for (int dy = originY; dy <= limitY; dy++) {
                    for (int dx = originX; dx <= limitX; dx++) {
                        grille.setCase(dx, dy, CaseType.EMPTY);
                    }
                }

                processRemovalEffects(serviceManager, targetTileType, populationManager, grille);
            }
        }
    }

    public void processRemovalEffects(ServiceManager serviceManager, CaseType targetTileType,
            PopulationManager populationManager, Grille grille) 
            {

        if (targetTileType == CaseType.POLICE_STATION) 
        {
            int policePresent = serviceManager.getPolicePresent();
            int policeCoverage = serviceManager.getPoliceCoverage();
            policePresent--;
            if(policePresent == 0)
            {
                policeCoverage = 0 ;
            }
            else {
                serviceManager.calculatePoliceCoverage(grille , populationManager.getPopulation());
                policeCoverage = serviceManager.getPoliceCoverage();
            }
            serviceManager.setPolicePresent(policePresent);
            serviceManager.setPoliceCoverage(policeCoverage);
        } 
        else if (targetTileType == CaseType.FIRE_STATION) 
        {
            int firePresent = serviceManager.getFirePresent();
            int fireCoverage = serviceManager.getFireCoverage();
            firePresent--;
            if(firePresent == 0)
            {
                fireCoverage = 0 ;
            }
            else {
                serviceManager.calculateFireCoverage(grille , populationManager.getPopulation());
                fireCoverage = serviceManager.getFireCoverage();
            }
            serviceManager.setFirePresent(firePresent);
            serviceManager.setFireCoverage(fireCoverage);
        } 
        else if (targetTileType == CaseType.HOSPITAL)         
        {
            int healthPresent = serviceManager.getHealthPresent();
            int healthCoverage = serviceManager.getHealthCoverage();
            healthPresent--;
            if(healthPresent == 0)
            {
                healthCoverage = 0 ;
            }
            else {
                serviceManager.calculateHealthCoverage(grille , populationManager.getPopulation());
                healthCoverage = serviceManager.getHealthCoverage();
            }
            serviceManager.setHealthPresent(healthPresent);
            serviceManager.setHealthCoverage(healthCoverage);
        }
        else if (targetTileType == CaseType.SCHOOL)         
        {
            int educationPresent = serviceManager.getEducationPresent();
            int educationCoverage = serviceManager.getEducationCoverage();
            educationPresent--;
            if(educationPresent == 0)
            {
                educationCoverage = 0 ;
            }
            else {
                serviceManager.calculateEducationCoverage(grille , populationManager.getPopulation());
                educationCoverage = serviceManager.getEducationCoverage();
            }
            serviceManager.setEducationPresent(educationPresent);
            serviceManager.setEducationCoverage(educationCoverage);
        }
    }

    public CaseType getTargetTileType() {
        return targetTileType;
    }

    public void setTargetTileType(CaseType targetTileType) {
        this.targetTileType = targetTileType;
    }

    public void issueReimbursement(Economy economy) {
        economy.earn(reimbursement);
    }
}
