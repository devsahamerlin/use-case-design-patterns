package com.merlin.s.excercise1;

import com.merlin.s.excercise1.composite.*;
import com.merlin.s.excercise1.decorator.Composant;
import com.merlin.s.excercise1.decorator.ComposantImpl;
import com.merlin.s.excercise1.decorator.DecorateurConcret;
import com.merlin.s.excercise1.observer.Camera;
import com.merlin.s.excercise1.observer.Couloir;
import com.merlin.s.excercise1.observer.Gardien;
import com.merlin.s.excercise1.observer.Joueur;
import com.merlin.s.excercise1.templatemethod.*;

public class Main {

    public static void main(String[] args) {
        // 1. Test Composite (Figure)
        System.out.println("--- 1. Pattern Composite ---");
        GroupeFigures groupe = new GroupeFigures();
        groupe.ajouter(new Cercle());
        groupe.ajouter(new Rectangle());
        groupe.dessiner();

        // 2. Test Template Method (Plugin), Utilisation de la Factory pour ne pas dépendre de PluginImpl
        System.out.println("\n--- 2. Pattern Template Method ---");
        Plugin plugin = PluginFactory.createPlugin();
        plugin.operation();

        // 3. Test Decorator (Composant)
        System.out.println("\n--- 3. Pattern Decorator ---");
        Composant composant = new DecorateurConcret(new ComposantImpl());
        composant.traitement();

        // 4. Test Observer (Joueur)
        System.out.println("\n--- 4. Pattern Observer ---");
        Joueur joueur = new Joueur();
        joueur.enregistrerObs(new Couloir());
        joueur.enregistrerObs(new Camera());
        joueur.enregistrerObs(new Gardien());
        joueur.setScore(100);
    }
}
