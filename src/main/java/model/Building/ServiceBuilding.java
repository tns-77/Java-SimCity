package main.java.model.Building;

import java.security.Provider.Service;
import java.util.ArrayList;

import main.java.model.BuildingType;
import main.java.model.Citizen;

/**
 * Classe abstraite représentant un bâtiment de service public.
 * Les bâtiments de service public n'engendrent pas directement de revenus, 
 * mais influencent la ville en améliorant divers aspects tels que la santé, l'éducation ou la sécurité.
 */
public abstract class ServiceBuilding extends Building {
    
    /**
     * Niveau de qualité du service fourni par le bâtiment (valeur entre 0.0 et 1.0).
     */
    private double serviceQuality;
    private ServiceType ServiceType;

    /**
     * Constructeur de la classe `ServiceBuilding`.
     * Initialise un bâtiment de service avec une qualité de service par défaut et sans zone de couverture définie.
     *
     * @param xpos Position en X du bâtiment sur la carte.
     * @param ypos Position en Y du bâtiment sur la carte.
     */
    public ServiceBuilding(int xpos, int ypos) {
        super(xpos, ypos,null);
        this.serviceQuality = 1.0; // Qualité de service maximale par défaut
        setMaxLevel(2);
    }

    protected ServiceBuilding(String[] parts, ArrayList<Citizen> employee) {
        super(parts, employee);
        double serviceQuality = Double.parseDouble(parts[21]);
        ServiceType serviceType = Enum.valueOf(ServiceType.class, parts[22]);
        this.serviceQuality = serviceQuality;
        this.ServiceType = serviceType;
    }


    /**
     * Améliore le niveau du bâtiment de service.
     * Augmente la qualité du service fourni et la zone de couverture du service.
     * Affiche un message indiquant l'amélioration effectuée.
     */
    @Override
    public void levelUp() {
        setLevel(getLevel() + 1); // Augmente le niveau du bâtiment
        this.serviceQuality = Math.min(1.0, this.serviceQuality + 0.1); // Amélioration de la qualité (max 1.0)
    }

    /**
     * Retourne la qualité du service fourni par le bâtiment.
     * @return Un double représentant la qualité du service (entre 0.0 et 1.0).
     */
    public double getServiceQuality() {
        return serviceQuality;
    }

    /**
     * Définit la qualité du service fourni par le bâtiment.
     * @param serviceQuality Nouvelle qualité du service (valeur entre 0.0 et 1.0).
     */
    public void setServiceQuality(double serviceQuality) {
        this.serviceQuality = serviceQuality;
    }

    public ServiceType getServiceType() {
        return ServiceType;
    }

    public void setServiceType(ServiceType ServiceType) {
        this.ServiceType = ServiceType;
    }

    @Override
    public String toString() {
        return super.toString() + "," + serviceQuality +
                "," + ServiceType;
    }





}

