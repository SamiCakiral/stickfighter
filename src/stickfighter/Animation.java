package stickfighter;

import java.awt.Graphics;
import java.awt.image.ImageObserver;
import java.awt.image.ImageProducer;
import java.util.List;
// import movie : 


import javax.swing.ImageIcon;

class Animation extends java.awt.Image {

    double tAnim,tdebut,tfin; // temps de l'animation, temps de début, temps de fin
    java.awt.Image gif; // image de l'animation
    Personnage p; // personnage associé à l'animation
    String path2gif; // chemin vers le dossier contenant les gifs de l'animation 

    public Animation(Personnage p) {
        super();
        
        path2gif = "src/stickfighter/ressources/" + p.nomPerso + "/animation/gif"; // chemin vers le dossier contenant les gifs de l'animation

        updateGif("Immobile"); // initialisation de l'animation
    }
    
    public boolean estFini() { // vérifie si l'animation est finie
        if (tdebut == -1 || tfin == -1) { // si c'est une action continue (ex: marcher)
            return true;
        }
        return (tAnim - tdebut > tfin);
    }

    public void updateGif(String nom,double tdebut, double tfin ) { // met à jour l'animation

        this.tdebut = tdebut; 
        this.tfin = tfin; 
        
        String path = path2gif+ nom + ".gif"; // chemin vers le gif

        this.gif = new ImageIcon(path).getImage(); // récupère le gif
    }

    public void updateGif(String nom) { // surcharge de la méthode updateGif
        updateGif(nom, -1, -1); // cas d'utilisation: action continue (ex: marcher)
    }

    public void updateTime() { // met à jour le temps de l'animation
        this.tAnim = System.currentTimeMillis() ; 
    }

    @Override
    public int getWidth(ImageObserver observer) {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public int getHeight(ImageObserver observer) {
        // TODO Auto-generated method stub
        return 0;
    }

    @Override
    public ImageProducer getSource() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Graphics getGraphics() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Object getProperty(String name, ImageObserver observer) {
        // TODO Auto-generated method stub
        return null;
    }

}
