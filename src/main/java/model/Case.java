package main.java.model;

import java.awt.Image;

public class Case
{
    private CaseType caseType ;
    private Image image ;
    private boolean electricityCable;

    public Case (CaseType caseType)
    {
        this.caseType = caseType ;
        this.image = caseType.getImage() ;
        this.electricityCable = false;
    }

    public CaseType getCaseType ()
    {
        return this.caseType ;
    }

    public Image getImage ()
    {
        return this.image ;
    }
    public void SetType(CaseType type)
    {
        this.caseType = type ;
    }
    public void setElectricityCable(boolean electricityCable) {
        this.electricityCable = electricityCable;
    }
    public boolean isElectricityCable() {
        return electricityCable;
    }
}