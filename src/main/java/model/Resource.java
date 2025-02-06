package main.java.model;

public abstract class Resource {
    
    private String type;
    private boolean collected;
    private int quantity;

    public Resource(String type, int quantity) {
        this.type = type;
        this.quantity = quantity;
    }

    public Resource(String type) {
        this(type, 0);
    }

    public String getType() {
        return type;
    }

    public boolean isCollected() {
        return collected;
    }

    public int getQuantity() {
        return quantity;
    }
}