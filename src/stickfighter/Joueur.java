/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package stickfighter;

/**
 *
 * @author sami
 */
class Joueur {

    private String username;
    //private String IP; // si implémentation du mode en ligne
    private Personnage perso; // personnage du joueur
    private String nomPerso; // nom du personnage 
    private int setTouches; // vaut soit 0 soit 1 pour maper les touches
    private int noJoueur=1; // numéro du joueur
    private static int compteurPerso = 1; // compteur de joueurs

    public Joueur(String nomJoueur) { // constructeur
        this.username = nomJoueur;  
        this.noJoueur = compteurPerso++; // incrémente le compteur de joueurs  
        System.out.println("Joueur " + noJoueur + " créé"); // affiche le numéro du joueur
        this.setTouches=noJoueur-1; // vaut soit 0 soit 1 pour maper les touches
    }

    
    public String getUsername() {
        return username; 
    }
    
    public Personnage getPerso() {
        return perso;
    }

    public void setPerso(Personnage perso) {
        this.perso = perso; 
    }
    public void setNomPerso(String nomPerso) {
        this.nomPerso = nomPerso;
    }
    public String getNomPerso() {
        return nomPerso;
    }
    public int getSetTouches() {
        return setTouches;
    }

    public void setUsername(String nomPerso) {
        this.username = nomPerso;
    }

    public Joueur(String nomJoueur, String IP) {
        this(nomJoueur);
        //this.IP = IP;
    }


}
