package com.transit.trip;

import com.transit.model.CityMap;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class ServiceArea {

    public static final int LIMIT_OF_HOPS = 10;

    private final int hubLimitId, maximumHop, interCount;
    private final int[] distance;

    public ServiceArea(CityMap cityMap, int maximumHop) {
        this.maximumHop = maximumHop;
        this.hubLimitId = mostPeopleStop(cityMap);
        if (hubLimitId < 0) {
            this.distance = new int[0];
            this.interCount = 0;
            return;
        }
        this.distance = distancesFrom(cityMap, hubLimitId);
        this.interCount = interactionCount(cityMap, distance, maximumHop);
    }

    public static int[] distancesFrom(CityMap cityMap, int start) {
        int n = cityMap.nodeCount();
        int[] distanceLength = new int[n];
        Arrays.fill(distanceLength, -1);
        if (start < 0 || start >= n) {
            return distanceLength;
        }

        Deque<Integer> queue = new ArrayDeque<>();
        distanceLength[start] = 0;
        queue.addLast(start);

        while (!queue.isEmpty()) {
            int curr = queue.pollFirst();
            int nextDistanceLength = distanceLength[curr] + 1;

            for (int neighbor : cityMap.neighbors(curr)) {
                if (distanceLength[neighbor] == -1) {
                    distanceLength[neighbor] = nextDistanceLength;
                    queue.addLast(neighbor);
                }
            }
        }
        return distanceLength;
    }

    public static int mostPeopleStop(CityMap cityMap) {
        int firstPersonId = -1;
        int firstPersonLines = -1;
        for (int id : cityMap.intersectionIds()) {
            if (!cityMap.isStop(id)) {
                continue;
            }

            int count = cityMap.linesAt(id).size();
            if (count > firstPersonLines) {
                firstPersonLines = count;
                firstPersonId = id;
            }
        }
        return firstPersonId;
    }

    public static int interactionCount(CityMap cityMap, int[] dist, int maximumHop) {
        int count = 0;

        for (int id : cityMap.intersectionIds()) {
            if (id < 0 || id >= dist.length) {
                continue;
            }

            int d = dist[id];
            if (d >= 0 && d <= maximumHop) {
                count++;
            }
        }
        return count;
    }

    public boolean contains(int nodeId) {
        return nodeId >= 0 && nodeId < distance.length
                && distance[nodeId] >= 0 && distance[nodeId] <= maximumHop;
    }

    public String summaryText() {
        if (hubLimitId < 0) {
            return "Place de " + maximumHop + " min : zéro arrêt";
        }
        return "Zone de " + maximumHop + " min dans les environs " + hubLimitId + " : " + interCount + " intersections";
    }
}