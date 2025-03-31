package main.java.model;

public class BuildingDiagnostic {
    private double bonheur;
    private double pollution;
    private double criminalite;
    private int population;

    public BuildingDiagnostic(double bonheur, double pollution, double criminalite, int population) {
        this.bonheur = bonheur;
        this.pollution = pollution;
        this.criminalite = criminalite;
        this.population = population;
    }

    public double getBonheur() {
        return bonheur;
    }

    public double getPollution() {
        return pollution;
    }

    public double getCriminalite() {
        return criminalite;
    }

    public int getPopulation() {
        return population;
    }
}
