# Exercice 2 : Framework de Traitement d'Image

## Design Patterns Appliqués

1.  **Strategy Pattern** : L'opération de filtrage est déléguée à l'interface `FilterStrategy`. Cela permet de changer d'algorithme de filtrage dynamiquement à l'exécution et de permettre à l'utilisateur de définir ses propres filtres sans modifier le framework.
2.  **Adapter Pattern** : Utilisé via `FilterAdapter` pour rendre la classe `ImplNonStandard` compatible avec l'interface `FilterStrategy` attendue par le framework.
3.  **Template Method Pattern** : La classe abstraite `Compressor` définit le squelette de l'algorithme de compression dans sa méthode `compresser()`, tandis que les détails des étapes (`part1`, `part2`) sont délégués aux sous-classes.

## Diagramme de Classes

```mermaid
classDiagram
    class ImageFramework {
        -FilterStrategy filterStrategy
        -Compressor compressor
        +setFilterStrategy(FilterStrategy)
        +setCompressor(Compressor)
        +processFilter(int[] data) int[]
        +processCompress(int[] data) int[]
    }

    class FilterStrategy {
        <<interface>>
        +filter(int[] data) int[]
    }

    class Compressor {
        <<abstract>>
        +compresser(int[] data) int[]
        #part1(int[] data)* int[]
        #part2(int[] data)* int[]
    }

    class FilterAdapter {
        -ImplNonStandard oldImpl
        +filter(int[] data) int[]
    }

    class ImplNonStandard {
        +appliquerFiltre(String, int[]) int[]
    }

    class DefaultFilter {
        +filter(int[] data) int[]
    }

    class MyCompressor {
        #part1(int[] data) int[]
        #part2(int[] data) int[]
    }

    FilterStrategy <|.. FilterAdapter
    FilterStrategy <|.. DefaultFilter
    Compressor <|-- MyCompressor
    FilterAdapter --> ImplNonStandard
    ImageFramework --> FilterStrategy
    ImageFramework --> Compressor
```

![Diagramme de Classes](../exerice%202.png)

## Utilisation de la Réflexion
L'application cliente utilise `Class.forName()` pour instancier dynamiquement les implémentations saisies par l'utilisateur, respectant ainsi la contrainte de ne pas connaître les classes d'implémentation à l'avance.
