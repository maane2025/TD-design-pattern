package org.example.service;

import org.example.model.Figure;

public class AddFigureCommand implements Command {
    private Dessin dessin;
    private Figure figure;

    public AddFigureCommand(Dessin dessin, Figure figure) {
        this.dessin = dessin;
        this.figure = figure;
    }

    @Override
    public void execute() {
        dessin.ajouter(figure);
    }

    @Override
    public void undo() {
        dessin.supprimer(figure);
    }
}
