package com.merlin.s.excercise1.observer;

public class Couloir implements Observateur {
    @Override
    public void actualiser(int s) {
        System.out.println("Couloir notifié : Score " + s);
    }
}
