package models;

public class Joueur {
    
    //attributs du Joueur
    private String pseudo;
    private int pointDeVie;
    private int pointDArmure;

    //variable Constante du Joueur
    public static final int MAX_POINT_DE_VIE = 100;
    public static final int MAX_POINT_D_ARMURE = 100;

    public Joueur(String pseudo) {
        this.pseudo = pseudo;
        this.pointDeVie = MAX_POINT_DE_VIE;
        this.pointDArmure = MAX_POINT_D_ARMURE;
    }

    public String getPseudo() {
        return pseudo;
    }

    public int getPointDeVie() {
        return pointDeVie;
    }

    public void setPointDeVie(int pointDeVie) {
        this.pointDeVie = pointDeVie;
    }

    public int getPointDArmure() {
        return pointDArmure;
    }

    public void setPointDArmure(int pointDArmure) {
        this.pointDArmure = pointDArmure;
    }   
}
