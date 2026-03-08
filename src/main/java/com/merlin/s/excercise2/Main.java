package com.merlin.s.excercise2;

import com.merlin.s.excercise2.adapter.*;
import com.merlin.s.excercise2.framework.*;
import com.merlin.s.excercise2.strategy.*;
import com.merlin.s.excercise2.templatemethod.*;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Framework Traitement Image avec Undo (Memento) ===");
        
        Framework framework = new Framework();
        int[] imageInitiale = {10, 20, 30, 40, 50};
        
        System.out.println("--- Chargement Image ---");
        framework.chargerImage(imageInitiale);
        framework.afficherImage();

        // 1. Application Filtre Standard
        System.out.println("\n--- Application Filtre Standard (+10) ---");
        framework.setFiltre(new ImplFiltreStandard());
        framework.appliquerFiltre();
        framework.afficherImage();

        // 2. Application Filtre Adapté
        System.out.println("\n--- Application Filtre Adapté (x2) ---");
        framework.setFiltre(new AdapterFiltre(new ImplNonStandard()));
        framework.appliquerFiltre();
        framework.afficherImage();

        // 3. Test Undo 1
        System.out.println("\n--- Annulation (Undo) ---");
        framework.undo(); // Revient à l'état après le filtre standard
        framework.afficherImage();

        // 4. Test Undo 2
        System.out.println("\n--- Annulation (Undo) ---");
        framework.undo(); // Revient à l'état initial
        framework.afficherImage();

        // 5. Compression
        System.out.println("\n--- Compression ---");
        framework.setCompression(new CompressionZip());
        framework.compresserImage();
    }
}