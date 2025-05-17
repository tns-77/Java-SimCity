package main.java.model.ElectricGraph;

public class ElectricNode {
    private int id;
    private int x, y;
    private boolean isSource;
    private boolean isSink;
    private double capacity; // Production (si source) ou demande (si puits)

    public ElectricNode(int id, int x, int y, boolean isSource, boolean isSink, double capacity) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.isSource = isSource;
        this.isSink = isSink;
        this.capacity = capacity;
    }

    public int getId() { return id; }
    public int getX() { return x; }
    public int getY() { return y; }
    public boolean isSource() { return isSource; }
    public boolean isSink() { return isSink; }
    public double getCapacity() { return capacity; }
}

