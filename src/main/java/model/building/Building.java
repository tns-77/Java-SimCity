package main.java.model.building;

public abstract class Building {

    private int width, height;
    private int xpos; 
    private int ypos; 
    private boolean accesWater; 
    private boolean accesElectricity;
    private int costBuilding;
    private int costMaintainingBuilding; 
    private int health;
    private int Humancapacity;
    private int level;
    private boolean isDestroyed;


    public Building(int xpos, int ypos) {
        this.xpos = xpos;
        this.ypos = ypos;
        this.level = 1;
        this.isDestroyed = false;
        this.accesWater=false;
        this.accesElectricity=false;
        this.health=100;
    }

    // Méthodes abstraites
    public abstract void levelUp();  // Chaque sous-classe doit définir son évolution



     // Méthodes pour gérer l'état du bâtiment
     public void takeDamage(int damage) {
        this.health = Math.max(0, this.health - damage);
        if (this.health == 0) {
            this.isDestroyed = true;
        }
    }

    public void repair(int amount) {
        if (!isDestroyed) {
            this.health = Math.min(100, this.health + amount);
        }
    }



    // Getters et Setters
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

    public int getCostMaintainingBuilding() {
        return costMaintainingBuilding;
    }

    public void setCostMaintainingBuilding(int costMaintainingBuilding) {
        this.costMaintainingBuilding = costMaintainingBuilding;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public int getCapacity() {
        return Humancapacity;
    }

    public void setCapacity(int capacity) {
        this.Humancapacity = capacity;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public boolean isDestroyed() {
        return isDestroyed;
    }

    public void setDestroyed(boolean isDestroyed) {
        this.isDestroyed = isDestroyed;
    }

   

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

   

   
}
