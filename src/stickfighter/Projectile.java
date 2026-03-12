package stickfighter;


import javax.swing.JComponent;
import java.awt.Image;
import java.awt.Graphics;


public class Projectile extends JComponent {

    private int x;
    private int y;
    private int width;
    private int height;
    private int speed;
    private int direction;
    private int degats;
    private String nom;
    private Personnage personnage;
    private Image imgProjectile;
    private Hitbox hitbox;

    public Projectile(int x, int y, int width, int height, int speed, int direction, int degats, String nom, Personnage personnage) {
        
        this.x = x;
        this.y = y;
        this.width = width*2;
        this.height = height*2;
        this.speed = speed;
        this.direction = direction; // 1 = droite, -1 = gauche
        this.degats = degats; // degats infligés par le projectile
        this.nom = nom; // nom du projectile
        this.personnage = personnage; // personnage qui lance le projectile
        this.getGifProjectile("gifProjectile"); // récupère l'image du projectile
        this.hitbox = new Hitbox(x, y, width/2, height); // hitbox du projectile

    }

    public String getNom() {
        return this.nom;
    }

    public boolean toucheAdversaire(Personnage adversaire) { // méthode qui permet de savoir si le projectile touche l'adversaire
        if (this.hitbox.toucheProjectile(adversaire.getHitbox())) { // si le projectile touche l'adversaire
            adversaire.prendDegats(this.degats);
            adversaire.knokback = true;
            System.out.println("touche");
            
            return true;
        }
        return false;
    }
 
    public void avancerProjectile() { // méthode qui permet de faire avancer le projectile
        this.x += this.speed * this.direction; // fait avancer le projectile
        hitbox.update(x, y, width/2 ,height); // met à jour la hitbox du projectile
        if (this.x < 0 || this.x > FrameJeu.LARGEUR - this.width || this.toucheAdversaire(this.personnage.getAdversaire())) {
            this.personnage.removeProjectile(this); // supprime le projectile
            getGifProjectile("gifProjectileTouche"); // récupère l'image du projectile
            this.setVisible(false); // rend le projectile invisible
        }
        
    }


    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        //g.setColor(java.awt.Color.RED);
        //g.fillRect((int) x, (int) y, width, height); // ca dessine la hitbox
        g.drawImage(this.imgProjectile, (int) x, (int) y, this.direction * this.width,this.direction * this.height, this); // ca dessine le projectile
 
    }

    public void getGifProjectile(String nomFichier) {
        this.imgProjectile = this.personnage.getImgProjectile(nomFichier); // récupère l'image du projectile
    }

}
