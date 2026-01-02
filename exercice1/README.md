# Exercice 1 : Design Patterns

## 1. Figure (Cercle, Rectangle, Groupe) -> Pattern Composite
Une figure peut être soit une forme simple (Feuille) soit un groupe de formes (Composite).

![Pattern Composite](./Pattern%20Composite.png)

```mermaid
classDiagram
    class Figure {
        <<abstract>>
        +dessiner()*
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
        +ajouter(Figure f)
        +supprimer(Figure f)
    }
    Figure <|-- Cercle
    Figure <|-- Rectangle
    Figure <|-- GroupeFigures
    GroupeFigures "1" *-- "*" Figure
```

## 2. Algorithme variable + Instanciation -> Pattern Template Method & Factory Method
Le squelette est défini dans une classe de base, les parties variables dans les sous-classes. L'instanciation est déléguée à une fabrique.

![Pattern Template Method & Factory Method](./Pattern%20Template%20Method%20&%20Factory%20Method.png)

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
    PluginFactory ..> Plugin : instancie
```

## 3. Responsabilités supplémentaires -> Pattern Decorator
Ajouter des fonctionnalités avant/après `traitement()` sans modifier le code source.

![Pattern Decorator](./Pattern%20Decorator.png)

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
        #Composant composant
        +traitement()
    }
    class DecorateurConcret {
        +traitement()
    }
    Composant <|.. ComposantImpl
    Composant <|.. Decorateur
    Decorateur *-- Composant
    Decorateur <|-- DecorateurConcret
```

## 4. Notification de changement de score -> Pattern Observer
Couplage faible entre `Joueur` et les objets de l'environnement.

![Pattern Observer](./Pattern%20Observer.png)

```mermaid
classDiagram
    class Observateur {
        <<interface>>
        +update(int score)
    }
    class Joueur {
        -int score
        -List~Observateur~ observateurs
        +setScore(int s)
        +notifier()
    }
    class Couloir { +update(int s) }
    class Camera { +update(int s) }
    class Gardien { +update(int s) }
    
    Observateur <|.. Couloir
    Observateur <|.. Camera
    Observateur <|.. Gardien
    Joueur o-- Observateur
```
