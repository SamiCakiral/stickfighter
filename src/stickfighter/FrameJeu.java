package stickfighter;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.awt.Image;
import java.text.DateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRootPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;

import java.awt.event.KeyEvent;
import javax.swing.JLayeredPane;

/**
 * La zone de jeu (background, vie, temps,etc etc)
 * 
 * @author sami
 */

/*
 * On crée une classe qui hérite de JLayeredPane
 * Elle va contenir le background, les personnages, les barres de vie, le temps,
 * etc
 * Et elle va gerer le menu pause et le menu fin de jeu
 */
public class FrameJeu extends JLayeredPane { // une jLayeredPane est un panel qui peut contenir plusieurs panels avec
                                             // des niveaux de profondeur
    private static int compt = 4; // compteur pour les couches de la JLayeredPane
    public static Personnage[] listePerso = new Personnage[2]; // liste des personnages
    final static int SOL = 300; // hauteur du sol
    final static int LARGEUR = 1300; // largeur de la fenetre
    final static int HAUTEUR = 720; // hauteur de la fenetre
    static public Image arrierePlan; // image de fond
    PanelDuFond arrierePlanJeu; // panel qui contient l'image de fond

    public FrameJeu() { // constructeur
        super();

        arrierePlanJeu = new PanelDuFond(); // on crée le panel qui contient l'image de fond
        arrierePlanJeu.setLayout(new GridBagLayout()); // on lui donne un layout
        add(arrierePlanJeu); // on l'ajoute à la JLayeredPane

        this.setSize(1000, 1000); // on donne une taille à la JLayeredPane
        this.setVisible(true); // on la rend visible

        this.setOpaque(false); // on la rend transparente
        this.setFocusable(true); // on lui donne le focus
    }

    public void finDuJeu(String perso) {

        arrierePlanJeu.FinDuJeu(perso); // on appelle la fonction qui affiche le menu de fin de jeu

    }

    public static void setBackground(String nomImage) {
        try {
            BufferedImage bg = ImageIO.read(new File("src/stickfighter/ressources/fond/" + nomImage)); // on charge
                                                                                                       // l'image

            Image ap = (Image) bg.getScaledInstance(1300, 720, Image.SCALE_SMOOTH); // ca redimensionne l'image pour
                                                                                    // qu'elle rentre dans le panel
            arrierePlan = ap; // on met l'image dans le panel
        } catch (IOException ex) { // si l'image n'est pas trouvée
            ex.printStackTrace(); // on affiche l'erreur
            System.out.println("Image not found"); // si l'image n'est pas trouvée
        }
    }

    void init() { // fonction qui initialise le jeu
        Joueur J1 = InterfaceJeu.J1; // on récupère les joueurs
        Joueur J2 = InterfaceJeu.J2; // on récupère les joueurs
        Personnage P2 = new Personnage(J2.getNomPerso(), J2); // on crée les personnages
        Personnage P1 = new Personnage(J1.getNomPerso(), J1); // on crée les personnages

        initPerso(P2); // on initialise les personnages
        initPerso(P1); // on initialise les personnages
        listePerso[0] = P1; // on les ajoute à la liste des personnages
        listePerso[1] = P2;
        initBarreDeVie(P1, P2); // on initialise les barres de vie

    }

    private void initBarreDeVie(Personnage P1, Personnage P2) {
        BarreDeVie barreDeVie = new BarreDeVie(); // on crée les barres de vie
        P1.setBarreDeVie(barreDeVie); // on les ajoute aux personnages
        barreDeVie.setLocation(0, 0); // on les place
        this.add(barreDeVie, 1); // on les ajoute à la JLayeredPane
        BarreDeVie barreDeVie2 = new BarreDeVie(); // on crée les barres de vie
        P2.setBarreDeVie(barreDeVie2); // on les ajoute aux personnages
        this.add(barreDeVie2, 1); // on les ajoute à la JLayeredPane
        barreDeVie2.setLocation(LARGEUR - 300, 0); // on les place
    }

    private void initPerso(Personnage perso) {
        compt++;

        this.add(perso, compt); // on ajoute le perso à la JLayeredPane
        perso.setBounds(0, 0, LARGEUR, HAUTEUR); // on lui donne une taille
        perso.setBackground(null); // on le rend transparent
        this.setOpaque(false); // on le rend transparent
        // set la taille du perso en fonction de la taille de la fenetre
        perso.setPreferredSize(new java.awt.Dimension(LARGEUR, HAUTEUR)); // on lui donne une taille
        perso.setVisible(true); // on le rend visible

    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g); // on appelle la fonction paintComponent de la classe mère
        g.drawImage(arrierePlan, 0, 0, null); // on dessine l'image de fond

    }

    public class PanelDuFond extends JComponent implements ActionListener { // classe interne pour le menu pause (pas
                                                                            // encore utilisé) faut bien fusionner le
                                                                            // tout pour que ça marche

        private BufferedImage background; // image de fond
        private BlurredGlassPane blurredGlassPane; // panel qui contient le menu pause
        public static boolean menuPauseAffichee = false; // booléen qui dit si le menu pause est affiché ou non
        private MenuPause menuPause; // menu pause
        private FrameFinJeu frameFDJ; // frame de fin de jeu

        public PanelDuFond() {

            try { // on charge l'image de fond

                background = ImageIO.read(new File("src/stickfighter/ressources/fond/background2.png")); // on charge
                                                                                                         // l'image
            } catch (IOException ex) { // si l'image n'est pas trouvée
                ex.printStackTrace();
            }
            initTouches(); // on initialise les touches
            blurredGlassPane = new BlurredGlassPane(); // on crée un nouveau panel pour le menu pause
            blurredGlassPane.setLayout(new GridBagLayout()); // on lui donne un layout
            menuPause = new MenuPause(); // on crée le menu pause

            blurredGlassPane.add(menuPause); // on l'ajoute a "l'image" floutée du jeu
            setLayout(new GridBagLayout()); // on lui donne un layout

        }

        public void FinDuJeu(String perso) {
            System.out.println("Fin du jeu"); // on affiche un message dans la console
            /*
             * BlurredGlassPane blurredGlassPaneFdj = new BlurredGlassPane(); // on crée un
             * nouveau panel pour le menu pause
             * blurredGlassPaneFdj.setLayout(new GridBagLayout()); // on lui donne un layout
             */
            this.frameFDJ = new FrameFinJeu(perso); // on crée la panel qui affiche : Player 1 wins
            blurredGlassPane.add(this.frameFDJ); // on l'ajoute a "l'image" floutée du jeu

            Window win = SwingUtilities.getWindowAncestor(PanelDuFond.this); // capture d'écran du jeu en quelque sorte
            JFrame frame = (JFrame) win; // on récupère la fenetre
            frame.setGlassPane(blurredGlassPane); // on ajoute le panel flouté à la fenetre

            menuPause.setVisible(false); // on rend le menu pause invisible
            blurredGlassPane.setVisible(true); // on rend le panel flouté visible

        }

        public void pauseActivee() {

            if (!menuPauseAffichee) {
                Window win = SwingUtilities.getWindowAncestor(PanelDuFond.this); // capture d'écran du jeu en quelque
                                                                                 // sorte
                if (win instanceof JFrame) {
                    JFrame frame = (JFrame) win; // on récupère la fenetre
                    frame.setGlassPane(blurredGlassPane); // on ajoute le panel flouté à la fenetre
                    blurredGlassPane.setVisible(true); // on rend le panel flouté visible
                }
                menuPauseAffichee = true; // on dit que le menu pause est affiché
            } else {
                Window win = SwingUtilities.getWindowAncestor(PanelDuFond.this);
                if (win instanceof JFrame) {
                    JFrame frame = (JFrame) win; // on récupère la fenetre
                    frame.setGlassPane(blurredGlassPane); // on ajoute le panel flouté à la fenetre
                    blurredGlassPane.setVisible(false); // on rend le panel flouté invisible
                }
                menuPauseAffichee = false; // on dit que le menu pause n'est pas affiché
            }
        }

        @Override
        public Dimension getPreferredSize() {
            return background == null ? new Dimension(200, 200) // on donne une taille au panel
                    : new Dimension(background.getWidth(), background.getHeight()); // on donne une taille au panel
        }

        @Override
        protected void paintComponent(Graphics g) { // on dessine l'image de fond
            super.paintComponent(g); // on appelle la fonction paintComponent de la classe mère
            if (background != null) { // si l'image de fond est chargée
                Graphics2D g2d = (Graphics2D) g.create(); // on crée un nouveau Graphics2D
                int x = (getWidth() - background.getWidth()) / 2; // on centre l'image de fond
                int y = (getHeight() - background.getHeight()) / 2; // on centre l'image de fond
                g2d.drawImage(background, x, y, this); // on dessine l'image de fond
                g2d.dispose(); // on libère la mémoire
            }
        }

        // affiche le menu pause si la touche echape ou entrée est appuyée
        private void initTouches() { // on initialise les touches

            InputMap im = getInputMap(JPanel.WHEN_IN_FOCUSED_WINDOW); // on récupère les touches
            ActionMap am = getActionMap(); // on récupère les actions
            // si touche echape appuyée

            im.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0, true), "pause"); // si touche echape appuyée
            im.put(KeyStroke.getKeyStroke(KeyEvent.VK_ENTER, 0, true), "pause"); // si touche entrée appuyée

            am.put("pause", new MoveAction("menuPause")); // on ajoute l'action "pause" au menu pause

        }

        public class MoveAction extends AbstractAction {

            public MoveAction(String coup) {

            }

            @Override
            public void actionPerformed(ActionEvent e) { // si touche echape ou entrée appuyée
                if (!InterfaceJeu.jeuFini) {
                    pauseActivee(); // on active le menu pause
                }

            }

        }

        @Override
        public void actionPerformed(ActionEvent e) { // pas besoin de cette fonction

        }

    }

    public static class MenuPause extends JPanel { // Menu pause qui s'affiche quand on appuie sur echape (si ca marche)

        protected static final int RADIUS = 20;
        protected static final int FRAME = 4;
        protected static final int INSET = RADIUS + FRAME;
        

        public MenuPause() {
            Dimension dimBtn = new java.awt.Dimension(200, 60); // on donne une taille aux boutons
            setBorder(new EmptyBorder(INSET, INSET, INSET, INSET)); // on donne une bordure au panel
            setOpaque(false); // on rend le panel transparent
            setLayout(new GridBagLayout()); // on donne un layout au panel
            GridBagConstraints gbc = new GridBagConstraints(); // on donne un layout au panel
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.weightx = 1;
            gbc.anchor = GridBagConstraints.CENTER; // on centre les éléments
            gbc.gridwidth = GridBagConstraints.REMAINDER; // on centre les éléments
            gbc.insets = new Insets(0, 0, 10, 0); // on donne des marges aux éléments
            JLabel titre = new JLabel(
                    "<html> <h1 style='text-align:center'; > <font size='5' color=White> Jeu En Pause </font> </h1></html>");
            // HAHAHAH oui c'est de l'html dans un JLabel, c'est pas beau ça ?
            // c'est plus simple pr faire pleins de truc de style en une ligne
            add(titre, gbc); // on ajoute le titre au panel
            gbc.gridy++; // on passe à la ligne suivante
            gbc.insets = new Insets(0, 0, 0, 0); // on donne des marges aux éléments
           
            gbc.gridy++; // on passe à la ligne suivante
            gbc.weighty = 1; // on donne un poids à la ligne
            gbc.anchor = GridBagConstraints.SOUTH; // on centre les éléments
            gbc.insets = new Insets(10, 0, 0, 0); // on donne des marges aux éléments

            JButton reprendre = new JButton("reprendre le jeu"); // bouton qui reprend le jeu
            reprendre.setPreferredSize(dimBtn); // on donne une taille au bouton
            reprendre.addActionListener(new ActionListener() { // on ajoute un listener au bouton
                @Override
                public void actionPerformed(ActionEvent e) {
                    Window win = SwingUtilities.getWindowAncestor(MenuPause.this);
                    if (win instanceof JFrame) {
                        JFrame frame = (JFrame) win;
                        frame.getGlassPane().setVisible(false);
                    }
                    PanelDuFond.menuPauseAffichee = false;
                }
            }); // on ajoute l'action au bouton
            add(reprendre, gbc); // on ajoute le bouton au panel
            JButton quitter = new JButton("quitter le jeu"); // bouton qui quitte le jeu
            quitter.setPreferredSize(dimBtn); // on donne une taille au bouton
            quitter.addActionListener(new ActionListener() { // on ajoute un listener au bouton
                @Override
                public void actionPerformed(ActionEvent e) { // on ajoute l'action au bouton
                    Window win = SwingUtilities.getWindowAncestor(MenuPause.this);
                    if (win instanceof JFrame) {
                        JFrame frame = (JFrame) win;
                        frame.getGlassPane().setVisible(false);
                        frame.dispose();
                    }
                    PanelDuFond.menuPauseAffichee = false; // on ferme le menu pause
                }
            });
            gbc.gridy++; // on passe à la ligne suivante
            add(quitter, gbc); // on ajoute le bouton au panel
            JButton options = new JButton("options"); // bouton qui ouvre les options
            options.setPreferredSize(dimBtn); // on donne une taille au bouton
            options.addActionListener(new ActionListener() { // on ajoute un listener au bouton
                @Override
                public void actionPerformed(ActionEvent e) {
                    Menu.openOption(); // on ouvre le menu option
                }
            });
            gbc.gridy++;
            add(options, gbc); // on ajoute le bouton au panel
            JButton listeCoup = new JButton("liste des coups"); // bouton qui ouvre la liste des coups
            listeCoup.setPreferredSize(dimBtn); // on donne une taille au bouton
            listeCoup.addActionListener(new ActionListener() { // on ajoute un listener au bouton
                @Override
                public void actionPerformed(ActionEvent e) {
                    // ouvre un jdialog contenant un tableau qui affiche la liste combo de chaque
                    // personnage :
                    JDialog dialog = new JDialog();
                    dialog.setTitle("Liste des coups");
                    dialog.setSize(1000, 900);
                    dialog.setLocationRelativeTo(null);

                    JPanel panel = new JPanel();
                    panel.setLayout(new GridBagLayout());
                    GridBagConstraints gbc = new GridBagConstraints();
                    gbc.fill = GridBagConstraints.HORIZONTAL; // on centre les éléments
                    // gbc.insets = new Insets(10, 10, 10, 10);
                    gbc.gridx = 0;
                    gbc.gridy = 0;
                    // creer un tableau :   
                    JLabel titre = new JLabel("Liste des coups");
                    // on le place au dessus au centre du tableau : 
                    titre.setHorizontalAlignment(JLabel.CENTER);
                    titre.setVerticalAlignment(JLabel.TOP);
                    titre.setFont(new Font("Arial", Font.BOLD, 30));
                    
                    panel.add(titre, gbc);
                    gbc.gridy++;
                    

                    String[] columnNames = { listePerso[0].getNomPerso().toUpperCase(), listePerso[1].getNomPerso().toUpperCase() };
                    String[][] data = new String[listePerso.length][listePerso[1].getListeCombos().size()];
                    for (int i = 0; i < listePerso.length; i++) {
                        for (int j = 0; j < listePerso[i].getListeCombos().size(); j++) {

                            data[i][j] = listePerso[i].getListeCombos().get(j).toString();
                        }

                    }
                    JTable table = new JTable(data, columnNames);
                    // tout les elements du tableau sont centrés :
                    DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
                    centerRenderer.setHorizontalAlignment(JLabel.CENTER);
                    centerRenderer.setFont(getFont().deriveFont(Font.BOLD, 20));
                    for (int i = 0; i < table.getColumnCount(); i++) {
                        table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
                    }
                    // on donne une taille au tableau :

                    table.setPreferredScrollableViewportSize(new Dimension(800, 400));
                    table.setFillsViewportHeight(true);
                    table.setRowHeight(50);
                    table.setRowMargin(10);
                    table.setRowSelectionAllowed(false);
                    table.setShowGrid(true);

                    table.setGridColor(Color.BLACK);
                    table.setBackground(Color.WHITE);
                    table.setShowHorizontalLines(true);
                    table.setShowVerticalLines(true);

                    
                     
                    JScrollPane scrollPane = new JScrollPane(table);

                    panel.add(scrollPane, gbc);
                    // ajouter le tableau au jScroll pane 
                     


                    dialog.add(panel);
                    dialog.setVisible(true);
                    
                    JButton btnRetourJeu = new JButton("retour au jeu"); // bouton qui quitte le jeu
                    btnRetourJeu.addActionListener(new ActionListener() {
                        @Override 
                        public void actionPerformed(ActionEvent e) { // on ajoute l'action au bouton
                            dialog.dispose();
                        }
                    });
                    // on ajoute le bouton en desosus du tableau : 
                    gbc.gridy = 0;
                    gbc.gridx = 1; 
                     
                    panel.add(btnRetourJeu); 
                    
                }
            });
            gbc.gridy++;
            add(listeCoup, gbc); // on ajoute le bouton au panel

            JButton recommencer = new JButton("recommencer"); // bouton qui recommence le jeu
            recommencer.setPreferredSize(dimBtn); // on donne une taille au bouton
            recommencer.addActionListener(new ActionListener() { // on ajoute un listener au bouton
                @Override
                public void actionPerformed(ActionEvent e) {
                    Window win = SwingUtilities.getWindowAncestor(MenuPause.this);
                    if (win instanceof JFrame) { // on ferme le menu pause

                        JDialog dialog = new JDialog();

                        JButton oui = new JButton("oui"); // bouton qui recommence le jeu
                        oui.addActionListener(new ActionListener() { // on ajoute un listener au bouton
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                Window win = SwingUtilities.getWindowAncestor(MenuPause.this); // on ferme le menu pause
                                if (win instanceof JFrame) { // on ferme le menu pause
                                    JFrame frame = (JFrame) win; // on ferme le menu pause
                                    frame.getGlassPane().setVisible(false); // on ferme le menu pause
                                    frame.dispose(); // on ferme le menu pause
                                    dialog.dispose(); // on ferme le menu pause
                                    InterfaceJeu.LancerJeu(); // on lance le jeu
                                }
                                PanelDuFond.menuPauseAffichee = false; // on ferme le menu pause
                            }
                        });
                        JButton non = new JButton("non"); // bouton qui recommence le jeu
                        non.addActionListener(new ActionListener() { // on ajoute un listener au bouton
                            @Override
                            public void actionPerformed(ActionEvent e) { // on ajoute l'action au bouton
                                dialog.dispose(); // on ferme le menu pause

                            }

                        });
                        JPanel panel = new JPanel(); // on ferme le menu pause
                        dialog.setModal(true); // on ferme le menu pause
                        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE); // on ferme le menu pause
                        dialog.setTitle("Recommencer"); // on ferme le menu pause

                        panel.add(new JLabel("Etes vous sur de vouloir recommencer ?")); // on ferme le menu pause

                        dialog.setLocationRelativeTo(null);
                        dialog.setVisible(true);
                        panel.add(oui);
                        panel.add(non);
                        dialog.add(panel);
                        dialog.pack();
                        dialog.setLocationRelativeTo(null);
                        dialog.setVisible(true); // on ferme le menu pause
                    }
                    PanelDuFond.menuPauseAffichee = false; // on ferme le menu pause
                }
            });
            gbc.gridy++; // on passe à la ligne suivante
            add(recommencer, gbc); // on ajoute le bouton au panel
            gbc.gridy++;
            JButton retourSelectionPerso = new JButton("retour selection perso"); // bouton qui recommence le jeu
            retourSelectionPerso.setPreferredSize(dimBtn); // on donne une taille au bouton
            retourSelectionPerso.addActionListener(new ActionListener() { // on ajoute un listener au bouton
                @Override
                public void actionPerformed(ActionEvent e) {
                    Window win = SwingUtilities.getWindowAncestor(MenuPause.this); // on ferme le menu pause
                    if (win instanceof JFrame) {
                        JFrame frame = (JFrame) win; // on ferme le menu pause
                        frame.getGlassPane().setVisible(false); // on ferme le menu pause
                        // relance la selection des personnages
                        Menu.LancerSelectionPerso(); // on lance le jeu
                        win.dispose(); // on ferme le menu pause
                    }
                }
            });
            add(retourSelectionPerso, gbc); // on ajoute le bouton au panel
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g); // on dessine le fond
            Graphics2D g2d = (Graphics2D) g.create(); // on cree un nouveau contexte graphique

            int width = getWidth() - 1; // on recupere la largeur et la hauteur du panel
            int height = getHeight() - 1; // on recupere la largeur et la hauteur du panel
            int buffer = FRAME / 2; // on recupere la largeur et la hauteur du panel
            RoundRectangle2D base = new RoundRectangle2D.Double(buffer, buffer, width - FRAME, height - FRAME, RADIUS,
                    RADIUS); // dessine le rectangle arrondi tout joli qui sert de fond
            g2d.setColor(new Color(0, 0, 0, 128)); // couleur du fond
            g2d.fill(base); // dessine le fond
            g2d.setColor(Color.WHITE); // couleur du contour
            g2d.setStroke(new BasicStroke(FRAME, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND)); // epaisseur du
                                                                                                  // contour
            g2d.draw(base); // dessine le contour
            g2d.dispose(); // libere la memoire
        }

    }

    public static class FrameFinJeu extends JPanel { // Menufin de jeu qui s'affiche quand un joueur gagne la partie
        // exactemeent la mm chose que le menu pause mais avec un fond Jaune et un
        // message de victoire et quelques modifications
        // pure flemme => copier collé

        protected static final int RADIUS = 20;
        protected static final int FRAME = 4;
        protected static final int INSET = RADIUS + FRAME;
        protected static final DateFormat DATE_FORMAT = DateFormat.getDateTimeInstance();
        private String nomVainqueur;

        public FrameFinJeu(String nomVainqueur) {
            this.nomVainqueur = nomVainqueur;
            setBorder(new EmptyBorder(INSET, INSET, INSET, INSET));
            setOpaque(false);
            setLayout(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.weightx = 1;
            gbc.anchor = GridBagConstraints.CENTER;
            gbc.gridwidth = GridBagConstraints.REMAINDER;
            gbc.insets = new Insets(0, 0, 10, 0);
            JLabel titre = new JLabel(
                    "<html> <h1 style='text-align:center';font-familly: \"Brush Script MT\";  > <font size='12' color=Black >"
                            + nomVainqueur + " WINS</font> </h1></html>");
            // HAHAHAH oui c'est de l'html dans un JLabel, c'est pas beau ça ?

            add(titre, gbc);

            gbc.weighty = 1;
            gbc.anchor = GridBagConstraints.SOUTH;
            gbc.insets = new Insets(10, 0, 0, 0);
            Dimension dimBtn = new Dimension(200, 50);
            JButton quitter = new JButton("quitter le jeu"); // bouton qui quitte le jeu
            quitter.setPreferredSize(dimBtn);
            quitter.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Window win = SwingUtilities.getWindowAncestor(FrameFinJeu.this);
                    if (win instanceof JFrame) {
                        JFrame frame = (JFrame) win;
                        frame.getGlassPane().setVisible(false);
                        frame.dispose();
                    }
                    PanelDuFond.menuPauseAffichee = false;
                }
            });
            gbc.gridy++;
            add(quitter, gbc);

            JButton recommencer = new JButton("recommencer");
            recommencer.setPreferredSize(dimBtn);
            recommencer.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Window win = SwingUtilities.getWindowAncestor(FrameFinJeu.this);
                    if (win instanceof JFrame) {
                        JFrame frame = (JFrame) win;
                        frame.getGlassPane().setVisible(false);
                        frame.dispose();

                        InterfaceJeu.LancerJeu();
                    }
                    PanelDuFond.menuPauseAffichee = false;
                }
            });
            gbc.gridy++;
            add(recommencer, gbc);
            gbc.gridy++;
            JButton retourSelectionPerso = new JButton("retour selection perso");
            retourSelectionPerso.setPreferredSize(dimBtn);
            retourSelectionPerso.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    Window win = SwingUtilities.getWindowAncestor(FrameFinJeu.this);
                    if (win instanceof JFrame) {
                        JFrame frame = (JFrame) win;
                        frame.getGlassPane().setVisible(false);
                        // relance la selection des personnages
                        Menu.LancerSelectionPerso();
                        win.dispose();
                    }
                }
            });
            add(retourSelectionPerso, gbc);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g.create();

            int width = getWidth() - 1;
            int height = getHeight() - 1;
            int buffer = FRAME / 2;
            RoundRectangle2D base = new RoundRectangle2D.Double(buffer, buffer, width - FRAME, height - FRAME, RADIUS,
                    RADIUS);
            g2d.setColor(new Color(255, 250, 205, 190));
            g2d.fill(base);

            g2d.setStroke(new BasicStroke(FRAME, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2d.draw(base);
            g2d.dispose();
        }

    }

    public class BlurredGlassPane extends JPanel { // fonction qui floute l'arriere plan du menu pause

        private BufferedImage background; // image de l'arriere plan

        @Override
        public void setVisible(boolean visible) { // fonction qui floute l'arriere plan
            if (visible) {
                Container parent = SwingUtilities.getAncestorOfClass(JRootPane.class, this);
                if (parent != null) { // si on a un parent
                    JRootPane rootPane = (JRootPane) parent; // on recupere le rootPane

                    BufferedImage img = new BufferedImage(rootPane.getWidth(), rootPane.getHeight(),
                            BufferedImage.TYPE_INT_ARGB); // on cree une image de la taille du rootPane
                    Graphics2D g2d = img.createGraphics(); // on cree un graphics2D
                    rootPane.printAll(g2d); // on dessine le rootPane dans l'image
                    g2d.dispose(); // on ferme le graphics2D
                    background = blur(img); // on floute l'image ( flou gaussien )
                    for (int i = 0; i < 10; i++) {
                        background = blur(background); // on floute l'image 10 fois pour avoir un flou plus prononce
                    }

                }
            }
            super.setVisible(visible);
        }

        @Override
        protected void paintComponent(Graphics g) { // on dessine l'image floutee
            super.paintComponent(g);
            g.drawImage(background, 0, 0, this);
        }

    }

    public BufferedImage blur(BufferedImage img) { // fonction qui floute une image
        BufferedImage result = new BufferedImage(img.getWidth(), img.getHeight(), img.getType());
        final int H = img.getHeight() - 1;
        final int W = img.getWidth() - 1;

        for (int c = 0; c < img.getRaster().getNumBands(); c++) // pour chaque couleur
            for (int x = 1; x < W; x++) // pour chaque pixel
                for (int y = 1; y < H; y++) { // pour chaque pixel
                    int newPixel = 0; // le nouveau pixel
                    for (int i = -1; i <= 1; i++) // pour chaque voisinage
                        for (int j = -1; j <= 1; j++) // pour chaque voisinage
                            newPixel += img.getRaster().getSample(x + i, y + j, c); // on ajoute la valeur du voisinage
                    newPixel = (int) (newPixel / 9.0 + 0.5); // on divise par 9 pour avoir la moyenne
                    result.getRaster().setSample(x, y, c, newPixel); // on met la nouvelle valeur du pixel
                } // convolution par un filtre gaussien en gros (3x3)
        return result;
    }
}
