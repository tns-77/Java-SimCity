package main.java.model;

import java.awt.Image;

import javax.swing.ImageIcon;

import main.java.view.Metropolis;

public enum CarDirection 
{
    
    UP("asset/Vehicle/up.png") ,
    DOWN("asset/Vehicle/down.png") ,
    LEFT("asset/Vehicle/left.png") ,
    RIGHT("asset/Vehicle/right.png") ;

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
