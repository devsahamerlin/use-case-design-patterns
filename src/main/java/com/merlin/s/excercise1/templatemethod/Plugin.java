package com.merlin.s.excercise1.templatemethod;

public abstract class Plugin {
    public final void operation() {
        System.out.println(">> Début Algorithme (Squelette)");
        partie1();
        partie2();
        System.out.println(">> Fin Algorithme");
    }
    protected abstract void partie1();
    protected abstract void partie2();
}