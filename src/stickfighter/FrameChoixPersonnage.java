package stickfighter;

import java.awt.Cursor;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.Image;
import java.io.File;
import java.util.ArrayList;

public class FrameChoixPersonnage extends JFrame {

    private boolean choixP1, choixP2, choixCarte;
    private JButton boutonRetour, boutonValider;
    private ArrayList<JButton> btnsPerso = new ArrayList<JButton>();
    private ArrayList<JButton> btnsCarte = new ArrayList<JButton>();

    public FrameChoixPersonnage() {
        initComponents();
    }

    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("StickFighter");
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setPreferredSize(new java.awt.Dimension(1300, 720));
        setResizable(false);

        setSize(new java.awt.Dimension(800, 600));
        getContentPane().setLayout(null);
        pack();
        initPersonnage();
        BackgroundPane bgPane = new BackgroundPane();
        bgPane.setLayout(new java.awt.GridBagLayout());
        this.add(bgPane);

        boutonValider = new JButton("Valider");
        boutonValider.setBounds(300, 600, 100, 50);
        boutonValider.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boutonValider.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                InterfaceJeu.LancerJeu();
            }
        });
        boutonValider.setEnabled(false);

        boutonRetour = new JButton();
        boutonRetour.setBounds(100, 500, 150, 100);
        if (choixP1) {
            boutonRetour.setText("Retour");
        } else {
            boutonRetour.setText("Retour au Menu");
        }
        boutonRetour.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boutonRetour.setBorderPainted(false);
        boutonRetour.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {

                if (choixP1 && !choixP2 && !choixCarte) {
                    choixP1 = false;
                    boutonRetour.setText("Retour au Menu");
                    InterfaceJeu.J1.setNomPerso("");
                } else if (choixP2) {
                    choixP2 = false;
                    boutonRetour.setText("Retour");
                    InterfaceJeu.J2.setNomPerso("");
                    virerBtnBg();
                    initPersonnage();
                } else if (choixCarte) {
                    choixCarte = false;
                    boutonRetour.setText("Retour");
                    InterfaceJeu.J1.setNomPerso("");
                    boutonValider.setEnabled(false);
                    virerBtnBg();
                    initPersonnage();
                    
                } else {
                    // ferme cette fenetre
                    FrameChoixPersonnage.this.dispose();

                    InterfaceJeu.LancerMenu();
                }
            }
        });
        getContentPane().add(boutonRetour);
        getContentPane().add(boutonValider);

    }

    private void initBgSelection() {
        String path = "src/stickfighter/ressources/fond/";
        try {
            int nbImagesDansDossier = new File(path).list().length; // on compte le nombre d'images dans le dossier
            for (int i = 1; i <= nbImagesDansDossier; i++) { // on parcourt le dossier
                String nomFichier = "background" + i + ".png"; // on met le nom du fichier dans une variable


                ImageIcon icon = new ImageIcon(path + nomFichier);
                Icon imageIcone = new ImageIcon(icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH));
                // creer un bouton comme pour les personnages pour les backgrounds
                JButton boutonBackground = new JButton(imageIcone);
                boutonBackground.setBounds(100 + i * 200, 100, 150, 100);
                boutonBackground.setCursor(new Cursor(Cursor.HAND_CURSOR));
                boutonBackground.setBorderPainted(false);
                boutonBackground.addActionListener(new java.awt.event.ActionListener() {
                    public void actionPerformed(java.awt.event.ActionEvent evt) {
                        // on recupere le nom du background
                        FrameJeu.setBackground(nomFichier);

                        choixCarte = true;
                        boutonRetour.setText("Retour");
                        boutonValider.setEnabled(true);

                    }
                });
                getContentPane().add(boutonBackground);
                btnsCarte.add(boutonBackground);
            }

        } catch (Exception e) {
            e.printStackTrace(); // si jamais il y a une erreur, on affiche l'erreur
        }
        this.revalidate();
        this.repaint();

    }

    public void initPersonnage() {
        String[] nomPerso = { "ryu", "ken","louffi","stickman" }; // on peut ajouter les perso qu'on veux ici

        for (int i = 0; i < nomPerso.length; i++) {
            String nom = nomPerso[i];
            JButton bouton = new JButton();
            bouton.setBounds(150 + (i * 200), 300, 200, 200);

            ImageIcon icon = new ImageIcon("src/stickfighter/ressources/" + nom + "/imgMenu/" + nom + ".png");
            Icon imageIcon = new ImageIcon(icon.getImage().getScaledInstance(200, 200, Image.SCALE_SMOOTH));
            bouton.setIcon(imageIcon);
            bouton.setCursor(new Cursor(Cursor.HAND_CURSOR));
            bouton.setBorderPainted(false);
            bouton.setContentAreaFilled(false);
            bouton.setFocusPainted(false);
            bouton.setOpaque(false);
            bouton.addActionListener(new java.awt.event.ActionListener() {
                public void actionPerformed(java.awt.event.ActionEvent evt) {

                    if (!choixP1) {
                        choixP1 = true;
                        InterfaceJeu.J1.setNomPerso(nom);
                        boutonRetour.setText("Retour");
                    } else if (choixP1 && !choixP2) {
                        choixP2 = true;
                        InterfaceJeu.J2.setNomPerso(nom);
                        boutonRetour.setText("Retour");
                        virerBtnPerso();
                        initBgSelection();

                    }

                    
                }
            });

            getContentPane().add(bouton);
            btnsPerso.add(bouton);

        }
        this.revalidate();
        this.repaint();

    }

    private void virerBtnPerso() {
        for (JButton btn : btnsPerso) {
            this.remove(btn);
        }
        this.revalidate();
        this.repaint();
    }

    private void virerBtnBg() {
        for (JButton btn : btnsCarte) {
            this.remove(btn);
        }
        this.revalidate();
        this.repaint();
    }
}

/*
 * btn option
 * btn retour
 * btn valider
 * 
 * lock les btn pr choix map
 */