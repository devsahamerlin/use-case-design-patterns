package com.merlin.s.excercise2.adapter;

import com.merlin.s.excercise2.strategy.IFiltre;

public class AdapterFiltre implements IFiltre {
    private ImplNonStandard adaptee;

    public AdapterFiltre(ImplNonStandard adaptee) {
        this.adaptee = adaptee;
    }

    @Override
    public int[] filter(int[] data) {
        return adaptee.appliquerFiltre("Adaptateur", data);
    }
}