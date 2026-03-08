package com.merlin.s.excercise1.observer;

public class Camera implements Observateur {
    @Override
    public void actualiser(int s) {
        System.out.println("Caméra notifiée : Score " + s);
    }
}
