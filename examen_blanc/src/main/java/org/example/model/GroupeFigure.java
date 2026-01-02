package org.example.model;

import java.util.ArrayList;
import java.util.List;

public class GroupeFigure extends Figure {
    private List<Figure> figures = new ArrayList<>();

    public void ajouter(Figure f) { figures.add(f); }
    public void supprimer(Figure f) { figures.remove(f); }

    @Override
    public double calculerPerimetre() {
        double total = 0;
        for (Figure f : figures) total += f.calculerPerimetre();
        return total;
    }

    @Override
    public double calculerSurface() {
        double total = 0;
        for (Figure f : figures) total += f.calculerSurface();
        return total;
    }

    @Override
    public void dessiner() {
        System.out.println("Début GroupeFigure " + toString());
        for (Figure f : figures) f.dessiner();
        System.out.println("Fin GroupeFigure");
    }

    @Override
    public void update(int epaisseur, String couleurContour, String couleurRemplissage) {
        super.update(epaisseur, couleurContour, couleurRemplissage);
        for (Figure f : figures) f.update(epaisseur, couleurContour, couleurRemplissage);
    }
    
    public List<Figure> getFigures() { return figures; }
}
