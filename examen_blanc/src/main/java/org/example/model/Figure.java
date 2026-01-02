package org.example.model;

import java.io.Serializable;

public abstract class Figure implements Serializable {
    protected int epaisseur;
    protected String couleurContour;
    protected String couleurRemplissage;

    public abstract double calculerPerimetre();
    public abstract double calculerSurface();
    public abstract void dessiner();

    public void update(int epaisseur, String couleurContour, String couleurRemplissage) {
        this.epaisseur = epaisseur;
        this.couleurContour = couleurContour;
        this.couleurRemplissage = couleurRemplissage;
    }

    @Override
    public String toString() {
        return "Figure [epaisseur=" + epaisseur + ", contour=" + couleurContour + ", remplissage=" + couleurRemplissage + "]";
    }
}
