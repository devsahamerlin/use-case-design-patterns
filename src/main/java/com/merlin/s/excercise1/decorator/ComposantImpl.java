package com.merlin.s.excercise1.decorator;

public class ComposantImpl implements Composant {
    @Override
    public void traitement() {
        System.out.println("   Traitement principal");
    }
}
