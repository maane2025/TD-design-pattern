package org.example.model;

public class Rectangle extends Figure {
    private Point coinSuperieurGauche;
    private double largeur, hauteur;

    public Rectangle(Point coin, double l, double h) {
        this.coinSuperieurGauche = coin;
        this.largeur = l;
        this.hauteur = h;
    }

    @Override
    public double calculerPerimetre() { return 2 * (largeur + hauteur); }

    @Override
    public double calculerSurface() { return largeur * hauteur; }

    @Override
    public void dessiner() {
        System.out.println("Dessin Rectangle: Coin(" + coinSuperieurGauche.x + "," + coinSuperieurGauche.y + "), L=" + largeur + ", H=" + hauteur + " " + toString());
    }
}
