package org.example.model;

public class Cercle extends Figure {
    private Point centre;
    private double rayon;

    public Cercle(Point centre, double rayon) {
        this.centre = centre;
        this.rayon = rayon;
    }

    @Override
    public double calculerPerimetre() { return 2 * Math.PI * rayon; }

    @Override
    public double calculerSurface() { return Math.PI * rayon * rayon; }

    @Override
    public void dessiner() {
        System.out.println("Dessin Cercle: Centre(" + centre.x + "," + centre.y + "), R=" + rayon + " " + toString());
    }
}
