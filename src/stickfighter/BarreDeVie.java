package stickfighter;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

/**
 * 
 * 
 * @author sami
 */

public class BarreDeVie extends Canvas {

    
    //design une barre de vie pour chaque personnage qui s'affiche en haut de l'écran la barre de vie est composée de 2 rectangles, un rectangle rouge qui représente la vie restante et un rectangle noir qui représente la vie perdue
    private static final int PANEL_WIDTH = 300;
    private static final int PANEL_HEIGHT = 25;

    private int vie;
    private int vieRestante;

    
    public BarreDeVie() {
        super();

        vie = 300;
        vieRestante = 300;
        this.setSize(PANEL_WIDTH, PANEL_HEIGHT);
        this.setVisible(true);
        this.setBackground(Color.BLACK);
        
    }

    
    public void update( int vieRestante) {
        this.vieRestante = vieRestante;
        this.repaint();
    }
    
    @Override
    public void paint(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.red);
        g2d.fillRect(0, 0, vieRestante, PANEL_HEIGHT);
        g2d.setColor(Color.black);
        g2d.fillRect(vieRestante, 0, vie-vieRestante, PANEL_HEIGHT);

    }
    


}
