package org.example.model;

public class FigureFactory {
    public static Figure createCercle(int x, int y, double rayon) {
        return new Cercle(new Point(x, y), rayon);
    }

    public static Figure createRectangle(int x, int y, double l, double h) {
        return new Rectangle(new Point(x, y), l, h);
    }

    public static GroupeFigure createGroupe() {
        return new GroupeFigure();
    }
}
