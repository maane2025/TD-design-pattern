# Examen Blanc : Dessin & AOP

## 1. Justification des Design Patterns

- **Composite Pattern** : La classe `Figure` est la base. `Cercle` et `Rectangle` sont des feuilles. `GroupeFigure` est le composite qui peut contenir des `Figure` (feuilles ou autres groupes). Cela permet de traiter un groupe de la même manière qu'une figure simple.
- **Observer Pattern** : `Parametrage` est le sujet. Les `Figure` sont des observateurs. Quand le paramétrage change via `setParams()`, toutes les figures abonnées sont notifiées et mises à jour.
- **Strategy Pattern** : La classe `Dessin` possède une référence vers `TraitementStrategy`. On peut changer l'algorithme de traitement dynamiquement en injectant une implémentation différente (`StrategyA`, `StrategyB`, etc.).
- **Singleton** : Utilisé conceptuellement pour `SecurityService` pour gérer l'état de l'utilisateur connecté.
- **Factory Pattern** : La classe `FigureFactory` centralise la création des figures. Cela découple le client des classes concrètes.
- **Command Pattern** : Les opérations sur le dessin sont encapsulées dans des objets `Command` pour permettre l'extensibilité (ex: Undo/Redo).

## 2. Diagramme de Classes (Mermaid)

```mermaid
classDiagram
    class Figure {
        <<abstract>>
        -int epaisseur
        -String couleurContour
        -String couleurRemplissage
        +calculerPerimetre()*
        +calculerSurface()*
        +dessiner()*
        +update(ep, cC, cR)
    }
    class Cercle {
        -Point centre
        -double rayon
    }
    class Rectangle {
        -Point coin
        -double largeur
        -double hauteur
    }
    class GroupeFigure {
        -List~Figure~ figures
        +ajouter(Figure f)
        +supprimer(Figure f)
    }
    class Parametrage {
        -List~Figure~ observers
        +subscribe(Figure f)
        +setParams(ep, cC, cR)
        -notifyObservers()
    }
    class Dessin {
        -List~Figure~ figures
        -TraitementStrategy strategy
        +ajouter(Figure f)
        +traiter()
        +serialiser(String file)
    }
    class TraitementStrategy {
        <<interface>>
        +traiter(List~Figure~ figures)
    }

    Figure <|-- Cercle
    Figure <|-- Rectangle
    Figure <|-- GroupeFigure
    GroupeFigure "1" *-- "*" Figure
    Parametrage --> Figure : notifies
    Dessin "1" o-- "*" Figure
    Dessin --> TraitementStrategy
```

![Diagramme de Classes](./image.png)

## 3. Programmation Orientée Aspect (AOP)

- **Journalisation (LoggingAspect)** : Intercepte toutes les méthodes du package `org.example` pour logger le début, la fin et la durée d'exécution.
- **Sécurité (SecurityAspect)** : Vérifie le rôle de l'utilisateur avant l'exécution des méthodes de la classe `Dessin`. Si l'utilisateur n'a pas le rôle `ADMIN`, une `SecurityException` est levée.
