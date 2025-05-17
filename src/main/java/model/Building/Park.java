package main.java.model.Building;

import java.util.List;
import main.java.model.BuildingType;

public class Park extends EntertainmentBuilding {
    
    public Park(int xpos, int ypos ) {
        super(xpos, ypos); 
        setCostBuilding(15000);            
        setCostMaintainingBuilding(750);
        setProductionRate(30);   
        setPolution(-8);
        setcoverage(150);
        setBuildingType(BuildingType.PARK);

    }

    public Park(String[] parts) {
        super(parts);
    }
    @Override

        public void produce(){
    }

        @Override
    public List<InfluenceEffect> getInfluenceProfile() {
        return List.of(
            new InfluenceEffect(InfluenceType.POLLUTION, getPolution(), 1.0, null),
            new InfluenceEffect(InfluenceType.CITIZEN_HAPPINESS, 3, 1.0, ResidentialBuilding.class)
        );
    }


    @Override
    public void levelUp() {
        if (getLevel() < getMaxLevel()) {  
             setLevel(getLevel() + 1);
            setProductionRate(getProductionRate()*1.2);  
            setPolution(getPolution() *0.8);
            setHealth(getHealth()+10);
            setCostMaintainingBuilding(getCostMaintainingBuilding() - 75);
            setcoverage(getCoverage()+10);

         }    
    }

}