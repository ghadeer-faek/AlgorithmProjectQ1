
import java.util.*;

public class Main1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.println("===== ENTER CITIES =====");

        int numberOfCities = readPositiveInt(sc, "Enter number of cities: ");

        ArrayList<City> cities = new ArrayList<>();

        for (int i = 0; i < numberOfCities; i++) {

            System.out.println("\nCity " + (i + 1));

            String name = readName(sc, "Enter city name: ", cities);
            int x = readInt(sc, "Enter X coordinate: ");
            int y = readInt(sc, "Enter Y coordinate: ");

            cities.add(new City(x, y, name));
        }


        System.out.println("\n===== CENTER SELECTION =====");

        int k = readIntInRange(
                sc, "Enter number of centers (k): ", 1, numberOfCities);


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

    

        System.out.println("\n===== DAMAGED CITIES =====");

        int damagedCount = readIntInRange(
                sc, "Enter number of damaged cities: ",
                0, numberOfCities);

        ArrayList<City> damagedCities = new ArrayList<>();

        System.out.println("\nAvailable Cities:");

        for (int i = 0; i < cities.size(); i++) {
            System.out.println((i + 1) + ". " + cities.get(i).name);
        }

        for (int i = 0; i < damagedCount; i++) {

            System.out.println("\nDamaged City " + (i + 1));

            int cityNumber = readIntInRange(
                    sc, "Choose city number: ", 1, numberOfCities);

            City selectedCity = cities.get(cityNumber - 1);

            if (damagedCities.contains(selectedCity)) {
                System.out.println("This city was already selected.");
                i--;
                continue;
            }

            damagedCities.add(selectedCity);


            selectedCity.beneficiaries =
                    readNonNegativeInt(sc, "Enter beneficiaries: ");

            selectedCity.importance =
                    readIntInRange(sc, "Enter importance (0-10): ", 0, 10);

            selectedCity.reqFood =
                    readNonNegativeInt(sc, "Enter required food: ");

            selectedCity.reqAmbulance =
                    readNonNegativeInt(sc, "Enter required ambulances: ");

            selectedCity.reqFuel =
                    readNonNegativeInt(sc, "Enter required fuel: ");

            selectedCity.reqMedicine =
                    readNonNegativeInt(sc, "Enter required medicine: ");
        }

        

        ArrayList<CityRequirement> requirements = new ArrayList<>();

        for (City city : damagedCities) {

            requirements.add(
                    new CityRequirement(
                            city,
                            city.reqAmbulance,
                            city.reqFuel,
                            city.reqMedicine,
                            city.reqFood,
                            city.beneficiaries,
                            city.importance));
        }



        System.out.println("\n===== DYNAMIC PROGRAMMING TSP =====");

        DynamicProgrammingTsp dp = new DynamicProgrammingTsp();

        Map<City, ArrayList<City>> centerMap =
                dp.findRoutes(damagedCities, bf);


        System.out.println("\n===== CENTER RESOURCES =====");

        Map<City, CenterResources> resourcesMap = new HashMap<>();

        for (City center : bf.getBestCenter()) {

            System.out.println("\nResources for Center: " + center.name);

            int food = readNonNegativeInt(sc, "Enter food: ");
            int ambulance = readNonNegativeInt(sc, "Enter ambulances: ");
            int fuel = readNonNegativeInt(sc, "Enter fuel: ");
            int medicine = readNonNegativeInt(sc, "Enter medicine: ");

            resourcesMap.put(
                    center,
                    new CenterResources(food, ambulance, fuel, medicine));
        }


        System.out.println("\n===== ADDITIONAL CENTERS =====");

        int extraCount = readNonNegativeInt(
                sc, "Enter number of additional centers: ");

        for (int i = 0; i < extraCount; i++) {

            System.out.println("\nAdditional Center " + (i + 1));

            String name = readName(sc, "Enter center name: ", cities);

            int x = readInt(sc, "Enter X coordinate: ");
            int y = readInt(sc, "Enter Y coordinate: ");

            City remoteCenter = new City(x, y, name);

            int food = readNonNegativeInt(sc, "Enter food: ");
            int ambulance = readNonNegativeInt(sc, "Enter ambulances: ");
            int fuel = readNonNegativeInt(sc, "Enter fuel: ");
            int medicine = readNonNegativeInt(sc, "Enter medicine: ");

            resourcesMap.put(
                    remoteCenter,
                    new CenterResources(food, ambulance, fuel, medicine));
        }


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

        sc.close();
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

    

    public static int readInt(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }


    public static int readPositiveInt(Scanner sc, String message) {

        int value;

        do {
            value = readInt(sc, message);

            if (value <= 0) {
                System.out.println("Value must be greater than zero.");
            }

        } while (value <= 0);

        return value;
    }

    

    public static int readNonNegativeInt(Scanner sc, String message) {

        int value;

        do {
            value = readInt(sc, message);

            if (value < 0) {
                System.out.println("Value cannot be negative.");
            }

        } while (value < 0);

        return value;
    }

    

    public static int readIntInRange(
            Scanner sc, String message, int min, int max) {

        int value;

        do {
            value = readInt(sc, message);

            if (value < min || value > max) {
                System.out.println(
                        "Enter a value between " + min + " and " + max);
            }

        } while (value < min || value > max);

        return value;
    }


    public static String readName(
            Scanner sc, String message, List<City> cities) {

        while (true) {

            System.out.print(message);

            String name = sc.nextLine().trim();

            if (name.isEmpty()) {
                System.out.println("Name cannot be empty.");
                continue;
            }

            boolean exists = false;

            for (City city : cities) {

                if (city.name.equalsIgnoreCase(name)) {
                    exists = true;
                    break;
                }
            }

            if (exists) {
                System.out.println("This name already exists.");
                continue;
            }

            return name;
        }
    }
}
