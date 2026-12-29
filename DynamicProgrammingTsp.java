import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class DynamicProgrammingTsp {

    double findRoutesRecursive(Map<City, ArrayList<City>> centerMap, ArrayList<City> bestCenters, int k,
            ArrayList<RouteResult> allResults) {
        if (k == 0) {
            return 0;
        }
        City center = bestCenters.get(k - 1);
        ArrayList<City> centerDamagedCities = centerMap.getOrDefault(center, new ArrayList<>());

        RouteResult result = findShortestRoute(center, centerDamagedCities);
        allResults.add(result);
        double remainingDistance = findRoutesRecursive(centerMap, bestCenters, k - 1, allResults);

        return result.getDistance() + remainingDistance;
    }

    public Map<City, ArrayList<City>> findRoutes(ArrayList<City> damagedCities, BruteForceCenter bruteForce) {

        ArrayList<City> bestAssignment = bruteForce.getBestAssignment();
        ArrayList<City> cities = bruteForce.getCities();
        ArrayList<City> bestCenters = bruteForce.getBestCenter();

        Map<City, ArrayList<City>> centerMap = new HashMap<>();
        for (City center : bestCenters) {
            centerMap.putIfAbsent(center, new ArrayList<>());
        }

        for (City damagedCity : damagedCities) {
            for (int i = 0; i < cities.size(); i++) {
                if (damagedCity == cities.get(i)) {
                    City assignedCenter = bestAssignment.get(i);
                    if (assignedCenter != null) {
                        centerMap.computeIfAbsent(assignedCenter, x -> new ArrayList<>()).add(damagedCity);
                    }
                    break;
                }
            }
        }

        ArrayList<RouteResult> allResults = new ArrayList<>();
        double totalDistance = findRoutesRecursive(centerMap, bestCenters, bestCenters.size(), allResults);

        for (int i = 0; i < allResults.size(); i++) {
            RouteResult result = allResults.get(i);

            System.out.println("Route " + (i + 1));
            for (City city : result.getRoute()) {
                System.out.print(city.name + " -> ");
            }
            System.out.println();
            System.out.println("Distance: " + result.getDistance());
        }
        System.out.println("Total Distance of All Routes: " + totalDistance);

        return centerMap;
    }

    public RouteResult findShortestRoute(City center, ArrayList<City> centerDamagedCities) {
        // نفس الكود الأصلي دون تغيير
        int n = centerDamagedCities.size();

        if (n == 0) {
            ArrayList<City> route = new ArrayList<>();
            route.add(center);
            return new RouteResult(route, 0);
        }

        double[][] distances = new double[n + 1][n + 1];
        for (int i = 0; i <= n; i++) {
            City from = (i == 0) ? center : centerDamagedCities.get(i - 1);
            for (int j = 0; j <= n; j++) {
                City to = (j == 0) ? center : centerDamagedCities.get(j - 1);
                double dx = from.x - to.x;
                double dy = from.y - to.y;
                distances[i][j] = Math.sqrt(dx * dx + dy * dy);
            }
        }

        int totalMasks = 1 << n;
        double[][] dp = new double[totalMasks][n];
        int[][] parent = new int[totalMasks][n];

        for (int mask = 0; mask < totalMasks; mask++) {
            for (int last = 0; last < n; last++) {
                dp[mask][last] = Double.POSITIVE_INFINITY;
                parent[mask][last] = -1;
            }
        }

        for (int i = 0; i < n; i++) {
            dp[1 << i][i] = distances[0][i + 1];
        }

        for (int mask = 1; mask < totalMasks; mask++) {
            for (int last = 0; last < n; last++) {
                if ((mask & (1 << last)) == 0) {
                    continue;
                }
                int prevMask = mask ^ (1 << last);
                if (prevMask == 0) {
                    continue;
                }
                for (int prev = 0; prev < n; prev++) {
                    if ((prevMask & (1 << prev)) != 0) {
                        double currentDistance = dp[prevMask][prev] + distances[prev + 1][last + 1];
                        if (currentDistance < dp[mask][last]) {
                            dp[mask][last] = currentDistance;
                            parent[mask][last] = prev;
                        }
                    }
                }
            }
        }

        int allVisited = totalMasks - 1;
        double bestDistance = Double.POSITIVE_INFINITY;
        int bestLast = -1;
        for (int i = 0; i < n; i++) {
            if (dp[allVisited][i] < bestDistance) {
                bestDistance = dp[allVisited][i];
                bestLast = i;
            }
        }

        ArrayList<City> reversedRoute = new ArrayList<>();
        int mask = allVisited;
        int last = bestLast;
        while (last != -1) {
            reversedRoute.add(centerDamagedCities.get(last));
            int previous = parent[mask][last];
            mask = mask ^ (1 << last);
            last = previous;
        }

        Collections.reverse(reversedRoute);

        ArrayList<City> route = new ArrayList<>();
        route.add(center);
        route.addAll(reversedRoute);

        return new RouteResult(route, bestDistance);
    }
}