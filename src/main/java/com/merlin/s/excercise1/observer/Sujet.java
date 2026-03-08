package com.merlin.s.excercise1.observer;

public interface Sujet {
    void enregistrerObs(Observateur o);
    void supprimerObs(Observateur o);
    void notifierObs();
}
