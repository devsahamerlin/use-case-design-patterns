package com.merlin.s.excercise2.adapter;

import java.util.Arrays;

public class ImplNonStandard {
    public int[] appliquerFiltre(String filterName, int[] data) {
        System.out.println("   -> Application Filtre Non Standard : " + filterName + " (Multiplication x2)");
        return Arrays.stream(data).map(i -> i * 2).toArray();
    }
}