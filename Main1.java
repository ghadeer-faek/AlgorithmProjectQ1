import java.util.*;

public class Main1 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<City> cities = new ArrayList<>();

        System.out.print("Enter number of cities: ");
        int n = input.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.println("\nCity " + (i + 1));

            System.out.print("Enter city name: ");
            String name = input.next();

            System.out.print("Enter X: ");
            int x = input.nextInt();

            System.out.print("Enter Y: ");
            int y = input.nextInt();

            cities.add(new City(x, y, name));
        }

        System.out.print("\nEnter number of centers (K): ");
        int k = input.nextInt();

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
                cities, k, chosen, 0, used
        );

        System.out.println("Selected Centers:");

        for (int i = 0; i < k; i++) {
            City center = cities.get(chosen[i]);
            System.out.println(center.name);
        }

        double realDistance =
                DecreaseAndConquer.getRealTotalDistance(cities, chosen);

        System.out.println("Total Distance: " + realDistance);

        Map<City, CenterResources> resourcesMap = new HashMap<>();

        System.out.println("\n===== ENTER CENTER RESOURCES =====");

        for (City center : bf.getBestCenter()) {

            System.out.println("\nResources for center: " + center.name);

            System.out.print("Ambulance: ");
            int ambulance = input.nextInt();

            System.out.print("Fuel: ");
            int fuel = input.nextInt();

            System.out.print("Medicine: ");
            int medicine = input.nextInt();

            System.out.print("Food: ");
            int food = input.nextInt();

            resourcesMap.put(
                    center,
                    new CenterResources(ambulance, fuel, medicine, food)
            );
        }

        ArrayList<City> damagedCities = new ArrayList<>();

        System.out.print("\nEnter number of damaged cities: ");
        int damagedCount = input.nextInt();

        System.out.println("Choose damaged cities by their numbers:");

        for (int i = 0; i < cities.size(); i++) {
            System.out.println((i + 1) + ". " + cities.get(i).name);
        }

        for (int i = 0; i < damagedCount; i++) {

            System.out.print("Enter city number: ");
            int cityNumber = input.nextInt();

            damagedCities.add(cities.get(cityNumber - 1));
        }

        ArrayList<CityRequirement> requirements = new ArrayList<>();

        System.out.println("\n===== ENTER CITY REQUIREMENTS =====");

        for (City city : damagedCities) {

            System.out.println("\nRequirements for city: " + city.name);

            System.out.print("Ambulance: ");
            int ambulance = input.nextInt();

            System.out.print("Fuel: ");
            int fuel = input.nextInt();

            System.out.print("Medicine: ");
            int medicine = input.nextInt();

            System.out.print("Food: ");
            int food = input.nextInt();

            System.out.print("Number of beneficiaries: ");
            int beneficiaries = input.nextInt();

            System.out.print("Importance: ");
            int importance = input.nextInt();

            city.importance = importance;
            city.reqAmbulance = ambulance;
            city.reqFuel = fuel;
            city.reqMedicine = medicine;
            city.reqFood = food;

            requirements.add(new CityRequirement(
                    city, ambulance, fuel, medicine,
                    food, beneficiaries, importance
            ));
        }

        System.out.println("\n===== DYNAMIC PROGRAMMING =====");

        DynamicProgrammingTsp dp = new DynamicProgrammingTsp();

        Map<City, ArrayList<City>> centerMap =
                dp.findRoutes(damagedCities, bf);

        System.out.println("\n===== BRUTE FORCE RESOURCES =====");

        BruteForceResources bruteForceResources =
                new BruteForceResources();

        bruteForceResources.generateForAllCenters(
                centerMap,
                resourcesMap,
                requirements
        );

        System.out.println("\n===== GREEDY RESOURCES =====");

        GreedyAllocator greedyAllocator = new GreedyAllocator();

        greedyAllocator.allocateFromMap(
                centerMap,
                resourcesMap
        );

        input.close();
    }
}
