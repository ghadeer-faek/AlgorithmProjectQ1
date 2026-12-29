
import java.util.ArrayList;

 class Main {

    public static void main(String[] args) {

        // 1. إنشاء المدن
        ArrayList<City> cities = new ArrayList<>();

        cities.add(new City(0, 0, "A"));
        cities.add(new City(10, 5, "B"));
        cities.add(new City(20, 10, "C"));
        cities.add(new City(30, 5, "D"));
        cities.add(new City(40, 20, "E"));
        cities.add(new City(50, 10, "F"));
        cities.add(new City(60, 25, "G"));

        int k = 3;

        // 2. اختبار Brute Force
        BruteForceCenter bf = new BruteForceCenter();

        bf.cities = new ArrayList<>(cities);
        bf.findBestCenters(k);

        System.out.println("===== BRUTE FORCE =====");

        System.out.println("Selected Centers:");

        for (City center : bf.getBestCenter()) {
            System.out.println(center.name);
        }

        System.out.println("Total Distance: " + bf.bestTotal);


        // 3. اختبار Decrease and Conquer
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


        // 4. إنشاء كائن Dynamic Programming
        DynamicProgrammingTsp dp = new DynamicProgrammingTsp();


        // 5. اختبار أربع مدن متضررة
        System.out.println("\n===== DYNAMIC PROGRAMMING - 4 DAMAGED CITIES =====");

        ArrayList<City> damagedCities1 = new ArrayList<>();

        damagedCities1.add(cities.get(0)); // A
        damagedCities1.add(cities.get(2)); // C
        damagedCities1.add(cities.get(4)); // E
        damagedCities1.add(cities.get(6)); // G

        dp.findRoutes(damagedCities1, bf);


        // 6. اختبار خمس مدن متضررة
        System.out.println("\n===== DYNAMIC PROGRAMMING - 5 DAMAGED CITIES =====");

        ArrayList<City> damagedCities2 = new ArrayList<>();

        damagedCities2.add(cities.get(0)); // A
        damagedCities2.add(cities.get(1)); // B
        damagedCities2.add(cities.get(3)); // D
        damagedCities2.add(cities.get(4)); // E
        damagedCities2.add(cities.get(6)); // G

        dp.findRoutes(damagedCities2, bf);

    }
}
