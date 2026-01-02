package org.example.strategy;

import org.example.model.Figure;
import java.util.List;

public interface TraitementStrategy {
    void traiter(List<Figure> figures);
}
