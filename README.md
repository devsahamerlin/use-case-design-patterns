# Design patterns

## Cas d'application 1 :

Créer les diagrammes de classes en mentionnant les designs patterns appropriés pour les situations suivantes :

1. Une figure peut être soit un cercle, un rectangle ou un groupe de figures.
2. Un plugin contient une opération implémentant le squelette d'un algorithme dont deux parties (partie1 et partie2) sont variables. On voudrait laisser le développeur la possibilité d'implémenter les deux parties manquantes de cet algorithme et on voudrait aussi que l'application cliente puisse instancier une implémentation concrète du plugin sans connaitre sa classe d'implémentation.
3. On dispose d'un **composant** implémentant une interface qui définir une opération « *traitement()* ». On voudrait rattacher à ce composant des responsabilités supplémentaires sans modifier son code source. C'est-à-dire envelopper l'exécution de la méthode traitement par d'autres traitements avant et après son exécution.
4. On désire créer une classe **Joueur** ayant un état représenté par une variable score de type int. On voudrait que les objets de l'environnement du jeu (Couloir, Caméra et Gardien) soient informés à chaque fois que le score du joueur change tout en gardant un couplage faible entre la classe Joueur et les autres classes.


## Solutions Cas d'application 1

La solution pour le cas d'application 1, incluant les diagrammes de classes, la justification des patterns choisis, et la validation de l'implémentation via des tests unitaires.

---

## 1. Figure (Composite)

### Problème
> "Une figure peut être soit un cercle, un rectangle ou un groupe de figures."

### Solution : Pattern Composite
Ce pattern est approprié car nous avons une hiérarchie "tout-partie" où un groupe de figures doit être traité de la même manière qu'une figure individuelle (cercle, rectangle).

### Diagramme de Classes
```mermaid
classDiagram
    class Figure {
        <<interface>>
        +dessiner()
    }
    class Cercle {
        +dessiner()
    }
    class Rectangle {
        +dessiner()
    }
    class GroupeFigures {
        -List~Figure~ figures
        +dessiner()
        +ajouter(Figure)
        +supprimer(Figure)
    }
    Figure <|.. Cercle
    Figure <|.. Rectangle
    Figure <|.. GroupeFigures
    GroupeFigures o--> "*" Figure
```

### Validation de l'Implémentation
- **Interface Commune :** `Figure` définit l'opération `dessiner()`.
- **Feuilles :** `Cercle` et `Rectangle` implémentent `Figure`.
- **Composite :** `GroupeFigures` implémente `Figure` et contient une liste d'enfants `List<Figure>`.
- **Comportement :** La méthode `dessiner()` du groupe itère sur ses enfants.

### Test & Résultat
**Code :**
```java
GroupeFigures groupe = new GroupeFigures();
groupe.ajouter(new Cercle());
groupe.ajouter(new Rectangle());
groupe.dessiner();
```

**Sortie Console :**
```text
Groupe {
Dessiner un Cercle
Dessiner un Rectangle
}
```

![Résultat Composite](images/pattern-composite.png)

---

## 2. Plugin (Template Method & Factory)

### Problème
> "Un plugin contient une opération implémentant le squelette d'un algorithme dont deux parties (partie1 et partie2) sont variables... l'application cliente puisse instancier une implémentation concrète du plugin sans connaitre sa classe d'implémentation."

### Solution : Template Method + Factory
- **Template Method** : Définit le squelette de l'algorithme dans la classe abstraite `Plugin`.
- **Factory** : Permet l'instanciation découplée via `PluginFactory`.

### Diagramme de Classes
```mermaid
classDiagram
    class Plugin {
        <<abstract>>
        +operation()
        #partie1()*
        #partie2()*
    }
    class PluginImpl {
        #partie1()
        #partie2()
    }
    class PluginFactory {
        +createPlugin() Plugin
    }
    Plugin <|-- PluginImpl
    PluginFactory ..> Plugin : creates
    note for Plugin "operation() appelle partie1() et partie2()"
```

### Validation de l'Implémentation
- **Squelette :** `Plugin.operation()` appelle `partie1()` et `partie2()`.
- **Implémentation :** `PluginImpl` fournit le code concret.
- **Factory :** `PluginFactory.createPlugin()` retourne un `Plugin` sans exposer `PluginImpl`.

### Test & Résultat
**Code :**
```java
Plugin plugin = PluginFactory.createPlugin();
plugin.operation();
```

**Sortie Console :**
```text
>> Début Algorithme (Squelette)
   Exécution Partie 1
   Exécution Partie 2
>> Fin Algorithme
```

![Résultat Template Method](images/pattern-template-method.png)

---

## 3. Composant (Decorator)

### Problème
> "On dispose d'un composant... On voudrait rattacher à ce composant des responsabilités supplémentaires sans modifier son code source..."

### Solution : Pattern Decorator
Ce pattern permet d'ajouter des comportements dynamiquement en enveloppant l'objet original.

### Diagramme de Classes
```mermaid
classDiagram
    class Composant {
        <<interface>>
        +traitement()
    }
    class ComposantImpl {
        +traitement()
    }
    class Decorateur {
        <<abstract>>
        -Composant composant
        +traitement()
    }
    class DecorateurConcret {
        +traitement()
    }
    Composant <|.. ComposantImpl
    Composant <|.. Decorateur
    Decorateur o--> Composant
    Decorateur <|-- DecorateurConcret
```

### Validation de l'Implémentation
- **Interface :** `Composant` définit le contrat.
- **Décorateur :** `DecorateurConcret` ajoute des logs avant et après l'appel à `super.traitement()`.

### Test & Résultat
**Code :**
```java
Composant composant = new DecorateurConcret(new ComposantImpl());
composant.traitement();
```

**Sortie Console :**
```text
>> Avant traitement
   Traitement principal
>> Après traitement
```

![Résultat Decorator](images/pattern-decorator.png)

---

## 4. Joueur (Observer)

### Problème
> "On désire créer une classe Joueur... On voudrait que les objets de l'environnement du jeu (Couloir, Caméra et Gardien) soient informés à chaque fois que le score du joueur change..."

### Solution : Pattern Observer
Le pattern Observer notifie automatiquement les abonnés lors d'un changement d'état du sujet.

### Diagramme de Classes
```mermaid
classDiagram
    class Sujet {
        <<interface>>
        +enregistrerObs(Observateur)
        +supprimerObs(Observateur)
        +notifierObs()
    }
    class Observateur {
        <<interface>>
        +actualiser(int score)
    }
    class Joueur {
        -int score
        +setScore(int)
        +getScore()
    }
    class Couloir {
        +actualiser(int score)
    }
    class Camera {
        +actualiser(int score)
    }
    class Gardien {
        +actualiser(int score)
    }
    Sujet <|.. Joueur
    Observateur <|.. Couloir
    Observateur <|.. Camera
    Observateur <|.. Gardien
    Joueur o--> "*" Observateur
```

### Validation de l'Implémentation
- **Sujet :** `Joueur` implémente `Sujet` et gère une liste d'`Observateur`.
- **Notification :** `setScore()` appelle `notifierObs()`, qui appelle `actualiser()` sur chaque observateur.

### Test & Résultat
**Code :**
```java
Joueur joueur = new Joueur();
joueur.enregistrerObs(new Couloir());
joueur.enregistrerObs(new Camera());
joueur.enregistrerObs(new Gardien());
joueur.setScore(100);
```

**Sortie Console :**
```text
Couloir notifié : Score 100
Caméra notifiée : Score 100
Gardien notifié : Score 100
```

![Résultat Observer](images/pattern-observer.png)


## Cas d'application 2 :

On souhaite concevoir et développer un Framework qui permet d'effectuer des traitements sur une image. L'image étant représentée par un tableau d'entiers. Le Framework définit deux opérations principales :

- Une opération qui permet de filtrer l'image dont la signature est :
    - `public int[] filter (int [] data)`
- Une opération qui permet de compresser l'image dont la signature est :
    - `public int[] compresser (int [] data)`

Le Framework doit respecter les critères suivants :

- Il doit être fermé à la modification et ouvert à l'extension.
- L'opération de filtrage à effectuer peut évoluer dans le temps. Cela signifie que l'utilisateur de l'application peut, lui-même, définir de nouvelles implémentations de l'opération de filtrage.
- Au moment de l'exécution, on peut changer dynamiquement la version de l'implémentation de filtrage à appliquer à l'image.
- Permettre au Framework d'utiliser une ancienne implémentation (ImplNonStandard) d'une opération de filtrage dont la signature est :
    - `public int[] appliquerFiltre(String filterName, int[] data)`
- Pour l'opération de compression, on souhaite définir le squelette de l'algorithme de compression et déléguer les détails de cet algorithme aux sous classes.

### Questions :

1. Etablir un diagramme de classes de ce Framework en appliquant les design patterns appropriés.
2. Ecrire une implémentation Java de ce Framework.
3. Ecrire le code d'une application qui utilise ce Framework en permettant à l'utilisateur de saisir le nom des classes d'implémentation à utiliser pour effectuer les traitements.

---
## Solutions Cas d'application 2

La solution complète pour le Cas d'application 2, concernant le Framework de traitement d'image.

---

## 1. Filtrage (Strategy)

### Problème
> "Le Framework doit être fermé à la modification et ouvert à l'extension... L'opération de filtrage à effectuer peut évoluer... changer dynamiquement la version de l'implémentation..."

### Solution : Pattern Strategy
Ce pattern est approprié car il permet d'encapsuler chaque algorithme de filtrage dans une classe séparée implémentant une interface commune, rendant les algorithmes interchangeables indépendamment du client qui les utilise.

### Diagramme de Classes
```mermaid
classDiagram
    class Framework {
        -IFiltre filtre
        +setFiltre(IFiltre)
        +appliquerFiltre()
    }
    class IFiltre {
        <<interface>>
        +filter(int[]) int[]
    }
    class ImplFiltreStandard {
        +filter(int[]) int[]
    }
    class ImplFiltreA {
        +filter(int[]) int[]
    }
    
    Framework o--> IFiltre
    IFiltre <|.. ImplFiltreStandard
    IFiltre <|.. ImplFiltreA
```

![Chargement de l'image](images/chargement-images.png)

### Validation de l'Implémentation
- **Interface Stratégie :** `IFiltre` définit la méthode `filter(int[] data)`.
- **Stratégies Concrètes :** `ImplFiltreStandard` implémente l'algorithme de filtrage.
- **Contexte :** `Framework` possède une référence vers `IFiltre` et délègue le travail via `appliquerFiltre()`.

### Test & Résultat
**Code :**
```java
Framework framework = new Framework();
framework.chargerImage(new int[]{10, 20, 30, 40, 50});
framework.setFiltre(new ImplFiltreStandard());
framework.appliquerFiltre();
framework.afficherImage();
```

**Sortie Console :**
```text
--- Application Filtre Standard (+10) ---
Image filtrée : [20, 30, 40, 50, 60]
```

![Résultat Strategy](images/application-du-filtre-standard.png)

---

## 2. Ancienne Implémentation (Adapter)

### Problème
> "Permettre au Framework d'utiliser une ancienne implémentation (ImplNonStandard) d'une opération de filtrage dont la signature est : public int[] appliquerFiltre(String filterName, int[] data)"

### Solution : Pattern Adapter
L'adaptateur permet de rendre compatible l'interface de l'ancienne classe (`ImplNonStandard`) avec l'interface attendue par le framework (`IFiltre`).

### Diagramme de Classes
```mermaid
classDiagram
    class IFiltre {
        <<interface>>
        +filter(int[]) int[]
    }
    class AdapterFiltre {
        -ImplNonStandard adaptee
        +filter(int[]) int[]
    }
    class ImplNonStandard {
        +appliquerFiltre(String, int[]) int[]
    }
    
    IFiltre <|.. AdapterFiltre
    AdapterFiltre --> ImplNonStandard : utilise
```

### Validation de l'Implémentation
- **Adapté :** `ImplNonStandard` expose la méthode `appliquerFiltre(String, int[])`.
- **Adaptateur :** `AdapterFiltre` implémente `IFiltre` et appelle `adaptee.appliquerFiltre(...)` à l'intérieur de sa méthode `filter()`.

### Test & Résultat
**Code :**
```java
framework.setFiltre(new AdapterFiltre(new ImplNonStandard()));
framework.appliquerFiltre();
framework.afficherImage();
```

**Sortie Console :**
```text
--- Application Filtre Adapté (x2) ---
Ancienne Implémentation Filtre : Application de 'FiltreAdapté'
Image filtrée : [40, 60, 80, 100, 120]
```

![Résultat Adapter](images/application-du-filtre-adapter.png)

---

## 3. Compression (Template Method)

### Problème
> "Pour l'opération de compression, on souhaite définir le squelette de l'algorithme de compression et déléguer les détails de cet algorithme aux sous classes."

### Solution : Pattern Template Method
La classe abstraite définit la structure de l'algorithme (squelette) et laisse les sous-classes implémenter les étapes spécifiques.

### Diagramme de Classes
```mermaid
classDiagram
    class AbsCompression {
        <<abstract>>
        +compresser(int[]) int[]
        #preTraitement()*
        #compressionEffective()*
    }
    class CompressionZip {
        #preTraitement()
        #compressionEffective()
    }
    
    AbsCompression <|-- CompressionZip
    note for AbsCompression "compresser() appelle preTraitement() puis compressionEffective()"
```

### Validation de l'Implémentation
- **Squelette :** `AbsCompression` contient la méthode `compresser()` qui orchestre les appels.
- **Implémentation :** `CompressionZip` fournit le code concret pour les étapes abstraites.

### Test & Résultat
**Code :**
```java
framework.setCompression(new CompressionZip());
framework.compresserImage();
```

**Sortie Console :**
```text
--- Compression ---
>> Début Compression (Squelette)
   Pré-traitement ZIP...
   Compression effective ZIP...
>> Fin Compression
```

![Résultat Template Method](images/compression.png)

---

## 4. Undo (Memento)

### Problème
> "Permettre d'annuler les opérations de filtrage (Undo) pour revenir à l'état précédent de l'image."

### Solution : Pattern Memento
Le pattern Memento permet de capturer et d'externaliser l'état interne d'un objet sans violer l'encapsulation, afin que l'objet puisse être restauré à cet état plus tard. Ici, nous utilisons une version simplifiée où le `Framework` gère lui-même son historique via une pile (`Stack`).

### Diagramme de Classes
```mermaid
classDiagram
    class Framework {
        -int[] image
        -Stack~int[]~ historique
        +undo()
        -sauvegarderEtat()
    }
    note for Framework "sauvegarderEtat() empile une copie de l'image avant modification.\nundo() dépile l'état précédent."
```

### Validation de l'Implémentation
- **Sauvegarde :** Avant chaque modification (`appliquerFiltre`), l'état actuel de l'image est cloné et poussé dans la pile `historique`.
- **Restauration :** La méthode `undo()` dépile le dernier état et remplace l'image actuelle.

### Test & Résultat
**Code :**
```java
// Après avoir appliqué deux filtres
System.out.println("\n--- Annulation (Undo) ---");
framework.undo(); // Revient à l'état après le filtre standard
framework.afficherImage();

System.out.println("\n--- Annulation (Undo) ---");
framework.undo(); // Revient à l'état initial
framework.afficherImage();
```

**Sortie Console :**
```text
--- Annulation (Undo) ---
>> Restauration de l'état précédent.
Image actuelle : [20, 30, 40, 50, 60]

--- Annulation (Undo) ---
>> Restauration de l'état précédent.
Image actuelle : [10, 20, 30, 40, 50]
```

![Résultat Memento](images/annulation-undo.png)
