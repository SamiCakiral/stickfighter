package stickfighter;

import java.util.ArrayList;

public class Combos {

    private ArrayList<String> listeCoup = new ArrayList<String>(); // par ex bas droite attaque forte = hadoken
    static int numeroCombo;
    private String nomAttaque;
    private int tempsCombo;
    private boolean finish;

    public Combos(ArrayList<String> listeCoup,String nomAttaque) {
        this.listeCoup = listeCoup;
        this.nomAttaque = nomAttaque;
        if (this.listeCoup.size() >= 3) {
            this.tempsCombo = 1000;
            this.finish = true;
        } else {
            this.tempsCombo = 300;
            this.finish = false;
        }
    }
    public int getTempsCombos () {
        return this.tempsCombo;
    }
    public boolean getFinish () {
        return this.finish;
    }
    public String getNom(){
        return this.nomAttaque;
    }
    @Override
    public String toString() {
        String s = "";
        for (String coup : listeCoup) {
            s += coup + " ";

        }
        return this.nomAttaque + "  :  " +s ;
    }

    public boolean sontEgales(ArrayList<String> L2) {
        int a = 0;
        ArrayList<String> L1 = this.listeCoup;
        if (L1.size() == L2.size()) {
            for (int i = 0; i < L1.size(); i++) {
                if (!(L1.get(i).equals(L2.get(i)))) {
                    
                    a += 1;
                }
            }
            return a == 0;
        }
        return false;
    }

}
