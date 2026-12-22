# <simulation-pool-close-and-try-catch>

**Trouvé par** Émile Tardif: — **Corrigé par** : Émile Tardif— **Commit de la correction** : …

## Symptôme
Ce qu'on voit (capture, message d'erreur, chiffre faux).

La compilation ne marchait pas, il y avait une gestion d'exeption avec ExecutorService ca allait mettre en danger en masquant les erreurs

## Étapes pour reproduire
1. Démarrer le projet
2. … Observer dans le terminal et regarder les exceptions dans run parralèle

## Résultat attendu / obtenu
-Attendu: le pool se ferme à l'arrêt<
-Obtenu: 

## Recherche
Comment vous avez trouvé la cause (points d'arrêt, historique Git, hypothèses écartées).

J'ai vérifier le fichier Simulation.java

## Cause
L'explication technique, avec la classe et la méthode.

Le pool threads était mal fermer et la gestion des erreurs était mauvaise

## Correction
Ce qui a changé et pourquoi ça règle la cause.

J'ai fermer le pool d'une facon simple

## Test de non-régression
Le nom du test, et ce qu'il vérifie.

CustomerTest.stayWhenNoBus, ca sert à vérifiée qu'un client qui n'a pas de bus attendent