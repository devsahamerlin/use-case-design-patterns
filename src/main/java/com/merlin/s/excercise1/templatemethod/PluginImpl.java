package com.merlin.s.excercise1.templatemethod;

public class PluginImpl extends Plugin {
    @Override
    protected void partie1() {
        System.out.println("   Exécution Partie 1");
    }
    
    @Override
    protected void partie2() {
        System.out.println("   Exécution Partie 2");
    }
}
