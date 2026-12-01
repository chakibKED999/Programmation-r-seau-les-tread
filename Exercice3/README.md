# Exercice 3 : Producteur – Consommateur

## 1. Diagramme UML des classes de l'application

### Version 1 (héritage de `Thread`)

```mermaid
classDiagram
    class Thread {
        +start() void
        +run() void
        +sleep(long millis) void
        +join() void
    }

    class FileMessages {
        -Vector~String~ messages
        -String nom
        -int tailleMax
        +FileMessages(String nom, int tailleMax)
        +deposer(String message) void
        +retirer() String
    }

    class Producteur {
        -FileMessages file
        -int nombreMessages
        -int delai
        +Producteur(String nom, FileMessages file, int nombreMessages, int delai)
        +run() void
    }

    class Consommateur {
        -FileMessages file
        -int nombreMessages
        -int delai
        +Consommateur(String nom, FileMessages file, int nombreMessages, int delai)
        +run() void
    }

    class Distributeur {
        +main(String[] args)$ void
    }

    Thread <|-- Producteur
    Thread <|-- Consommateur
    Producteur --> FileMessages : depose dans
    Consommateur --> FileMessages : retire de
    Distributeur ..> FileMessages : cree
    Distributeur ..> Producteur : lance
    Distributeur ..> Consommateur : lance
```

### Version 2 et Version 3 (implémentation de `Runnable`)

```mermaid
classDiagram
    class Runnable {
        <<interface>>
        +run() void
    }

    class FileMessages {
        +String FIN$
        -Vector~String~ messages
        -String nom
        -int tailleMax
        +FileMessages(String nom, int tailleMax)
        +deposer(String message) void
        +retirer() String
    }

    class Producteur {
        -FileMessages file
        -int nombreMessages
        -int delai
        +Producteur(FileMessages file, int nombreMessages, int delai)
        +run() void
    }

    class Consommateur {
        -FileMessages file
        -int nombreMessages
        -int delai
        +Consommateur(FileMessages file, int delai)
        +run() void
    }

    class Distributeur {
        +main(String[] args)$ void
    }

    Runnable <|.. Producteur
    Runnable <|.. Consommateur
    Producteur --> FileMessages : depose dans
    Consommateur --> FileMessages : retire de
    Distributeur ..> FileMessages : cree N file(s)
    Distributeur ..> Producteur : cree X thread(s)
    Distributeur ..> Consommateur : cree Y thread(s)
```

---

## 2.1. Problème soulevé par l'interaction Production/Consommation sur l'objet unique « file de message » et solution en Java

### Problèmes posés
1. **Accès concurrent (condition de course / Race Condition) :**  
   Le `Producteur` (écriture) et le `Consommateur` (lecture/suppression) manipulent simultanément la même instance de `FileMessages` (et son `Vector`). Sans synchronisation, la vérification de l'état de la file (vide ou pleine) et la modification du contenu ne sont pas atomiques, ce qui peut entraîner des incohérences.
2. **Dépassement de capacité (file pleine) :**  
   Le consommateur étant plus lent (« feignant ») que le producteur, la file atteint sa capacité maximale `tailleMax`. Le producteur doit alors suspendre son exécution et attendre qu'une place soit libérée.
3. **Lecture dans une file vide :**  
   Si la file ne contient aucun message (au démarrage ou si le consommateur lit plus vite qu'un producteur), le consommateur ne doit pas tenter de retirer un élément inexistant ni faire une boucle d'attente active (*busy waiting*) qui consommerait du CPU inutilement.

### Solution en Java
On applique le modèle du **moniteur** de Java sur la ressource partagée (`FileMessages` encapsulant un `java.util.Vector<String>`) :
- **Exclusion mutuelle avec `synchronized` :**  
  Les méthodes `deposer(String)` et `retirer()` sont déclarées `synchronized`. Un seul thread à la fois peut exécuter une méthode synchronisée sur l'instance de `FileMessages`.
- **Mise en attente passive avec `wait()` dans une boucle `while` :**  
  - Dans `deposer()` : tant que `messages.size() == tailleMax`, le producteur appelle `wait()`, ce qui libère temporairement le verrou et met le thread en sommeil.
  - Dans `retirer()` : tant que `messages.isEmpty()`, le consommateur appelle `wait()`.
  - L'utilisation de `while` (et jamais `if`) garantit que la condition est toujours re-vérifiée au réveil du thread.
- **Réveil avec `notify()` / `notifyAll()` :**  
  - Après un dépôt ou un retrait réussi, le thread appelle `notify()` (dans V1/V2 avec 1 producteur et 1 consommateur) ou `notifyAll()` (indispensable dans V3 avec `X` producteurs et `Y` consommateurs pour éviter tout interblocage si un thread de la même catégorie est réveillé à tort).

---

## 2.2, 3 et 4. Organisation des versions

- **[Version1/](Version1/)** : `Producteur` et `Consommateur` héritent de `Thread` (code entièrement commenté) + `FileMessages` + `Distributeur`.
- **[Version2/](Version2/)** : `Producteur` et `Consommateur` implémentent `Runnable` + `FileMessages` + `Distributeur`.
- **[Version3/](Version3/)** : Généralisation **« N Files – X Producteurs – Y Consommateurs »** avec arrêt propre par message sentinelle `FIN` et synchronisation par `notifyAll()`.

### Compilation et exécution
```powershell
# Version 1
cd Exercice3/Version1
javac -encoding UTF-8 *.java
java Distributeur

# Version 2
cd ../Version2
javac -encoding UTF-8 *.java
java Distributeur

# Version 3 (par défaut N=2, X=3, Y=2 ou arguments personnalisés N X Y)
cd ../Version3
javac -encoding UTF-8 *.java
java Distributeur
java Distributeur 3 5 4
```
