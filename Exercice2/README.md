# Exercice 2 : Synchronisation de l'affichage sur `System.out`

## 1. Comment doit-on faire pour éviter que les affichages des threads soient mélangés ?

Les deux threads partagent la même ressource critique : la sortie standard `System.out` (un objet unique de type `java.io.PrintStream`).

Comme chaque thread marque une pause de `100 ms` (`Thread.sleep(100)`) entre ses lignes, sans synchronisation le processeur alterne entre les deux threads et leurs lignes s'entrelacent.

Pour éviter ce mélange, il faut **protéger toute la séquence d'affichage (les 6 lignes) par un bloc `synchronized (System.out)`** dans la méthode `run()` de chacune des deux classes :
- Le premier thread qui entre dans le bloc acquiert le verrou (moniteur) de l'objet `System.out`.
- Il conserve ce verrou pendant toute sa boucle (y compris durant ses `Thread.sleep(100)`), empêchant l'autre thread d'entrer dans son propre bloc `synchronized (System.out)`.
- Une fois ses 6 lignes affichées, il sort du bloc et libère le verrou, permettant au second thread d'afficher ses 6 lignes d'un seul bloc.

> **Attention :** synchroniser chaque `println` individuellement (ce que `PrintStream` fait déjà en interne) ne suffirait pas, car le verrou serait relâché entre chaque ligne. C'est bien l'ensemble des 6 affichages qui doit être englobé dans `synchronized (System.out)`.

## 2. Code des classes

- `ThreadA.java` : implémente l'interface `Runnable`.
- `ThreadB.java` : hérite de la classe `Thread`.
- `TestEx2.java` : classe principale lançant les deux threads.

## Compilation et exécution
```powershell
cd Exercice2
mkdir bin -Force | Out-Null
javac -encoding UTF-8 -d bin *.java
java -cp bin TestEx2
```
