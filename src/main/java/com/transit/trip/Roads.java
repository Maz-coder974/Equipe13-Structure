package com.transit.trip;

import com.transit.graph.ShortestPath;
import com.transit.graph.ShortestPath.Step;
import com.transit.model.CityMap;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/**
 * Rouler sur le réseau routier (les Uber). Chaque tronçon coûte une minute simulée.
 */
public final class Roads {

    private Roads() {
    }

    // FAIT Q14 (★★★) : trouver la route par un parcours en largeur (BFS) au lieu de Dijkstra — voir docs/QUESTIONS.md
    /** Valeur du tableau des prédécesseurs pour un nœud pas encore atteint. */
    private static final int UNVISITED = -1;

    /** @return les nœuds de {@code from} à {@code to}, les deux inclus (le réseau est connexe) */
    public static List<Integer> fastestRoute(CityMap map, int from, int to) {
        return bfsRoute(map, from, to);
    }

    /** L'ancienne version de {@link #fastestRoute} (Dijkstra), gardée pour comparer avec le BFS. */
    public static List<Integer> dijkstraRoute(CityMap map, int from, int to) {
        return ShortestPath.find(List.of(from), n -> n == to, n -> steps(map, n)).orElseThrow().nodes();
    }

    /**
     * Parcours en largeur depuis {@code from}, arrêté dès que {@code to} est atteint. Tous les tronçons coûtent
     * une minute : le premier chemin trouvé a donc le moins de tronçons, comme celui de Dijkstra.
     * Un nœud est marqué dès qu'on l'ajoute à la file, pour ne jamais l'y mettre deux fois.
     *
     * @return les nœuds de {@code from} à {@code to}, les deux inclus
     */
    public static List<Integer> bfsRoute(CityMap map, int from, int to) {
        if (from == to) {
            return List.of(from);
        }
        int[] previous = new int[map.nodeCount()];
        Arrays.fill(previous, UNVISITED);
        previous[from] = from;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.addLast(from);
        while (!queue.isEmpty()) {
            int node = queue.pollFirst();
            for (int next : map.neighbors(node)) {
                if (previous[next] == UNVISITED) {
                    previous[next] = node;
                    if (next == to) {
                        return pathTo(previous, from, to);
                    }
                    queue.addLast(next);
                }
            }
        }
        throw new IllegalStateException("Aucune route de " + from + " à " + to);
    }

    /** Remonte les prédécesseurs depuis {@code to} jusqu'à {@code from}, puis inverse le chemin. */
    private static List<Integer> pathTo(int[] previous, int from, int to) {
        List<Integer> path = new ArrayList<>();
        for (int node = to; node != from; node = previous[node]) {
            path.add(node);
        }
        path.add(from);
        Collections.reverse(path);
        return path;
    }

    private static List<Step<Integer>> steps(CityMap map, int node) {
        List<Step<Integer>> steps = new ArrayList<>();
        for (int next : map.neighbors(node)) {
            steps.add(new Step<>(next, 1));
        }
        return steps;
    }
}
