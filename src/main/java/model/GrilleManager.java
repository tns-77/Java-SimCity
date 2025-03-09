package main.java.model;

import main.java.model.Building.Building;
import main.java.view.Metropolis;

public class GrilleManager {

    // taille qu'on définit dès le début qu'on pourra modifier par la suite
    public static final int WORLD_WIDTH = 2000;
    public static final int WORLD_HEIGHT = 2000;
    public static final int TILE_SIZE = 50;
    private CaseType currentType = CaseType.ROAD;
    private Metropolis metropolis;

    private Economy economy ;
    private PopulationManager populationManager ;
    private SatisfactionManager satisfactionManager ;
    private ServiceManager serviceManager ;
    private TaxManager taxManager ;
    private UtilityManager utilityManager ;
    private DemolishManager demolishManager ;

    private Grille grille;
    private boolean cableView;

    private Building selectedBuilding;
    private boolean buildingOption;
    public int x2;
    public int y2;

    public GrilleManager (Metropolis metropolis) {
        this.metropolis = metropolis;
        grille = new Grille(WORLD_WIDTH / TILE_SIZE, WORLD_HEIGHT / TILE_SIZE);
        economy = new Economy(100001) ;
        populationManager = new PopulationManager() ;
        satisfactionManager = new SatisfactionManager() ;
        serviceManager = new ServiceManager() ;
        taxManager = new TaxManager(10 ) ;
        utilityManager = new UtilityManager() ;
        demolishManager = new DemolishManager() ;
    }

    public void showOption(int x, int y) {
        int xWOffset = x + metropolis.getCamera().getX();
        int yWOffset = y + metropolis.getCamera().getY();
        if (isInsideGrid(xWOffset, yWOffset)) {
            int xGrid = xWOffset / TILE_SIZE;
            int yGrid = yWOffset / TILE_SIZE;
            // selectedBuilding = grille.getCase(xGrid, yGrid);
            grille.getCase(xGrid, yGrid).getCaseType();
            x2 = xWOffset;
            y2 = yWOffset;
            buildingOption = true;
        }
    }

    public void mouseClicked(int x, int y) {
        int xWOffset = x + metropolis.getCamera().getX();
        int yWOffset = y + metropolis.getCamera().getY();
        if (isInsideGrid(xWOffset, yWOffset)) {
            if (!buildingOption) {
                int xGrid = xWOffset / TILE_SIZE;
                int yGrid = yWOffset / TILE_SIZE;
                if (!cableView) {
                    grille.setCase(xGrid, yGrid, currentType);
                }
                else {
                    grille.setElectricityCable(xGrid, yGrid);
                }
            }
            else {
                if (isInsideRect(x2 - 12 - 45, y2 - 30, 25, 25, xWOffset, yWOffset)) {
                    System.out.println("1");
                }
                else if (isInsideRect(x2 - 12 - 45 + 30, y2 - 30, 25, 25, xWOffset, yWOffset)) {
                    System.out.println("2");
                }
                else if (isInsideRect(x2 - 12 - 45 + 60, y2 - 30, 25, 25, xWOffset, yWOffset)) {
                    System.out.println("3");
                }
                else if (isInsideRect(x2 - 12 - 45 + 90, y2 - 30, 25, 25, xWOffset, yWOffset)) {
                    System.out.println("4");
                }
            }
        }
    }

    private boolean isInsideRect(int x, int y, int width, int height, int x2, int y2) {
        return x < x2 && y < y2 && x + width > x2 && y + height > y2;
    }

    public void getCaseType(int x, int y) {
        int xWOffset = x + metropolis.getCamera().getX();
        int yWOffset = y + metropolis.getCamera().getY();
        if (isInsideGrid(xWOffset, yWOffset)) {
            int xGrid = xWOffset / TILE_SIZE;
            int yGrid = yWOffset / TILE_SIZE;
            if (!cableView) {
                System.out.println(grille.getCase(xGrid, yGrid).getCaseType());
            }
            else {
                System.out.println(isElectricityCableConnected(xGrid, yGrid, 0));
            }
        }
    }

    private boolean isElectricityCableConnected(int x, int y, int step) {
        if (isNotElectricityCable(x, y, step)) {
            return false;
        }
        else if (grille.getCase(x, y).getCaseType() == CaseType.POWER_PLANT) {
            return true;
        }
        return isElectricityCableConnected(x + 1, y, step + 1) ||
                isElectricityCableConnected(x, y + 1, step + 1) ||
                isElectricityCableConnected(x - 1, y, step + 1) ||
                isElectricityCableConnected(x, y - 1, step + 1);
    }

    private boolean isNotElectricityCable(int x, int y, int step) {
        return step > 8 ||
                x < 0 || y < 0 || x >= grille.getWidth() || y >= grille.getHeight() ||
                !grille.getCase(x, y).isElectricityCable();
    }

    public void changeType() {
        CaseType[] t = CaseType.values();
        for (int i = 0; i < t.length; i++) {
            if (currentType == t[i]) {
                if (i < t.length - 1) {
                    currentType = t[i + 1];
                    System.out.println("Current type is : " + currentType);
                    return;
                }
                else {
                    currentType = t[0];
                    System.out.println("Current type is : " + currentType);
                    return;
                }
            }
        }
        
    }

    private boolean isInsideGrid (int x , int y )
    {
        return x >= 0 && x < WORLD_WIDTH && y >= 0 && y < WORLD_HEIGHT ; 
    }

    public Grille getGrille() {
        return grille;
    }

    public boolean isCableView() {
        return cableView;
    }

    public void setCableView() {
        this.cableView = !cableView;
    }

    public Economy getEconomy() {
        return economy;
    }
    public PopulationManager getPopulationManager() {
        return populationManager;
    }
    public SatisfactionManager getSatisfactionManager() {
        return satisfactionManager;
    }
    public ServiceManager getServiceManager() {
        return serviceManager;
    }
    public TaxManager getTaxManager() {
        return taxManager;
    }
    public UtilityManager getUtilityManager() {
        return utilityManager;
    }
    public DemolishManager getDemolishManager() {
        return demolishManager;
    }

    public boolean isBuildingOption() {
        return buildingOption;
    }
    
}
