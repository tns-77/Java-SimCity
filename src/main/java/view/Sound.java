package main.java.view;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sound {
    Clip clip ;
    URL[] soundURL  = new URL[10] ;

    public Sound(){
        soundURL[0] = getClass().getResource("");    //music
        soundURL[1] = getClass().getResource("");     //sound effect pour la construction 
        soundURL[2] = getClass().getResource("");     //sound effect pour la destruction 
    }

    public void setFile(int i){
        try{
            AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]) ;
            clip = AudioSystem.getClip() ;
            clip.open(ais);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public void play(){
        clip.start();
    }
    public void loop(){
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }
    public void stop(){
        clip.stop();
    }
       
}