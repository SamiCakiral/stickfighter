package stickfighter;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.io.File;
import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.ImageIcon;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.Timer;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import java.awt.Image;

// constructeur du personnage 
// un personnage est un Jcomponent qui contient un hitbox et possede une barre de vie
// il est controlable par le joueur
// il peut etre attaquer par un autre personnage
// il peut attaquer un autre personnage
// il peut etre attaquer par un projectile
// ses statistiques tels que sa vie, sa force, sa defense, sa vitesse sont definies dans le fichier xml

public class Personnage extends JComponent implements ActionListener {
    // public JPanel pane;
    static double GRAVITE = 3;

    String nom;
    int vie;
    int force, defense;
    Hitbox hitbox;
    boolean enLair;

    boolean garde, accroupi, frappeFa, frappeFo, attaquePrise, knokback;
    boolean TOUCHEGAUCHE, TOUCHEDROITE, TOUCHEHAUT, TOUCHEBAS, TOUCHEFORT, TOUCHEFAIBLE = false;
    int largeurPerso = 100; // largeur du perso
    int hauteurPerso = 350; // hauteur du perso (carré rouge) dessiné sur le pane (valeur qui peux varier en
                            // fonction de l'animation)
    double timeDerniereFrappeForte = 0, timeDerniereFrappeFaible = 0, timeDerniereAttaquePrise = 0;
    double tStun = 145; // ms de stun
    double tStunKnockback = 3000; // ms de stun en volant ie qd on est au sol
    double cdAttaqueForte = 300, cdAttaqueFaible = 140;
    BarreDeVie barreDeVie;
    int HAUTEURPERSOMax = 350, LARGEURPERSOMAX = 100; // taille definie du perso dans le fichier xml
    ArrayList<String> coupJoue = new ArrayList<String>(); // contient les derniers coups joué par le perso
    ArrayList<Combos> listeCombos = new ArrayList<Combos>(); // contien l'ensemble des combos du perso
    // https://ezgif.com/speed/ezgif-5-80c4fc689d.gif // lien pour les gifs des

    int[][] setTouche = { { KeyEvent.VK_Z, KeyEvent.VK_S, KeyEvent.VK_Q, KeyEvent.VK_D, KeyEvent.VK_A, KeyEvent.VK_E },
            { KeyEvent.VK_UP, KeyEvent.VK_DOWN, KeyEvent.VK_LEFT, KeyEvent.VK_RIGHT, KeyEvent.VK_M, KeyEvent.VK_L } };
    // attributions des touches pour les joueurs 1 et 2
    ArrayList<Projectile> listProjectile = new ArrayList<Projectile>(); // contient les projectiles lancé par le perso
    String nomPerso;
    boolean cocoCombooo = false; // si le perso est en train de faire un combo (jme suis laché sur les noms de
                                 // variable)
    int vieMax; // vie max du perso
    int SOL = FrameJeu.SOL; // position du sol
    double x = 0, y = SOL, vitesseX = 0, vitesseY = 0; // position et vitesse du perso
    Timer t = new Timer(5, this); // timer qui permet de faire bouger le perso
    Combos comboEnCour = null; // combo en cour de lancement
    Animation animationPerso; // animation du perso (voir la classe animation)
    String path; // chemin du dossier du perso (pour acceder rapidement aux fichiers du perso)

    public Personnage(String nomPerso, Joueur joueur) {
        this.path = "src/stickfighter/ressources/" + nomPerso + "/";
        FrameJeu.PanelDuFond.menuPauseAffichee = false; // on cache le menu pause si il est affiché (pour eviter les
                                                        // bugs)
        this.nomPerso = nomPerso;
        joueur.setPerso(this); // on lie le joueur au perso
        initPerso(nomPerso); // on initialise le perso
        this.animationPerso = new Animation(this); // on initialise l'animation du perso

        t.start(); // on lance le timer qui permet de faire bouger le perso
        this.setBackground(null); // on rend le fond transparent
        this.setOpaque(false); // on rend le fond transparent

        int touches[] = setTouche[joueur.getSetTouches()]; // on recupere les touches du joueur
        initTouches(touches); // on initialise les touches du joueur (voir la fonction initTouches)
        this.x = 100 + joueur.getSetTouches() * 1000; // on place le perso a gauche ou a droite en fonction du joueur
        hitbox = new Hitbox((int) x, (int) y, largeurPerso, hauteurPerso); // on initialise la hitbox du perso

    }

    public String getNomPerso() {
        return this.nomPerso;
    }

    // get listeCombos :
    public ArrayList<Combos> getListeCombos() {
        System.out.println(this.listeCombos);
        return this.listeCombos;
    }

    // lit le fichier xml du perso et initialise les statistiques du perso
    public void initPerso(String nomPerso) {

        try {
            File fXmlFile = new File(this.path + "stat.xml"); // on recupere le fichier xml
            DocumentBuilderFactory dbFactory = DocumentBuilderFactory.newInstance(); // on initialise le parser xml
            DocumentBuilder dBuilder = dbFactory.newDocumentBuilder(); // on initialise le parser xml
            Document doc = dBuilder.parse(fXmlFile); // on parse le fichier xml
            doc.getDocumentElement().normalize(); // on normalise le fichier xml
            String[] t = { "Poing", "PoingFort", "Pied", "Hadoken" }; // on recupere les noms des coups
            // prend tout les elemnts de la balise "perso"
            NodeList nList = doc.getElementsByTagName("perso"); // on recupere la liste des balises "perso"
            for (int temp = 0; temp < nList.getLength(); temp++) { // on parcours la liste des balises "perso"
                Node nNode = nList.item(temp); // on recupere la balise "perso" en cours
                if (nNode.getNodeType() == Node.ELEMENT_NODE) { // si la balise "perso" en cours est une balise
                    Element eElement = (Element) nNode; // on recupere la balise "perso" en cours
                    this.vie = Integer.parseInt(eElement.getElementsByTagName("vie").item(0).getTextContent()); // vie
                    this.force = Integer.parseInt(eElement.getElementsByTagName("attaque").item(0).getTextContent()); // attaque

                    this.defense = Integer.parseInt(eElement.getElementsByTagName("defense").item(0).getTextContent()); // defense
                    this.largeurPerso = Integer
                            .parseInt(eElement.getElementsByTagName("tailleLargeur").item(0).getTextContent()); // largeur
                    this.hauteurPerso = Integer
                            .parseInt(eElement.getElementsByTagName("tailleHauteur").item(0).getTextContent()); // hauteur

                    for (int i = 1; i < 5; i++) { // on recupere les images du perso
                        this.listeCombos.add(new Combos(new ArrayList<String>(Arrays.asList(
                                eElement.getElementsByTagName("combo" + i).item(0).getTextContent().split(","))),
                                t[i - 1]));
                        System.out.println(t[i]);
                        // on recupere les combos du perso (c'est moche je sais mais je trouve ca
                        // somptueux)
                    }
                    // perso initialisé avec les stats du perso choisi
                }
            }

        } catch (Exception e) {

            System.out.println(this.path + "stat.xml"); // si le fichier xml n'est pas trouvé on affiche le chemin du
                                                        // fichier xml (pour debug)

        }

    }

    public Image getImgProjectile(String nomFichier) {
        try { // on recupere l'image du projectile

            Image img = new ImageIcon(this.path + "/projectiles/" + nomFichier + ".gif").getImage();
            return img;
        } catch (Exception ex) { // si l'image n'est pas trouvée on affiche un message d'erreur
            ex.printStackTrace();
            System.out.println("Image pas trouvée !");
            return null;

        }
    }

    public void setBarreDeVie(BarreDeVie barreDeVie) {
        this.barreDeVie = barreDeVie;
    }

    private void initTouches(int[] touches) {

        InputMap im = getInputMap(JPanel.WHEN_IN_FOCUSED_WINDOW);
        ActionMap am = getActionMap();

        im.put(KeyStroke.getKeyStroke(touches[0], 0, false), "up.pressed");
        im.put(KeyStroke.getKeyStroke(touches[0], 0, true), "up.released");
        im.put(KeyStroke.getKeyStroke(touches[1], 0, false), "down.pressed");
        im.put(KeyStroke.getKeyStroke(touches[1], 0, true), "down.released");
        im.put(KeyStroke.getKeyStroke(touches[2], 0, false), "left.pressed");
        im.put(KeyStroke.getKeyStroke(touches[2], 0, true), "left.released");
        im.put(KeyStroke.getKeyStroke(touches[3], 0, false), "right.pressed");
        im.put(KeyStroke.getKeyStroke(touches[3], 0, true), "right.released");
        im.put(KeyStroke.getKeyStroke(touches[4], 0, false), "attaqueFaible.pressed");
        im.put(KeyStroke.getKeyStroke(touches[4], 0, true), "attaqueFaible.released");
        im.put(KeyStroke.getKeyStroke(touches[5], 0, false), "attaqueForte.pressed");
        im.put(KeyStroke.getKeyStroke(touches[5], 0, true), "attaqueForte.released");

        am.put("up.pressed", new MoveAction("h"));
        am.put("up.released", new MoveAction("nh"));
        am.put("down.pressed", new MoveAction("b"));
        am.put("down.released", new MoveAction("nb"));
        am.put("left.pressed", new MoveAction("g"));
        am.put("left.released", new MoveAction("ng"));
        am.put("right.pressed", new MoveAction("d"));
        am.put("right.released", new MoveAction("nd"));
        am.put("attaqueFaible.pressed", new MoveAction("fa"));
        am.put("attaqueForte.pressed", new MoveAction("fo"));
        am.put("attaqueFaible.released", new MoveAction("nfa"));
        am.put("attaqueForte.released", new MoveAction("nfo"));
        // https://stackoverflow.com/questions/74525578/moving-two-objects-in-the-same-class-on-a-jframe-in-java
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.red);
        // g.fillRect((int) x, (int) y, largeurPerso, hauteurPerso);
        // ca dessine la hitbox du perso
        // les deux lignes au dessus permettend de dessiner la hitbox du perso

        if (this == FrameJeu.listePerso[0]) // si c'est le premier perso

            g.drawImage(animationPerso.gif, (int) x + largeurPerso * bInt(p1VersP2()), (int) y,
                    (int) Math.pow(-1, bInt(p1VersP2())) * largeurPerso, hauteurPerso, null); // on dessine le perso

        else {

            g.drawImage(animationPerso.gif, (int) x + largeurPerso * bInt(!p1VersP2()), (int) y,
                    (int) Math.pow(-1, 1 + bInt(p1VersP2())) * largeurPerso, hauteurPerso, null); // on dessine le perso
        }
        // truc complexe pour inverser l'image si le perso est a gauche ou a droite je
        // vous promet ca marche (Sami)
    }

    public class MoveAction extends AbstractAction { // classe qui gere les touches

        private String coup; // le coup joué

        // maniere de faire pour les touches
        /*
         * h = touche haut b = touche bas d = touche droite g = touche gauche fa =
         * attaque faible fo = attaque forte
         * On associe chaque touche a un string, et on mappe tout les string a des
         * booleans
         * pour pouvoir les utiliser dans le code au moment ou on appuie sur une touche
         */
        public MoveAction(String coup) {
            this.coup = coup; // on recupere le coup joué
        }

        @Override
        public void actionPerformed(ActionEvent e) {

            // on mappe tout les coups a des booleans pour pouvoir les utiliser dans le code
            switch (coup) { // un peu fastidieux mais ca marche
                case "h":
                    coupJoue.add("h"); // TOUCHEHAUT
                    TOUCHEHAUT = true;
                    break;
                case "b":
                    coupJoue.add("b");// TOUCHEBAS
                    TOUCHEBAS = true;
                    break;
                case "d":
                    TOUCHEDROITE = true;// TOUCHEDROITE
                    if (!enTrainReculer())
                        coupJoue.add("av"); // avancer
                    else
                        coupJoue.add("re"); // reculer

                    break;
                case "g":
                    TOUCHEGAUCHE = true; // TOUCHEGAUCHE
                    if (!enTrainReculer())
                        coupJoue.add("av");
                    else
                        coupJoue.add("re");

                    break;
                case "fo":
                    coupJoue.add("fo"); // attaque forte
                    TOUCHEFORT = true;
                    break;
                case "fa":
                    coupJoue.add("fa"); // attaque TOUCHEFAIBLE
                    TOUCHEFAIBLE = true;
                    break;
                case "nh":
                    TOUCHEHAUT = false;
                    break;
                case "nb":
                    TOUCHEBAS = false;
                    break;
                case "nd":
                    TOUCHEDROITE = false;
                    break;
                case "ng":
                    TOUCHEGAUCHE = false;
                    break;
                case "nfo":
                    TOUCHEFORT = false;
                    break;
                case "nfa":
                    TOUCHEFAIBLE = false;
                    break;
                default:
                    break;

            }
            // System.out.println(TOUCHEBAS + " " + TOUCHEHAUT + " " + TOUCHEDROITE + " " +
            // TOUCHEGAUCHE + " "
            // + TOUCHEFAIBLE + " " + TOUCHEFORT); // affiche les touches appuyées
            if (coup.equals("fa") || coup.equals("fo")) {

                if (coup.equals("fa")) { // si c'est une attaque faible
                    if (System.currentTimeMillis() - timeDerniereFrappeFaible > cdAttaqueFaible) {// pour pas spam on a
                                                                                                  // un cd (cooldown)
                        frappeFa = true;

                        getTimerDerniereFrappeFaible();
                    }

                }
                if (coup.equals("fo")) { // si c'est une attaque forte
                    if (System.currentTimeMillis() - timeDerniereFrappeForte > cdAttaqueForte) { // pour pas spam on a
                                                                                                 // un cd (cooldown)
                        frappeFo = true;
                        getTimerDerniereFrappeForte();
                    }

                }

                if (coup.equals("fa") && TOUCHEBAS) { // si on appuie sur fa et que on est accroupi

                    coupJoue.add("bfa"); // attaque TOUCHEFAIBLE accroupi
                    TOUCHEFAIBLE = false;
                } else if (coup.equals("fo") && TOUCHEBAS) { // si on appuie sur fo et que on est accroupi

                    coupJoue.add("bfo"); // attaque forte accroupi
                    TOUCHEFORT = false;
                }

            } else {
                frappeFo = false;
                frappeFa = false;
                TOUCHEFAIBLE = false;
                TOUCHEFORT = false;
            }

            // System.out.println(coupJoue);

            if (coupJoue.size() > 6) { // on contient la taille de la liste entre 0 et 10 derniers coups joué pas
                                       // besoin du reste

                coupJoue.remove(0);
            }

        }

    }
    /*
     * Fin de la classe MoveAction
     * cette classe est une classe interne, c'est a dire qu'elle est dans une autre
     * classe
     * on peut pas l'utiliser ailleurs, c'est pour ca qu'on a mis les methodes de la
     * classe Perso dedans
     * On créé des objets Actions qui sont des objets qui permettent de faire des
     * actions a un moment donné
     * On peut les utiliser pour faire bouger les persos, les attaquer, etc
     * Dans notre cas, a chaque perso on mappé des touches et associé a ces touches
     * des actions
     * Des actions qui vont etre utilisées dans la class personnage grace a la
     * fonction si dessous : Action Performed
     */

    // cette fonction est appelée a chaque fois qu'on appuie sur une touche
    public void actionPerformed(ActionEvent e) {
        repaint();

        if (!FrameJeu.PanelDuFond.menuPauseAffichee) {// ca sert a rien de faire bouger les persos si le menu pause est
                                                      // affiche
            enLair = distanceSol() < 0; // si le perso est en l'air, on met enLair a vrai

            if (!enLair && TOUCHEHAUT)
                saut(); // si on appuie sur la touche haut et qu'on est pas en l'air, on saute
            mouvement(); // on fait bouger le perso

            attaque(); // on fait attaquer le perso

            hitbox.update((int) x, (int) y, largeurPerso, hauteurPerso); // on met a jour la hitbox du perso
        }
    }

    private void saut() {

        vitesseY = -18; // on met la vitesseY a -18, c'est a dire qu'on va monter (la vitesseY est
                        // négative quand on monte) (Ca dépend du pc valeur a monter ou baisser selon la
                        // vitesse d'animation )
        // si vY trop petit, le perso ne saute pas assez haut et on saute pas au dessus
        // de l'ennemi
    }

    private boolean enTrainReculer() {
        // si le perso est en train de reculer, c'est a dire qu'il a une touche de
        // direction enfoncée de la direction opposée a l'ennemie, retourne vrai (liste
        // tout els cas de figure pas interessant)
        if (this == FrameJeu.listePerso[0]) {
            if (TOUCHEGAUCHE && FrameJeu.listePerso[1].x > this.x) { // si le perso du joueur 1 est en train de reculer
                                                                     // ie il appuie sur la touche gauche et que
                                                                     // l'ennemie est a droite
                return true;
            } else if (TOUCHEDROITE && FrameJeu.listePerso[1].x < this.x) { // ou que il appuie sur la touche droite et
                                                                            // que l'ennemie est a gauche
                return true;
            }
        } else if (this == FrameJeu.listePerso[1]) {
            if (TOUCHEGAUCHE && FrameJeu.listePerso[0].x > this.x) { // meme chose pour le perso du joueur 2
                return true;
            } else if (TOUCHEDROITE && FrameJeu.listePerso[0].x < this.x) {
                return true;
            }
        }
        if (this == FrameJeu.listePerso[1]) {
            if (TOUCHEDROITE && FrameJeu.listePerso[1].x > this.x) {
                return true;
            } else if (TOUCHEGAUCHE && FrameJeu.listePerso[1].x < this.x) {
                return true;
            }
        } else if (this == FrameJeu.listePerso[1]) {
            if (TOUCHEDROITE && FrameJeu.listePerso[0].x > this.x) {
                return true;
            } else if (TOUCHEGAUCHE && FrameJeu.listePerso[0].x < this.x) {
                return true;
            }
        }

        return false;
    }

    private void mouvement() { // fonction qui fait bouger le perso

        accroupi = TOUCHEBAS && !enLair; // si on appuie sur la touche bas et qu'on est pas en l'air, on accroupi

        if (accroupi) { // si on est accroupi
            if (knokback || attaquePrise) {
                return;
            } // permet de ne pas bouger pendant qu'on est au sol
            hauteurPerso = HAUTEURPERSOMax / 2; // on met la hauteur du perso a la moitié de sa hauteur max
            y = SOL + HAUTEURPERSOMax / 2; // on met le perso au sol

        } else if (knokback) { // si on est en train de se faire frapper

            this.hauteurPerso = LARGEURPERSOMAX;
            this.largeurPerso = HAUTEURPERSOMax; // on met la hauteur et la largeur du perso a l'envers
            if (!enLair)
                this.y = SOL + HAUTEURPERSOMax - LARGEURPERSOMAX; // on met le perso au sol
        } else {
            hauteurPerso = HAUTEURPERSOMax; // sinon on met la hauteur du perso a sa hauteur max
            largeurPerso = LARGEURPERSOMAX; // et la largeur du perso a sa largeur max
            if (!enLair) {

                y = SOL; // on le fixe au sol
            }
        }
        if (this.attaquePrise) { // si le perso est en train de prendre une attaque

            if (this == FrameJeu.listePerso[0]) {
                x += Math.pow(-1, bInt(!p1VersP2())) + Math.pow(-1, bInt(!p1VersP2())) * bInt(knokback) * 15;
                y -= 20 * bInt(knokback); // on le fait reculer ( plus s'il est en train de se faire frapper en l'air ou
                                          // qu'il se prend un fin de combo)
            } else if (this == FrameJeu.listePerso[1]) {
                x += Math.pow(-1, bInt(p1VersP2())) + Math.pow(-1, bInt(p1VersP2())) * bInt(knokback) * 15;
                y -= 20 * bInt(knokback);
            }

            // System.out.println(vitesseX);
        } else {
            vitesseX = 0; // sinon on met la vitesseX a 0

        }
        if (knokback || attaquePrise) {
            return;
        } // permet de ne pas bouger pendant qu'on est au sol
        if (TOUCHEGAUCHE) {

            if (accroupi)
                vitesseX = -0.5;
            else {
                // si on recule on est plus lent mais ca dépend de l'orientation du perso

                if (enLair)
                    vitesseX = -4;
                else if (this == FrameJeu.listePerso[0])
                    vitesseX = -4 + 2.5 * bInt(!p1VersP2()); // si le perso du joueur 1 est en train de reculer ie il
                                                             // appuie sur la touche gauche et que l'ennemie est a
                                                             // droite
                else if (this == FrameJeu.listePerso[1]) // plus lent pr fuir l'ennemie
                    vitesseX = -4 + 2.5 * bInt(p1VersP2());
            }
        } else if (TOUCHEDROITE) {

            if (accroupi)
                vitesseX = 0.5;
            else if (enLair)
                vitesseX = 4;
            else if (this == FrameJeu.listePerso[0])
                vitesseX = 4 - 2.5 * bInt(p1VersP2());
            else if (this == FrameJeu.listePerso[1])
                vitesseX = 4 - 2.5 * bInt(!p1VersP2());
        } else {
            vitesseX = 0;
        }

        if (collisionPerso()) { // si on est en train de rentrer dans un perso
            if (this == FrameJeu.listePerso[0]) // une petite repulsion
                x -= Math.pow(-1, bInt(p1VersP2())) * 2;
            else
                x += Math.pow(-1, bInt(p1VersP2())) * 2;
        } else if (collisionMurDroit())
            x = FrameJeu.LARGEUR - largeurPerso; // si on est en train de rentrer dans un mur
        else if (collisionMurGauche()) // on le fait reculer
            x = 0;
        else
            x += vitesseX;
        y += vitesseY;
    }

    private double distanceSol() { // distance entre le perso et le sol

        double d = this.y - SOL;
        return d;
    }

    public static int bInt(boolean b) { // pour faire des calculs boolean * int comme python (vive python )
        if (b)
            return 1;
        return 0;
    }

    private static boolean p1VersP2() { // pour savoir si le perso du joueur 1 est en train de regarder le perso du
                                        // joueur 2
        Personnage p1 = FrameJeu.listePerso[0];
        Personnage p2 = FrameJeu.listePerso[1];
        return p1.x - p2.x > 0; // on regarde si il sont face a face comme ca : j1 -> <- j2 ou l'inverse (j2 ->
                                // <- j1)
        // retourne true si j1 -> <- j2

    }

    public boolean collision() { // si le perso est en train de rentrer dans un mur ou un perso

        return collisionMur() || collisionPerso();

    }

    private void enGarde() {

        garde = (accroupi || enTrainReculer()) && !enLair; // si on est accroupi ou qu'on recule et qu'on est pas en
                                                           // l'air on est en garde
    }

    // gravitée pour un personnage
    private void gravitee() {

        if (enLair) {
            this.vitesseY += GRAVITE; // on augmente la vitesse en y
        } else {
            this.vitesseY = 0;
            if (hauteurPerso == HAUTEURPERSOMax / 2)
                this.y = SOL + HAUTEURPERSOMax / 2;
            else
                this.y = SOL; // on le fait tomber sur le sol
        }

    }

    public void auSol() {

        if (knokback) { // si on est en train de se faire frapper en l'air
            double tempsCouche = System.currentTimeMillis() - timeDerniereAttaquePrise;

            if (tempsCouche < tStunKnockback) {

                this.y = SOL + HAUTEURPERSOMax - LARGEURPERSOMAX; // on le fait tomber sur le sol

            } else {

                this.knokback = false; // on le fait se relever
            }
        }

    }

    public void prendDegats(int degats) { // quand le perso prend des degats
        if (this.knokback || this.attaquePrise) {
            return;
        } // permet de ne pas bouger pendant qu'on est au sol
        if (this.garde) // Si le joueur est debout et que l'adversaire est accroupi
            if ((!accroupi && this.getAdversaire().accroupi)) {
                this.vie -= degats;
            } else
                this.vie -= degats / 5;

        else
            this.vie -= degats;

        if (enLair) {
            knokback = true;

        }

        barreDeVie.update(this.vie);
        // this.animPrendDegats();
        this.attaquePrise = true;
        this.timeDerniereAttaquePrise = System.currentTimeMillis(); // on met a jour le temps de la derniere attaque
                                                                    // prise

        // faire anim ou il prend dégats exemple : il se met a trembler + vire au rouge
        // + son
    }

    public void lancerProjectile(Projectile proj) {
        FrameJeu frame = InterfaceJeu.frameJeu; // on recupere la frame
        listProjectile.add(proj);
        InterfaceJeu.frameJeu.add(proj); // on ajoute le projectile a la frame
        frame.add(proj, 3);
        proj.setBounds(0, 0, FrameJeu.LARGEUR, FrameJeu.HAUTEUR); // on le place au bon endroit
        proj.setBackground(null);
        this.setOpaque(false); // on le rend transparent
        // set la taille du perso en fonction de la taille de la fenetre
        proj.setPreferredSize(new java.awt.Dimension(FrameJeu.LARGEUR, FrameJeu.HAUTEUR));
        proj.setVisible(true); // on le rend visible
    }

    public Hitbox getHitbox() {
        return hitbox; // on retourne la hitbox du perso
    }

    public Personnage getAdversaire() {
        for (Personnage adversaire : FrameJeu.listePerso) { // on retourne l'adversaire du perso
            if (adversaire != this) {
                return adversaire;
            }
        }
        throw new Error("Pas d'adversaire c'est impossible"); // si on ne trouve pas d'adversaire on renvoie une erreur
    }

    public boolean inListecombos(ArrayList<String> laListe) {
        for (Combos co : listeCombos) {
            // System.out.println("combos a faire : " + co + " liste trouvé : " + laListe);
            if (co.sontEgales(laListe)) { // on regarde si la liste de coups joues est dans la liste des combos
                comboEnCour = co;
                return true;
            }
        }
        return false;

    }

    public boolean combosDetecte() {

        ArrayList<String> possiblecombo = new ArrayList();
        int n = this.coupJoue.size();
        if (this.coupJoue.size() <= 1) { // si il n'y a pas assez de coups joues pour faire un combo
            return false; // on retourne false
        }

        for (int i = 0; i < n; i++) {
            // on ajoute les coups joues dans l'ordre inverse
            // System.out.println(possiblecombo);
            possiblecombo.add(0, this.coupJoue.get(n - 1 - i)); // on ajoute les coups joues dans l'ordre inverse
            // System.out.println(listeCombos + " " + possiblecombo);
            if (inListecombos(possiblecombo)) // si le combo est dans la liste des combos

                return true;
        }
        // System.out.println("osqldkjqsdlkqj" + possiblecombo);

        return false;
    }

    public void attaque() { // quand le perso attaque
        this.animation();
        if (this.attaquePrise) { // si le perso a deja pris une attaque
            if (System.currentTimeMillis() - this.timeDerniereAttaquePrise > 100) {
                this.attaquePrise = false; // il peut attaquer seulement apres 100ms s'etre pris une attaque, c'est pour
                                           // eviter qu'il puisse qd mm attaquer apres avoir pris une attaque

            } else {
                return; // sinon on ne fait rien
            }
        }

        for (Personnage adversaire : FrameJeu.listePerso) { // on regarde si l'adversaire est dans la hitbox du perso
            if (adversaire == this)
                continue; // un personnage ne peux pas s'attquer lui meme

            if (combosDetecte()) { // si un combo est detecté on fait l'attaque correspondante, tjrs knockback a la
                                   // fin d'un combos
                cocoCombooo = true;
                int direction = 1; // direction du projectile (1 = vers la droite, -1 = vers la gauche)
                if (this == FrameJeu.listePerso[0]) {
                    direction = p1VersP2() ? -1 : 1;
                } // si le perso est le perso 1, le projectile va vers la gauche si le
                  // perso 2 est a gauche du perso 1, sinon il va vers la droite si le perso 2 est
                  // a droite du perso 1
                else {
                    direction = p1VersP2() ? 1 : -1;
                }
                if (comboEnCour.getFinish()) {
                    if (comboEnCour.getNom().contains("Hadoken")) {
                        Projectile proj = new Projectile((int) this.x, (int) this.y + SOL / 4, 30, 40, 20,
                                direction, 25, "Hadoken", this); // on cree le projectile
                        lancerProjectile(proj); // on le lance
                    } else {
                        if (adversaire.hitbox.enRange(this.hitbox)) {
                            adversaire.prendDegats((int) 2.5 * this.force); // on fait des dégats
                        }
                    }
                    this.coupJoue.clear(); // on vide la liste des coups joues car on vien de finir un combos
                } else {
                    if (adversaire.hitbox.enRange(this.hitbox)) {
                        adversaire.prendDegats((int) 2.2 * this.force); // on fait des dégats
                    }
                }

            } else { // sinon on fait les attaques normales (pas de combos)

                if (adversaire.hitbox.enRange(this.hitbox) && adversaire != this && this.frappeFa) {
                    // on tape si on est a portée de l'adversaire
                    adversaire.prendDegats(this.force); // on fait des dégats
                    this.frappeFa = false;
                } else if (adversaire.hitbox.enRange(this.hitbox) && adversaire != this && this.frappeFo) {

                    adversaire.prendDegats((int) 1.5 * this.force); // on fait des dégats
                    this.frappeFo = false;
                }
                continue;

            }
        }
    }

    public boolean collisionMur() { // on regarde si le perso est en collision avec un mur
        return this.x < 0 || this.x > FrameJeu.LARGEUR - largeurPerso || this.y < 0
                || this.y > FrameJeu.HAUTEUR - hauteurPerso;

    }

    public boolean collisionMurDroit() { // on regarde si le perso est en collision avec un mur
        return this.x > FrameJeu.LARGEUR - this.largeurPerso;
    }

    public boolean collisionMurGauche() { // on regarde si le perso est en collision avec un mur
        return this.x < 0;
    }

    public boolean collisionPerso() { // on regarde si le perso est en collision avec un autre perso
        for (Personnage perso : FrameJeu.listePerso) { // on regarde si l'adversaire est dans la hitbox du perso
            if (perso.hitbox.intersects(this.hitbox) && perso != this) {
                return true;
            }
        }
        return false;
    }

    public void avancerProjectiles() { // on fait avancer les projectiles
        for (Projectile proj : this.listProjectile) {
            proj.avancerProjectile();
        }
    }

    public boolean estMort() { // on regarde si le perso est mort
        return this.vie <= 0;
    }

    public void removeProjectile(Projectile proj) { // on enleve un projectile de la liste des projectiles
        this.listProjectile.remove(proj);
    }

    public void getTimerDerniereFrappeForte() { // on recupere le temps de la derniere frappe forte
        this.timeDerniereFrappeForte = System.currentTimeMillis();
    }

    public void getTimerDerniereFrappeFaible() { // on recupere le temps de la derniere frappe faible
        this.timeDerniereFrappeFaible = System.currentTimeMillis();
    }

    public void animation() { // on gere les animations du perso

        if (this.animationPerso.estFini()) { // si l'animation est finie on la remet a 0
            if (knokback) {
                this.animationPerso.updateGif("Mort"); // on met l'animation de mort si le perso est au sol
            } else {
                if (this.cocoCombooo) { // si on a fait un combos on lance l'animation du combos

                    this.animationPerso.updateGif(comboEnCour.getNom(), System.currentTimeMillis(),
                            comboEnCour.getTempsCombos());
                    cocoCombooo = false;
                } else if (this.frappeFo) {
                    this.animationPerso.updateGif("PiedFort", System.currentTimeMillis(), this.cdAttaqueForte + 100);
                } else if (this.frappeFa) {
                    this.animationPerso.updateGif("Pied", System.currentTimeMillis(), 430);
                } else if (this.enTrainReculer()) {
                    this.animationPerso.updateGif("Recule");
                } else if (this.enLair) {
                    this.animationPerso.updateGif("Saut", System.currentTimeMillis(), 300);
                } else if (this.accroupi) {
                    this.animationPerso.updateGif("Accroupi");
                } else if ((this.TOUCHEDROITE && !this.enTrainReculer())
                        || (this.TOUCHEGAUCHE && !this.enTrainReculer())) {
                    this.animationPerso.updateGif("Marche");
                } else if (this.TOUCHEBAS && (this.frappeFa || this.frappeFo)) {
                    this.animationPerso.updateGif("Accroupi");
                } else {
                    this.animationPerso.updateGif("Immobile"); // on met l'animation immobile si le perso est au sol
                }
            }

        } else {
            this.animationPerso.updateTime();
        }

    }

    public static void update() { // ici on poura faire tout ce qui se passe en temps réel (animations, gravité,
        // etc)

        for (Personnage perso : FrameJeu.listePerso) {
            try {
                perso.enGarde(); // change la valeur du boolean garde si le perso est en garde
                perso.gravitee(); // on applique la gravité
                perso.auSol(); // on regarde si le perso est au sol
                perso.animation(); // on gere les animations du perso
                if (!FrameJeu.PanelDuFond.menuPauseAffichee) // si le menu pause n'est pas affiché
                    perso.avancerProjectiles(); // on avance les projectiles de leur vitesse
                if (perso.estMort() && !FrameJeu.PanelDuFond.menuPauseAffichee) { // si le perso est mort
                    finDuJeu(perso); // on lance la fin du jeu
                }
            } catch (Exception e) {
                // System.out.println("Erreur dans la boucle de jeu, mais ca ne devrait pas
                // arriver si tu vois ce msg c'est danger");
            }

        }
    }

    public static void finDuJeu(Personnage persoMort) throws InterruptedException {
        persoMort.auSol();
        persoMort.animationPerso.updateGif("Mort");

        // l'autre perso gagne
        Personnage gagnant = null; // il y aura tjrs un perso qui gagne donc on peut le mettre a null ca
                                   // cassera rien
        for (Personnage perso2 : FrameJeu.listePerso) {
            if (perso2 != persoMort) {
                perso2.animationPerso.updateGif("Victoire"); // on charge l'avatar de victoire

                gagnant = perso2; // on met le gagnant
            } else
                continue;
        }
        FrameJeu.PanelDuFond.menuPauseAffichee = true; // on fait comme si on affichait le menu pause pr
                                                       // qu'on puisse pas bouger
        Thread.sleep(5000); // permet de faire l'animation de fin de jeu
        System.out.println("Le gagnant est " + gagnant.nomPerso); // on affiche le gagnant
        InterfaceJeu.jeuFini = true; // on met le jeu en pause
        InterfaceJeu.frameJeu.finDuJeu(persoMort.nomPerso.toUpperCase()); // on affiche le menu de fin de jeu
    }

}
