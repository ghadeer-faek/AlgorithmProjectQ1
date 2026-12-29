
/**
 * BruteForceCenter
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class BruteForceCenter {
    int k;

    ArrayList<City> cities = new ArrayList<>();
    double bestTotal = Double.POSITIVE_INFINITY;
    ArrayList<City> bestCenter = new ArrayList<>();
    ArrayList<City> bestAssignment = new ArrayList<>();

    // al dala ele r7 nstad3eha
    public void findBestCenters(int k) {
        this.k = k;
        if (k <= 0 || k > cities.size()) {
            System.out.println("Invalid value to K");
            return;
        }
        ArrayList<City> currentCenter = new ArrayList<>();
        generateCombination(cities, k, 0, currentCenter);
    }

    public int getK() {
        return k;
    }

    // dalt toled al majmo3at
    public void generateCombination(ArrayList<City> cities, int k, int startIndex, ArrayList<City> currentCenter) {
        // shart al taoa8of
        if (currentCenter.size() == k) {
            evaluateCenters(currentCenter);
            return;
        }
        // 7ala8t ala5tear
        for (int i = startIndex; i <= cities.size() - (k - currentCenter.size()); i++) {
            // ka2en al madina ele r7 njarb ndefh llmrakz
            City city = cities.get(i);
            currentCenter.add(city);
            generateCombination(cities, k, i + 1, currentCenter);
            currentCenter.remove(currentCenter.size() - 1); // 7azef a5r 3nsr bel masfoa

        }

    }

    // dalt al ta8eem
    public void evaluateCenters(ArrayList<City> centers) {
        double currentTotal = 0;
        ArrayList<City> currentAssignment = new ArrayList<>();
        for (City city : cities) {
            double minDistance = Double.POSITIVE_INFINITY;
            City nearesCenter = null;
            for (City center : centers) {
                double distance = Math.sqrt(Math.pow(city.x - center.x, 2) + Math.pow(city.y - center.y, 2));
                if (distance < minDistance) {
                    minDistance = distance;
                    nearesCenter = center;
                }
            }
            currentTotal += minDistance;
            currentAssignment.add(nearesCenter);
        }
        if (currentTotal < bestTotal) {
            bestTotal = currentTotal;
            bestCenter = new ArrayList<>(centers);
            bestAssignment = new ArrayList<>(currentAssignment);
        }
    }

    public ArrayList<City> getBestAssignment() {
        return bestAssignment;
    }

    public ArrayList<City> getCities() {
        return cities;
    }

    public ArrayList<City> getBestCenter() {
        return bestCenter;
    }

    public Map<City, ArrayList<City>> groupCitiesByBestCenter() {
        Map<City, ArrayList<City>> map = new HashMap<>();

        // تهيئة مفاتيح المراكز المختارة
        for (City center : bestCenter) {
            map.putIfAbsent(center, new ArrayList<>());
        }

        int limit = Math.min(cities.size(), bestAssignment.size());
        for (int i = 0; i < limit; i++) {
            City city = cities.get(i);
            City assignedCenter = bestAssignment.get(i);
            if (assignedCenter != null) {
                map.computeIfAbsent(assignedCenter, k -> new ArrayList<>()).add(city);
            }
        }
        return map;
    }

}