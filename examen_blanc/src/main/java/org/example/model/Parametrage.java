package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class Parametrage {
    private int epaisseur;
    private String couleurContour;
    private String couleurRemplissage;
    private List<Figure> observers = new ArrayList<>();

    public void subscribe(Figure f) { observers.add(f); }
    public void unsubscribe(Figure f) { observers.remove(f); }

    public void setParams(int ep, String cC, String cR) {
        this.epaisseur = ep;
        this.couleurContour = cC;
        this.couleurRemplissage = cR;
        notifyObservers();
    }

    private void notifyObservers() {
        for (Figure f : observers) {
            f.update(epaisseur, couleurContour, couleurRemplissage);
        }
    }
}
