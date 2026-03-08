package com.merlin.s.excercise2.templatemethod;

public class CompressionZip extends AbsCompression {
    protected void preTraitement() { System.out.println("      Pré-traitement ZIP..."); }
    protected void compressionEffective() { System.out.println("      Compression ZIP en cours..."); }
}