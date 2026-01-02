package composite;

import java.util.ArrayList;
import java.util.List;

public class GroupeFigures extends Figure {
    private List<Figure> figures = new ArrayList<>();

    @Override
    public void dessiner() {
        System.out.println("Début d'un groupe de figures");
        for (Figure figure : figures) {
            figure.dessiner();
        }
        System.out.println("Fin d'un groupe de figures");
    }

    public void ajouter(Figure f) {
        figures.add(f);
    }

    public void supprimer(Figure f) {
        figures.remove(f);
    }
}
