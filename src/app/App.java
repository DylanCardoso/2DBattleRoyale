package app;

import java.util.Scanner;

import models.Joueur;

public class App {
    public static void main(String[] args) throws Exception {
        start();
    }

    public static Joueur start() {
        Joueur joueur = null;

        System.out.println("Bienvenue Dans le Battle Royale 2D EMF-Royale-2D !");
        System.out.println("===========================================");
        System.out.print("Entrez votre nom : \nEMF-Battle-Royale-2D >> ");
        String pseudo = new Scanner(System.in).toString();
        joueur = new Joueur(pseudo);
        System.out.println("Votre Pseudo pour la partit seras désormais " + pseudo + " !");
        System.out.println("===========================================");

        return joueur;
    }

    public void update(int ips) {
        long lastTime = System.nanoTime();
        double nsPerFrame = 1_000_000_000.0 / ( double ) ips;
        
    }
}
