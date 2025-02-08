package main.java.model.building;

public abstract class Building {


    private int with,height;
    private int xpos; //position en x
    private int ypos; //position en y
    private boolean accesWater; 
    private boolean accesElectricity;
    private int costBuilding;
    private int costEntreteningBulding;
    private int health;
    private int capacity;
    private int level;
    private boolean isdestroy;
    private  double productivity;
    
    

    public Building(int xpos,int ypos){
        this.xpos=xpos;
        this.ypos=ypos;
        this.level=1;
        this.isdestroy=false;

    }

    public int getXpos() {
        return xpos;
    }

    public void setXpos(int xpos) {
        this.xpos = xpos;
    }

    public int getYpos() {
        return ypos;
    }

    public void setYpos(int ypos) {
        this.ypos = ypos;
    }

    public boolean isAccesWater() {
        return accesWater;
    }

    public void setAccesWater(boolean accesWater) {
        this.accesWater = accesWater;
    }

    public boolean isAccesElectricity() {
        return accesElectricity;
    }

    public void setAccesElectricity(boolean accesElectricity) {
        this.accesElectricity = accesElectricity;
    }

    public int getCostBuilding() {
        return costBuilding;
    }

    public void setCostBuilding(int costBuilding) {
        this.costBuilding = costBuilding;
    }

    public int getCostEntreteningBulding() {
        return costEntreteningBulding;
    }

    public void setCostEntreteningBulding(int costEntreteningBulding) {
        this.costEntreteningBulding = costEntreteningBulding;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public boolean isIsdestroy() {
        return isdestroy;
    }

    public void setIsdestroy(boolean isdestroy) {
        this.isdestroy = isdestroy;
    }

    public double getProductivity() {
        return productivity;
    }

    public void setProductivity(double productivity) {
        this.productivity = productivity;
    }

    public int getWith() {
        return with;
    }

    public int getHeight() {
        return height;
    }
    
    
    
}
