# TP2 : Les Threads en Java (`Prog Rés`)

Ce répertoire contient l'ensemble du TP2 organisé par exercice selon l'énoncé [Tp2 thread.pdf](Tp2%20thread.pdf).

## Organisation des dossiers

- **[Exercice1/](Exercice1/)** : Projet Eclipse `Tp2Thread` (`PrintDemo`, `ThreadDemo`, `TestThread`) avec synchronisation séquentielle de `T1` et `T2`.
- **[Exercice2/](Exercice2/)** : Threads `ThreadA` (`Runnable`) et `ThreadB` (`Thread`) synchronisés sur `System.out`, avec réponse théorique à la question 1.
- **[Exercice3/](Exercice3/)** : Modèle Producteur – Consommateur avec `java.util.Vector`, `synchronized`, `wait()`, `notify()`/`notifyAll()` :
  - Diagramme UML et réponses théoriques dans [Exercice3/README.md](Exercice3/README.md)
  - [Exercice3/Version1/](Exercice3/Version1/) : Héritage de `Thread` (avec [commande.txt](Exercice3/Version1/commande.txt))
  - [Exercice3/Version2/](Exercice3/Version2/) : Implémentation de `Runnable` (avec [commande.txt](Exercice3/Version2/commande.txt))
  - [Exercice3/Version3/](Exercice3/Version3/) : Généralisation « N Files – X Producteurs – Y Consommateurs » (avec [commande.txt](Exercice3/Version3/commande.txt))
