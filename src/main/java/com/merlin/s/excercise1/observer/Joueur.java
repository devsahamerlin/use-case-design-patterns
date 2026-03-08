package com.merlin.s.excercise1.observer;

import java.util.ArrayList;
import java.util.List;

public class Joueur implements Sujet {
    private int score;
    private List<Observateur> observateurs = new ArrayList<>();

    @Override
    public void enregistrerObs(Observateur o) { observateurs.add(o); }

    @Override
    public void supprimerObs(Observateur o) { observateurs.remove(o); }

    public void setScore(int score) {
        this.score = score;
        notifierObs();
    }

    public int getScore() {
        return score;
    }

    @Override
    public void notifierObs() {
        for (Observateur o : observateurs) {
            o.actualiser(this.score);
        }
    }
}
