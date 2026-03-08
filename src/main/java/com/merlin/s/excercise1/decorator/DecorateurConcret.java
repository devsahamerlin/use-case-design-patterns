package com.merlin.s.excercise1.decorator;

public class DecorateurConcret extends Decorateur {
    public DecorateurConcret(Composant c) {
        super(c);
    }
    
    @Override
    public void traitement() {
        System.out.println(">> Avant traitement");
        super.traitement();
        System.out.println(">> Après traitement");
    }
}
