# Cache `HashMap` non thread-safe dans `TripPlanner` (Q7)

**Trouvé par** : Ayoub — **Corrigé par** : Ayoub — **Commit de la correction** : *(voir `git log -n 1 -- docs/bugs/tripplanner-cache-non-thread-safe.md`)*

## Symptôme
Lorsque plusieurs threads appellent `TripPlanner.planByBus(origin, destination)` en même temps, la méthode échoue en lançant `java.util.ConcurrentModificationException` :

```text
Erreurs concurrentes dans planByBus : [java.util.ConcurrentModificationException, ...] (7 threads sur 8)
```

## Étapes pour reproduire
1. Construire un `TripPlanner` sur la ville par défaut (`TestMaps.defaultCity()`, `TRANSFER_MINUTES = 5`).
2. Lancer 8 threads simultanés (synchronisés avec `CountDownLatch`) qui appellent `planner.planByBus(origin, destination)` sur toutes les paires d'arrêts.
3. Exécuter `mvn test -Dtest=TripPlannerTest` avant la correction.

## Résultat attendu / obtenu
- **Attendu** : aucune exception, car la Javadoc de `TripPlanner` garantit : *« on peut l'appeler depuis n'importe quel thread »*.
- **Obtenu** : `TripPlannerTest.planByBusIsThreadSafeAcrossConcurrentCalls` échoue avec 7 `java.util.ConcurrentModificationException` dans la liste `failures`.

## Recherche
En relisant les changements de l'équipe (`git show b6f7c93 -- src/`), le cache ajouté pour la question Q7 dans `TripPlanner.java` utilisait une `HashMap` alors que la Javadoc de la classe promet un usage thread-safe depuis plusieurs threads. L'appel concurrent à `routeCache.computeIfAbsent(...)` déclenche immédiatement l'erreur de modification concurrente de `HashMap`.

## Cause
Dans `src/main/java/com/transit/trip/TripPlanner.java`, le champ `routeCache` (ajouté en Q7 dans le commit `b6f7c93`) était une `HashMap<StopPair, List<BusRide>>`. `HashMap` n'est pas thread-safe : lorsque plusieurs threads exécutent `computeIfAbsent` en même temps et modifient la structure interne de la table, `HashMap` lève `ConcurrentModificationException` (et risque même de corrompre ses listes internes).

## Correction
Dans `src/main/java/com/transit/trip/TripPlanner.java` :
- Remplacement de `new HashMap<>()` par `new ConcurrentHashMap<>()` pour `routeCache`.
- Mise à jour de la Javadoc et des commentaires de `TripPlanner` pour refléter que le cache est thread-safe.

`ConcurrentHashMap.computeIfAbsent` gère les accès et insertions concurrents sans exception ni corruption, et `findRoute` n'appelle pas `planByBus` récursivement (aucun risque d'interblocage).

## Test de non-régression
`TripPlannerTest.planByBusIsThreadSafeAcrossConcurrentCalls` (dans `src/test/java/com/transit/trip/TripPlannerTest.java`) : lance 8 threads simultanés sur toutes les paires d'arrêts de `TestMaps.defaultCity()` et vérifie qu'aucune exception n'est levée. Le test était **rouge** avant la correction (7 `ConcurrentModificationException`) et est **vert** après (`mvn test` : 65 / 65 tests réussis).
