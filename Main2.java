
import java.util.*;

public class Main2 {

    public static void main(String[] args) {

        ArrayList<City> cities = new ArrayList<>();

        City a = new City(0, 0, "A");
        City b = new City(2, 1, "B");
        City c = new City(4, 2, "C");
        City d = new City(6, 1, "D");
        City e = new City(8, 0, "E");
        City f = new City(3, 5, "F");

        cities.add(a);
        cities.add(b);
        cities.add(c);
        cities.add(d);
        cities.add(e);
        cities.add(f);

        int k = 2;

        BruteForceCenter bf = new BruteForceCenter();

        bf.cities = new ArrayList<>(cities);
        bf.findBestCenters(k);

        System.out.println("\n===== BRUTE FORCE =====");
        System.out.println("Selected Centers:");

        for (City center : bf.getBestCenter()) {
            System.out.println(center.name);
        }

        System.out.println("Total Distance: " + bf.bestTotal);

        System.out.println("\n===== DECREASE AND CONQUER =====");

        int[] chosen = new int[k];
        boolean[] used = new boolean[cities.size()];

        DecreaseAndConquer.choseCenter(
                cities, k, chosen, 0, used);

        System.out.println("Selected Centers:");

        for (int i = 0; i < k; i++) {
            System.out.println(cities.get(chosen[i]).name);
        }

        double realDistance =
                DecreaseAndConquer.getRealTotalDistance(cities, chosen);

        System.out.println("Total Distance: " + realDistance);


        ArrayList<City> damagedCities = new ArrayList<>();

        damagedCities.add(b);
        damagedCities.add(c);
        damagedCities.add(d);
        damagedCities.add(e);
        damagedCities.add(f);

        ArrayList<CityRequirement> requirements = new ArrayList<>();

        b.importance = 5;
        b.beneficiaries = 100;
        b.reqAmbulance = 1;
        b.reqFuel = 10;
        b.reqMedicine = 15;
        b.reqFood = 20;

        requirements.add(
                new CityRequirement(b, 1, 10, 15, 20, 100, 5));

        c.importance = 8;
        c.beneficiaries = 150;
        c.reqAmbulance = 2;
        c.reqFuel = 15;
        c.reqMedicine = 20;
        c.reqFood = 25;

        requirements.add(
                new CityRequirement(c, 2, 15, 20, 25, 150, 8));

        d.importance = 6;
        d.beneficiaries = 80;
        d.reqAmbulance = 1;
        d.reqFuel = 20;
        d.reqMedicine = 10;
        d.reqFood = 15;

        requirements.add(
                new CityRequirement(d, 1, 20, 10, 15, 80, 6));

        e.importance = 9;
        e.beneficiaries = 200;
        e.reqAmbulance = 2;
        e.reqFuel = 25;
        e.reqMedicine = 30;
        e.reqFood = 20;

        requirements.add(
                new CityRequirement(e, 2, 25, 30, 20, 200, 9));

        f.importance = 7;
        f.beneficiaries = 120;
        f.reqAmbulance = 1;
        f.reqFuel = 10;
        f.reqMedicine = 25;
        f.reqFood = 30;

        requirements.add(
                new CityRequirement(f, 1, 10, 25, 30, 120, 7));


        System.out.println("\n===== DYNAMIC PROGRAMMING TSP =====");

        DynamicProgrammingTsp dp = new DynamicProgrammingTsp();

        Map<City, ArrayList<City>> centerMap =
                dp.findRoutes(damagedCities, bf);


        Map<City, CenterResources> resourcesMap = new HashMap<>();

        for (City center : bf.getBestCenter()) {
            resourcesMap.put(
                    center,
                    new CenterResources(100, 3, 40, 40));
        }


        City remoteCenter = new City(10, 5, "Remote Center");

        resourcesMap.put(
                remoteCenter,
                new CenterResources(100, 5, 100, 100));

        System.out.println("\n===== BRUTE FORCE RESOURCES =====");

        BruteForceResources bruteForceResources =
                new BruteForceResources();

        bruteForceResources.generateForAllCenters(
                centerMap,
                copyResourcesMap(resourcesMap),
                requirements);

        System.out.println("\n===== BACKTRACKING RESOURCES =====");

        BacktrackingResources backtrackingResources =
                new BacktrackingResources();

        backtrackingResources.generateForAllCenters(
                centerMap,
                copyResourcesMap(resourcesMap));

        System.out.println("\n===== GREEDY RESOURCES =====");

        GreedyAllocator greedyAllocator = new GreedyAllocator();

        greedyAllocator.allocateFromMap(
                centerMap,
                copyResourcesMap(resourcesMap));

        System.out.println("\n===== DYNAMIC PROGRAMMING RESOURCES =====");

        DynamicProgrammingResources dynamicProgrammingResources =
                new DynamicProgrammingResources();

        List<City> unservedZones =
                dynamicProgrammingResources.allocateFromMap(
                        centerMap,
                        copyResourcesMap(resourcesMap));

        System.out.println("\nUnserved Cities After DP:");

        for (City zone : unservedZones) {
            System.out.println(zone.name);
        }


        System.out.println("\n===== REQUIREMENT FOUR =====");

        Map<City, City> extraAssignments =
                dynamicProgrammingResources.allocateUnservedZones(
                        unservedZones);

        if (extraAssignments.isEmpty()) {
            System.out.println("No additional cities could be served.");
        } else {
            for (Map.Entry<City, City> entry
                    : extraAssignments.entrySet()) {

                System.out.println(
                        entry.getKey().name
                        + " served by "
                        + entry.getValue().name);
            }
        }

        System.out.println("\nStill Unserved:");

        for (City zone : unservedZones) {
            if (!extraAssignments.containsKey(zone)) {
                System.out.println(zone.name);
            }
        }
    }

    public static Map<City, CenterResources> copyResourcesMap(
            Map<City, CenterResources> original) {

        Map<City, CenterResources> copy = new HashMap<>();

        for (Map.Entry<City, CenterResources> entry
                : original.entrySet()) {

            copy.put(entry.getKey(), entry.getValue().copy());
        }

        return copy;
    }
}
