package main.java.model.ElectricGraph;

public class ElectricEdge {
    private ElectricNode from;
    private ElectricNode to;
    private double weight;
    private int flow;
    private double capacity; 


    public ElectricEdge(ElectricNode from, ElectricNode to, double weight,double capacity) {
        this.from = from;
        this.to = to;
        this.weight = weight;
        this.flow=0;
        this.capacity=capacity;
    }

    public ElectricNode getFrom() { return from; }
    public ElectricNode getTo() { return to; }
    public double getWeight() { return weight; }

    
    public double getCapacity() {
        return capacity;
    }
    
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
    
    public int getFlow() {
        return flow;
    }
    
    public void setFlow(int flow) {
        this.flow = flow;
    }
    
    public double getRemainingCapacity() {
        return capacity - flow;
    }
    
    public void addFlow(double value) {
        this.flow += value;
    }
    
    
}

