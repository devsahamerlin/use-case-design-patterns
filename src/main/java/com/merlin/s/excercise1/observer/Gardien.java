package com.merlin.s.excercise1.observer;

public class Gardien implements Observateur {
    @Override
    public void actualiser(int s) {
        System.out.println("Gardien notifié : Score " + s);
    }
}
