package main.java.model;

import java.awt.Image;

import javax.swing.ImageIcon;

import main.java.view.Metropolis;

public enum CarDirection 
{
    
    UP("asset/images/car_up.png") ,
    DOWN("asset/images/car_down.png") ,
    LEFT("asset/images/car_left.png") ,
    RIGHT("asset/images/car_right.png") ;

    private String imagePath;
    private Image image;

    CarDirection(String imagePath) 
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
