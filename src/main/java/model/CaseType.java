package main.java.model;

import javax.swing.ImageIcon;
import java.awt.Image; 

public enum CaseType 
{
    EMPTY("") ,
    ROAD("") ,
    RESIDENTIAL("") ,     
    COMMERCIAL("") ,
    INDUSTRIAL("") ,
    POLICE_STATION("") ,
    FIRE_STATION("") ,
    SCHOOL("") ,
    HOSPITAL("") ,
    FOREST("") ,
    POWER_PLANT("") ,
    WATER_TOWER ("") ;


    private String imagePath ;
    private Image image ;

    CaseType(String imagePath)
    {
        this.imagePath = imagePath ;
        ImageIcon imageIcon = new ImageIcon(imagePath) ;
        this.image = imageIcon.getImage() ;
    }

    public String getImagePath()
    {
        return this.imagePath ;
    }
    public Image getImage ()
    {
        return this.image ;
    }

}