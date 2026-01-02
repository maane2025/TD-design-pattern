package org.example.service;

import org.example.model.Figure;
import org.example.strategy.TraitementStrategy;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class Dessin {
    private List<Figure> figures = new ArrayList<>();
    private TraitementStrategy strategy;

    public void ajouter(Figure f) { figures.add(f); }
    public void supprimer(Figure f) { figures.remove(f); }

    public void setStrategy(TraitementStrategy strategy) { this.strategy = strategy; }

    public void traiter() {
        if (strategy != null) strategy.traiter(figures);
    }

    public void afficher() {
        for (Figure f : figures) f.dessiner();
    }

    public void serialiser(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(figures);
        }
    }

    @SuppressWarnings("unchecked")
    public void deserialiser(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            this.figures = (List<Figure>) ois.readObject();
        }
    }
}
