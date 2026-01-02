package org.example.strategy;

import org.example.model.Figure;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class StrategyA implements TraitementStrategy {
    @Override
    public void traiter(List<Figure> figures) {
        System.out.println("Exécution de l'algorithme de traitement A");
    }
}
