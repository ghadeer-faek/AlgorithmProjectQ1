import java.util.ArrayList;

public class DecreaseAndConquer {
    ArrayList<City> cities = new ArrayList<>();

    static double distanceSq(City a, City b) {
        double dx = a.x - b.x;
        double dy = a.y - b.y;
        return dx * dx + dy * dy;
    }

    static int findBestNextCenter(ArrayList<City> cities, int[] chosen, int count, boolean[] used) {

        int n = cities.size();
        int bestCity = -1;
        double bestSum = Double.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if (used[i] == true) {
                continue;
            }

            double sum = 0;
            for (int j = 0; j < n; j++) {
                double minDist = distanceSq(cities.get(j), cities.get(i));// sq t3ne square y3ne tarbe3

                for (int m = 0; m < count; m++) {
                    City existing = cities.get(chosen[m]);
                    double d = distanceSq(cities.get(j), existing);
                    if (d < minDist) {
                        minDist = d;
                    }
                }

                sum += minDist;
            }

            if (sum < bestSum) {
                bestSum = sum;
                bestCity = i;
            }
        }

        return bestCity;
    }

    static void choseCenter(ArrayList<City> cities, int k, int[] chosen,
            int count, boolean[] used) {

        int n = cities.size();

        if (count == 0 && (k <= 0 || k > n)) {
            System.out.println("Invalid value to K");
            return;
        }

        if (k == 0 || count == n) {
            return;
        }

        int bestCity = findBestNextCenter(cities, chosen, count, used);

        if (bestCity == -1) {
            return;
        }

        chosen[count] = bestCity;
        used[bestCity] = true;

        choseCenter(cities, k - 1, chosen, count + 1, used);
    }

    // hae l7sab almasafa
    static double getRealTotalDistance(ArrayList<City> cities, int[] chosen) {
        double totalDistance = 0;
        for (City city : cities) {
            double minDistance = Double.MAX_VALUE;
            for (int centerIndex : chosen) {
                City center = cities.get(centerIndex);
                double dist = Math.sqrt(Math.pow(city.x - center.x, 2) + Math.pow(city.y - center.y, 2));
                if (dist < minDistance) {
                    minDistance = dist;
                }
            }
            totalDistance += minDistance;
        }
        return totalDistance;
    }

}
