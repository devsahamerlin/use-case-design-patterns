package com.merlin.s.excercise2.framework;

import com.merlin.s.excercise2.strategy.IFiltre;
import com.merlin.s.excercise2.templatemethod.AbsCompression;
import java.util.Arrays;
import java.util.Stack;

public class Framework {
    private int[] image;
    private IFiltre filtre;
    private AbsCompression compression;
    
    // Memento : Pile pour stocker l'historique des états
    private Stack<int[]> historique = new Stack<>();

    public void chargerImage(int[] img) {
        this.image = img;
        this.historique.clear();
    }

    public void setFiltre(IFiltre filtre) { this.filtre = filtre; }
    public void setCompression(AbsCompression compression) { this.compression = compression; }

    public void appliquerFiltre() {
        if (filtre != null && image != null) {
            sauvegarderEtat(); // Sauvegarde avant modification
            image = filtre.filter(image);
        }
    }

    public void compresserImage() {
        if (compression != null && image != null) {
            compression.compresser(image);
        }
    }

    // Méthode Undo
    public void undo() {
        if (!historique.isEmpty()) {
            image = historique.pop();
            System.out.println(">> Restauration de l'état précédent.");
        } else {
            System.out.println(">> Aucun état précédent à restaurer.");
        }
    }

    private void sauvegarderEtat() {
        // Important : Cloner le tableau pour sauvegarder une copie de l'état, pas la référence
        if (image != null) {
            historique.push(image.clone());
        }
    }

    public void afficherImage() {
        System.out.println("Image actuelle : " + Arrays.toString(image));
    }
}