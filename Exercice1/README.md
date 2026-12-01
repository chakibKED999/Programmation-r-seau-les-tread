# Exercice 1 : Projet `Tp2Thread`

## Structure du projet Eclipse (`Tp2Thread`)
Conformément à l'énoncé :
- Projet Java nommé `Tp2Thread`
- Package par défaut `(default package)` contenant :
  - `PrintDemo.java`
  - `ThreadDemo.java`
  - `TestThread.java`

## Explication des étapes 5 et 6

### Avant synchronisation (Étape 5)
Dans la première version de `run()`, on appelle directement `PD.printCount()` sans bloc `synchronized` :
```java
public void run() {
    PD.printCount();
}
```
Comme `T1` et `T2` s'exécutent en parallèle sur le même objet `PD`, les affichages de `Counter   ---   5..1` des deux threads peuvent s'entrelacer de manière imprévisible.

### Après synchronisation (Étape 6)
En entourant l'appel à `PD.printCount()` par `synchronized (PD)` dans `ThreadDemo.run()` :
```java
public void run() {
    synchronized (PD) {
        System.out.println("--- " + threadName.trim() + " ---");
        PD.printCount();
        System.out.println("Thread " + threadName + "exiting.");
    }
}
```
Le premier thread qui obtient le verrou (moniteur) de l'objet partagé `PD` exécute tout le décompte de `5` à `1` sans être interrompu par l'autre thread. Le second thread attend la libération du verrou avant d'afficher à son tour ses résultats de manière séquentielle.

> **Remarque sur l'ordonnancement :** `synchronized (PD)` garantit l'exclusion mutuelle (les deux blocs ne sont jamais mélangés). Comme `T1.start()` est appelé avant `T2.start()`, `T1` acquiert généralement le verrou en premier, bien que l'ordonnanceur du système d'exploitation puisse parfois démarrer `T2` avant `T1`.

## Compilation et exécution (ligne de commande)
```powershell
cd "Exercice1/Tp2Thread"
mkdir bin -Force | Out-Null
javac -encoding UTF-8 -d bin src/*.java
java -cp bin TestThread
```
