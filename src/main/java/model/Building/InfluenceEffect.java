package main.java.model.Building;

import main.java.model.Case;
import main.java.model.Citizen;

public class InfluenceEffect {
    private final InfluenceType type;
    private final double intensity;
    private final double weight;
    private final Class<? extends Building> targetClass;

    public InfluenceEffect(InfluenceType type, double intensity, double weight, Class<? extends Building> targetClass) {
        this.type = type;
        this.intensity = intensity;
        this.weight = weight;
        this.targetClass = targetClass;
    }

    public boolean appliesTo(Building target) {
        return targetClass == null || (target != null && targetClass.isInstance(target));
    }


     public void apply(Case targetCase, Building targetBuilding, double distanceFactor) {
        double baseDelta = getWeightedDelta(distanceFactor);
    
        switch (type) {
            case POLLUTION -> {
                double current = targetCase.getPolution();
                targetCase.setPolution(applySmooth(current, baseDelta));
            }
            case CRIMINALITE -> {
                double current = targetCase.getCriminalite();
                targetCase.setCriminalite(applySmooth(current, baseDelta));
            }
    
            case CITIZEN_HEALTH -> {
                if (targetBuilding instanceof ResidentialBuilding res) {
                    for (Citizen c : res.getResidents()) {
                        int adjusted = (int) applySmooth(c.getHealth(), baseDelta);
                        c.setHealth((int)clamp(adjusted, 0, 100));
                    }
                }
            }
    
            case CITIZEN_HAPPINESS -> {
                if (targetBuilding instanceof ResidentialBuilding res) {
                    for (Citizen c : res.getResidents()) {
                        int adjusted = (int) applySmooth(c.getHappiness(), baseDelta);
                        c.setHappiness((int)clamp(adjusted, 0, 100));
                    }
                }
            }
    
            case CITIZEN_REVENU -> {
                if (targetBuilding instanceof ResidentialBuilding res) {
                    for (Citizen c : res.getResidents()) {
                        c.setRevenu(c.getRevenu() + baseDelta);
                    }
                }
            }
    
            case REVENUE -> {
                if (targetBuilding instanceof CompanyBuilding comp) {
                    comp.setRevenue(comp.getRevenue() * (1 + baseDelta));
                }
            }
    
            case SERVICE_QUALITY -> {
                if (targetBuilding instanceof ServiceBuilding svc) {
                    double current = svc.getServiceQuality() * 100;
                    double newVal = applySmooth(current, baseDelta);
                    svc.setServiceQuality(clamp(newVal / 100.0, 0.0, 1.0));
                }
            }
    
            case BUILDING_HEALTH -> {
                if (targetBuilding != null) {
                    double current = targetBuilding.getHealth();
                    targetBuilding.setHealth((int) clamp(applySmooth(current, baseDelta), 0, 100));
                }
            }
        }
    }

    private double clamp(double v, double min, double max) {
        return Math.max(min, Math.min(max, v));
    }
    
    private double applySmooth(double current, double delta) {
        double factor = delta > 0
            ? (1.0 - (current / 100.0))
            : (current / 100.0);
    
        factor = clamp(factor, 0.1, 1.0); // minimum 10% d'effet
    
        return current + delta * factor;
    }

    public InfluenceType getType() {
        return type;
    }

    public double getWeightedDelta(double distanceFactor) {
        return intensity * weight * distanceFactor;
    }
}
