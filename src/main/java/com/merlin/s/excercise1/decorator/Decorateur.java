package com.merlin.s.excercise1.decorator;

public abstract class Decorateur implements Composant {
    private Composant composant;
    
    public Decorateur(Composant c) {
        this.composant = c;
    }
    
    public void traitement() {
        composant.traitement();
    }
}
