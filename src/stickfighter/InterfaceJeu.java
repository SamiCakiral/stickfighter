
package stickfighter;

/**
 *
 * @author sami
 */

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.lang.ModuleLayer.Controller;


import javax.swing.JLayeredPane;
import javax.swing.JPanel;

public class InterfaceJeu extends javax.swing.JFrame {
    // creation d'une méthode pour afficher une JFrame avec une frameJeu en fond
    public static Joueur J1,J2;
    public static FrameJeu frameJeu;
    public static boolean jeuFini;
    

    public InterfaceJeu() { // constructeur de la JFrame
        
            initComponents(); // initialisation des composants de la JFrame
      
        frameJeu = new FrameJeu(); // création de la frameJeu
        this.setContentPane(frameJeu); // ajout de la frameJeu à la JFrame
        this.pack(); // mise à jour de la JFrame
        this.setVisible(true); // rend la JFrame visible
        this.setDefaultCloseOperation(EXIT_ON_CLOSE); // ferme le programme quand on ferme la JFrame
        frameJeu.init(); // initialisation de la frameJeu
    }
    

    private void initComponents() { // initialisation des composants de la JFrame
        setLayout(new BorderLayout()); // layout de la JFrame
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE); // ferme le programme quand on ferme la JFrame
        setTitle("StickFighter"); // titre de la JFrame
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR)); // curseur de la JFrame
        setPreferredSize(new java.awt.Dimension(1300, 720)); // taille de la JFrame
        setResizable(false); // rend la JFrame non redimensionnable
        setSize(new java.awt.Dimension(800, 600)); // taille de la JFrame
        getContentPane().setLayout(null); // layout du contenu de la JFrame
        pack(); // mise à jour de la JFrame
        FrameJeu frameJeu = new FrameJeu(); // création de la frameJeu
        
        this.setContentPane(frameJeu); // ajout de la frameJeu à la JFrame
        this.pack(); // mise à jour de la JFrame
        this.setVisible(true); // rend la JFrame visible

        this.setDefaultCloseOperation(EXIT_ON_CLOSE); // ferme le programme quand on ferme la JFrame

    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) { // méthode main
        Manette manetteJ1 = new Manette(); // création des manettes
        Manette manetteJ2 = new Manette(); // création des manettes (pas encore implémenté)
        J1 = new Joueur("joueur1"); // création des joueurs
        J2 = new Joueur("joueur2");
        LancerMenu();
        Thread threadJeu = new Thread(new Runnable() { // création d'un thread pour mettre à jour le jeu à chaque 50ms
            @Override
            public void run() {
                while (true) {
                    try {
                        Thread.sleep(50);
                    } catch (InterruptedException ex) { // gestion des erreurs
                        ex.printStackTrace();
                    }
                    // mettre a jour le jeu 
                    Personnage.update(); // mise à jour des personnages

                }
            }
            
        });
        threadJeu.start(); // lancement du thread

    }
    
    public static void LancerMenu() { // méthode pour lancer le menu
        
        Menu menu = new Menu(); // création du menu 
        menu.setVisible(true); // rend le menu visible
    }

    public static void LancerJeu() {
        jeuFini = false;
        java.awt.EventQueue.invokeLater(new Runnable() { // lancement du jeu 
            public void run() {
                new InterfaceJeu().setVisible(true); // rend la JFrame visible
            }
        });

         
    }

}

class BackgroundPane extends JPanel { // classe qui sert a afficher une image en fond (pour les btns du menu)

    private Image img;

    @Override
    public Dimension getPreferredSize() { // méthode qui permet de définir la taille de l'image
        Image img = getBackgroundImage(); // récupère l'image
        
        Dimension size = super.getPreferredSize(); // récupère la taille de la JFrame 
        if (img != null) { // si l'image n'est pas null
            size.width = Math.max(size.width, img.getWidth(null)); // définit la taille de l'image en fonction de la taille de la JFrame
            size.height = Math.max(size.height, img.getHeight(null)); // définit la taille de l'image en fonction de la taille de la JFrame
        }

        return size;
    }

    public Image getBackgroundImage() { // méthode qui permet de récupérer l'image 
        return img;
    }

    public void setBackgroundImage(BufferedImage value) { // méthode qui permet de définir l'image
        if (img != value) { // si l'image n'est pas null 
            Image old = img; // récupère l'ancienne image
            img = value; // définit la nouvelle image
            firePropertyChange("background", old, img); // met à jour l'image
            revalidate(); // met à jour la JFrame
            repaint(); // met à jour la JFrame
        }
    }

    @Override
    protected void paintComponent(Graphics g) { // méthode qui permet d'afficher l'image
        super.paintComponent(g); // affiche la JFrame
        Image bg = getBackgroundImage(); // récupère l'image
        
        
        if (bg != null) {
            int x = (getWidth() - bg.getWidth(null)) / 2; // définit la position de l'image
            int y = (getHeight() - bg.getHeight(null)) / 2; // définit la position de l'image
            g.drawImage(bg, x, y, this); // affiche l'image
        }
    }

}
