package main.java.model;

import java.awt.Image;

import javax.swing.ImageIcon;

import main.java.view.Metropolis;

public enum VehiculeDirection 
{
    
    CAR_UP("asset/Vehicle/Car_up.png") ,
    CAR_DOWN("asset/Vehicle/Car_down.png") ,
    CAR_LEFT("asset/Vehicle/Car_left.png") ,
    CAR_RIGHT("asset/Vehicle/Car_right.png") ,

    BUS_UP("asset/Vehicle/Bus_up.png"),
    BUS_DOWN("asset/Vehicle/Bus_down.png"),
    BUS_LEFT("asset/Vehicle/Bus_left.png"),
    BUS_RIGHT("asset/Vehicle/Bus_right.png");

    private String imagePath;
    private Image image;

    VehiculeDirection(String imagePath) 
    {
        this.imagePath = Metropolis.findValidPath(imagePath);
        if (this.imagePath != null) {
            ImageIcon imageIcon = new ImageIcon(this.imagePath);
            this.image = imageIcon.getImage();
        }
    }

    public String getImagePath() 
    {
        return this.imagePath;
    }
    public Image getImage() 
    {
        return this.image;
    }

}
