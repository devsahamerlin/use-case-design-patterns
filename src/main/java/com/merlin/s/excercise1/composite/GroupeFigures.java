package com.merlin.s.excercise1.composite;

import java.util.ArrayList;
import java.util.List;

public class GroupeFigures implements Figure {
    private List<Figure> figures = new ArrayList<>();

    public void ajouter(Figure f) { figures.add(f); }
    public void supprimer(Figure f) { figures.remove(f); }

    @Override
    public void dessiner() {
        System.out.println("Groupe {");
        for (Figure f : figures) {
            f.dessiner();
        }
        System.out.println("}");
    }
}
