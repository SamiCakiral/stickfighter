package stickfighter;



import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.Insets;


import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.IOException;
import java.net.URL;
/**
 *
 * @author sami
 */


public class Menu extends javax.swing.JFrame implements KeyListener {
    
    public static Clip musiqueJeuClip;
    public AudioInputStream musiqueJeu;   
    public static int volumeSon = 50; // volume sonore par défaut

    private JPanel introPanel() { // méthode pour afficher le menu
        JPanel panel = new JPanel(); // création d'un panel 
        BoxLayout layoutMgr = new BoxLayout(panel, BoxLayout.PAGE_AXIS); // création d'un layout pour le panel
        panel.setLayout(layoutMgr); // ajout du layout au panel

        ClassLoader cldr = this.getClass().getClassLoader(); // on récupère le classLoader pour accéder aux ressources du projet (ici le gif) pour pouvoir l'afficher
        // le classLoader est un objet qui permet de charger des classes et des ressources
        java.net.URL imageURL = cldr.getResource("stickfighter/ressources/menu/startMenu.gif"); 
        // on colle le joli gif d'intro pour le menu
        ImageIcon imageIcon = new ImageIcon(imageURL); // on crée une imageIcon avec le gif
        JLabel iconLabel = new JLabel();
        iconLabel.setIcon(imageIcon);
        // on crée un label et on met le gif dedans pour pouvoir l'afficher (methode un peu chelou mais c'est comme ça qu'on fait)
        imageIcon.setImageObserver(iconLabel); // on ajoute l'image au label

        panel.add(iconLabel); // on ajoute le label au panel

        return panel;
    }

    /**
     *  création d'une méthode pour afficher une JFrame avec une frameJeu en fond
     */
    public Menu() {
        this.setLocationRelativeTo(null);
        this.setTitle("StickFighter");
        this.setSize(478 * 2, 281 * 2);
        this.add(introPanel());
        addKeyListener(this);

    }

    /**
     * 
     * @throws IOException
     * @throws UnsupportedAudioFileException
     * @throws LineUnavailableException
     */
    

     // aspect chiant et joli de la fenêtre de choix du personnage (c'est long a expliquer)
    private void initComponents() throws UnsupportedAudioFileException, IOException, LineUnavailableException  {

        URL file = new URL("file:src/stickfighter/ressources/son/menu.wav"); // on récupère le fichier son pour la musique du menu
        musiqueJeu = AudioSystem.getAudioInputStream(file);
        musiqueJeuClip = AudioSystem.getClip();
        musiqueJeuClip.open(musiqueJeu); // on ouvre le fichier son
        GridBagConstraints gbc = new GridBagConstraints(); // on crée un objet de type GridBagLayout pour pouvoir placer les éléments de la fenêtre d'une facon jolie
        gbc.gridx = 0;
        gbc.gridy = 0; // on place le curseur au début de la fenêtre
        gbc.weightx = 1; // on dit que l'élément prend toute la place disponible
        gbc.weighty = 0.4; // on dit que l'élément prend toute la place disponible
        gbc.anchor = GridBagConstraints.CENTER; // on dit que l'élément est centré
        gbc.gridwidth = GridBagConstraints.REMAINDER; // on dit que l'élément prend toute la place disponible

        JPanel jPanel1 = new javax.swing.JPanel(); // on crée un panel pour pouvoir y mettre les éléments
        JLabel titreJeu = new javax.swing.JLabel(); // on crée un label pour pouvoir y mettre le titre du jeu
        JButton btnChoixPerso = new javax.swing.JButton(); // on crée un bouton pour pouvoir y mettre le choix du personnage
        JButton btnOption = new javax.swing.JButton(); // on crée un bouton pour pouvoir y mettre les options
        JButton btnFermerLeJeu = new javax.swing.JButton(); // on crée un bouton pour pouvoir y mettre le bouton pour fermer le jeu
        this.setLocationRelativeTo(null); // on centre la fenêtre

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE); // on dit que l'on ferme le jeu quand on ferme la fenêtre

        titreJeu.setFont(new java.awt.Font("Tahoma", 0, 36)); // on met une police pour le titre
        titreJeu.setText("StickFighter"); // on met le titre du jeu

        Dimension dimBtn = new java.awt.Dimension(200, 60); // on crée une dimension pour les boutons
        btnChoixPerso.setText("Choix Personnage"); // on met le texte du bouton
        btnChoixPerso.setPreferredSize(dimBtn); // on met la dimension du bouton
        btnChoixPerso.addActionListener(new java.awt.event.ActionListener() { // on ajoute un listener pour savoir quand on clique sur le bouton
            public void actionPerformed(java.awt.event.ActionEvent evt) { // quand on clique sur le bouton
                musiqueJeuClip.setFramePosition(0); // on remet le son au début 
                musiqueJeuClip.start(); // On lance le son
                LancerSelectionPerso(); // on lance la fenêtre de choix du personnage
                dispose(); // on ferme la fenêtre
            }
        });

        btnOption.setText("Options"); // on met le texte du bouton
        btnOption.setPreferredSize(dimBtn); // on met la dimension du bouton
        btnOption.addActionListener(new java.awt.event.ActionListener() { // on ajoute un listener pour savoir quand on clique sur le bouton
            public void actionPerformed(java.awt.event.ActionEvent evt) { // quand on clique sur le bouton
                openOption(); // on lance la fenêtre des options pour regler le volume (que ca pr l'instant)
                
            }
        });
        
        btnFermerLeJeu.setText("Quitter"); // on met le texte du bouton
        btnFermerLeJeu.setPreferredSize(dimBtn); // on met la dimension du bouton
        btnFermerLeJeu.addActionListener(new java.awt.event.ActionListener() { // on ajoute un listener pour savoir quand on clique sur le bouton
            public void actionPerformed(java.awt.event.ActionEvent evt) { // quand on clique sur le bouton
                System.exit(0); // on ferme le jeu
            }
        });

        jPanel1.setLayout(new java.awt.GridBagLayout()); // on dit que le panel utilise un GridBagLayout
        jPanel1.add(titreJeu, gbc); // on ajoute le titre au panel
        gbc.gridy++;
        gbc.insets = new Insets(12, 0, 0, 0); // on dit que l'élément est décalé de 12 pixels vers le bas
        jPanel1.add(btnChoixPerso, gbc); // on ajoute le bouton au panel
        gbc.gridy++;
        jPanel1.add(btnOption, gbc); // on ajoute le bouton au panel
        gbc.gridy++;
        jPanel1.add(btnFermerLeJeu, gbc); // on ajoute le bouton au panel 

        pack(); // on dit que la fenêtre prend la taille du panel
        
        this.setContentPane(jPanel1); // on dit que le panel est le contentPane de la fenêtre
        this.setSize(300, 500); // on dit que la fenêtre fait 300 pixels de large et 500 pixels de haut
        this.setResizable(false); // on dit que la fenêtre n'est pas redimensionnable
        this.setVisible(true); // on dit que la fenêtre est visible
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }
    public static void LancerSelectionPerso() {
        FrameChoixPersonnage choixPerso = new FrameChoixPersonnage(); // on crée une nouvelle fenêtre de choix du personnage
        choixPerso.setVisible(true); // on dit que la fenêtre est visible
         
    }

    public static void updateVolume( javax.swing.JSlider source) {
        FloatControl gainControl = (FloatControl) musiqueJeuClip.getControl(FloatControl.Type.MASTER_GAIN); 
        // On calcule le volume entre 0% et 100%.
        
        float volume = (float) Math.log10((double) (source.getValue()) / 100.0) * 20.0f; 
        gainControl.setValue(volume);  // On applique le volume au son.
        musiqueJeuClip.start(); // On lance le son
        volumeSon = source.getValue(); // on met a jour le volume
    }
    @Override
    public void keyPressed(KeyEvent e) { //fast launch sans son et sans choix de personnage (pour les tests)
        // si on appuie sur la touche entrée ou esc on lance le jeu avec le personnage ken immediatement dans la vallée de la fin
        if (e.getKeyCode() == KeyEvent.VK_ENTER || e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            
            InterfaceJeu.J1.setNomPerso("ken"); 
            InterfaceJeu.J2.setNomPerso("ken");
            FrameJeu.setBackground("background2.jpg");
            InterfaceJeu.LancerJeu();
            dispose(); 
        }
        try {
            initComponents();
        } catch (Exception ex) {

        }

    }

    @Override
    public void keyReleased(KeyEvent e) {
        

    }

    
    public static void openOption(){ // on ouvre la fenêtre des options
        JDialog dialog = new JDialog(); // on crée une nouvelle fenêtre de type JDialog
                JPanel panelOption = new JPanel(); // on crée un nouveau panel ddns 
               
                JSlider barreVolume = new JSlider(0, 100, volumeSon); // on crée une barre de volume
                JLabel labelVolume = new JLabel("Volume de la musique"); // on crée un label pour la barre de volume
                
                barreVolume.addChangeListener(new javax.swing.event.ChangeListener() { // on ajoute un listener pour savoir quand on bouge la barre de volume
                    public void stateChanged(javax.swing.event.ChangeEvent evt) { // quand on bouge la barre de volume
                        JSlider source = (JSlider) evt.getSource(); // on récupère la source de l'event
                        if (!source.getValueIsAdjusting()) { // si la valeur de la barre de volume n'est pas en train d'être ajustée
                            updateVolume(source); // on met a jour le volume
                        }
                    }
                });
               

                JButton btnRetourJeu = new JButton("Retour au jeu"); // on crée un bouton pour revenir au jeu
                btnRetourJeu.addActionListener(new java.awt.event.ActionListener() { // on ajoute un listener pour savoir quand on clique sur le bouton
                    public void actionPerformed(java.awt.event.ActionEvent evt) { // quand on clique sur le bouton
                        dialog.setModal(false); // on dit que la fenêtre des options n'est pas modale (donc on peut cliquer sur la fenêtre du jeu)
                        dialog.dispose(); // on ferme la fenêtre des options
                    }
                });
 
                BoxLayout layoutMgr = new BoxLayout(panelOption, BoxLayout.PAGE_AXIS); // on crée un layout manager pour le panel
                panelOption.setLayout(layoutMgr); // on dit que le layout manager du panel est le layout manager qu'on vient de créer
                
                
                
                GridBagConstraints gbc2 = new GridBagConstraints(); // on crée un nouveau contrainte de grille
                gbc2.gridx = 0;
                gbc2.gridy = 0;
                gbc2.weightx = 1;
                gbc2.weighty = 0;
                gbc2.anchor = GridBagConstraints.CENTER; // on dit que les composants sont centrés
                gbc2.gridwidth = GridBagConstraints.REMAINDER; // on dit que les composants prennent toute la largeur de la grille

                panelOption.add(labelVolume); // on ajoute le label du volume
                gbc2.gridy ++ ;
                panelOption.add(barreVolume,gbc2); // on ajoute la barre de volume
                gbc2.gridy ++ ;
                panelOption.add(btnRetourJeu,gbc2); // on ajoute le bouton de retour au jeu
                gbc2.gridy ++ ;

                dialog.setContentPane(panelOption); // On donne le panel au dialog 
                dialog.setVisible(true); // On la rend visible
                dialog.setResizable(false); // On interdit la redimensionnement de la fenêtre
                
                dialog.setModal(true);// On bloque les autres fenêtres
                dialog.setTitle("options"); // On donne un titre à notre fenêtre
                dialog.setSize(300, 400); // On donne une taille à notre fenêtre
               
                
                dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE); // On dit à l'application de se fermer lors du clic sur la croix
                
               
    }
}


