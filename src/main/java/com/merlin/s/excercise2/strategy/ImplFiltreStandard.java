package com.merlin.s.excercise2.strategy;

import java.util.Arrays;

public class ImplFiltreStandard implements IFiltre {
    public int[] filter(int[] data) {
        System.out.println("   -> Application Filtre Standard (Ajout +10)");
        return Arrays.stream(data).map(i -> i + 10).toArray();
    }
}