
package stickfighter;

/**
 * c'est globalement un rectangle qui sert à détecter les collisions
 * a faire : position relative au personnage, detection de collision avec un
 * autre hitbox,
 * 
 * @author sami
 */
class Hitbox { // classe qui permet de définir une hitbox

    private static final int PANEL_WIDTH = 100; 
    private static final int PANEL_HEIGHT = 400;

    private int positionX; 
    private int positionY;
    private int largeur;
    private int hauteur;
    private int range = 50;

    public Hitbox(int x, int y, int largeur, int hauteur) { // constructeur de la classe
        positionX = x; // définit la position de la hitbox
        positionY = y; // définit la position de la hitbox
        this.largeur = largeur; // définit la largeur de la hitbox
        this.hauteur = hauteur; // définit la hauteur de la hitbox
    }

    public int getPositionX() {
        return positionX; // retourne la position de la hitbox
    }

    public void setPositionX(int positionX) {
        this.positionX = positionX; // définit la position de la hitbox
    }

    public void mvtX(int pxDeplacement) {
        this.positionX += pxDeplacement; // déplace la hitbox sur l'axe des x 
    }

    public void mvtY(int pxDeplacement) {
        this.positionY += pxDeplacement; // déplace la hitbox sur l'axe des y
    }

    public int getPositionY() {
        return positionY; // retourne la position de la hitbox
    }

    public void update(int x, int y, int largeur, int hauteur) { // méthode qui permet de mettre à jour la hitbox
        this.positionX = x; 
        this.positionY = y;
        this.largeur = largeur;
        this.hauteur = hauteur;
    }

    public void setPositionY(int positionY) {
        this.positionY = positionY; // définit la position de la hitbox
    }

    public boolean intersects(Hitbox hb) {  //retourne vrai si la hitbox est en collision avec la hitbox hb
                                          
        return (this.positionX < hb.positionX + hb.largeur &&
                this.positionX + this.largeur > hb.positionX &&
                this.positionY < hb.positionY + hb.hauteur &&
                this.positionY + this.hauteur > hb.positionY)
                || (this.positionX < hb.positionX + PANEL_WIDTH &&
                        this.positionX > hb.positionX &&
                        this.positionY < hb.positionY &&
                        this.positionY + PANEL_HEIGHT > hb.positionY);
    }

    public boolean enRange(Hitbox hb) {
        //retourne vrai si la hitbox est a portée de la hitbox hb ;
        return (this.positionX < hb.positionX + hb.largeur + range &&
                this.positionX + this.largeur > hb.positionX - range &&
                this.positionY < hb.positionY + hb.hauteur &&
                this.positionY + this.hauteur > hb.positionY);
    }

    public boolean toucheProjectile(Hitbox hb) {
        //retourne vrai si la hitbox est a portée de la hitbox hb ; // different pour les personnages et les projectiles (ca marche pas avec la facon dont la collision est faite)
        return (this.positionX < hb.positionX + hb.largeur &&
                this.positionX + this.largeur > hb.positionX &&
                this.positionY < hb.positionY + hb.hauteur &&
                this.positionY + this.hauteur > hb.positionY);
    }

    public int getLargeur() {
        return largeur;
    }

    public void setLargeur(int largeur) {
        this.largeur = largeur;
    }

    public int getHauteur() {
        return hauteur;
    }

    public void setHauteur(int hauteur) {
        this.hauteur = hauteur;
    }





}


