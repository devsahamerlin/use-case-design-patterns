package com.merlin.s.excercise2.templatemethod;

public abstract class AbsCompression {
    public int[] compresser(int[] data) {
        System.out.println("   >> Début Compression");
        preTraitement();
        compressionEffective();
        System.out.println("   >> Fin Compression");
        return data;
    }
    protected abstract void preTraitement();
    protected abstract void compressionEffective();
}