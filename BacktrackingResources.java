
import java.util.ArrayList;
import java.util.Map;

public class BacktrackingResources {

    public void generateForAllCenters(
            Map<City, ArrayList<City>> centerMap,
            Map<City, CenterResources> resourcesMap) {

        for (Map.Entry<City, ArrayList<City>> entry : centerMap.entrySet()) {

            City center = entry.getKey();

            ArrayList<City> centerDamagedCities = entry.getValue();

            CenterResources resources = resourcesMap.get(center);

            ArrayList<City> selectedCities = new ArrayList<>();

            System.out.println("\nCenter: " + center.name);

            generateAndTest(
                    centerDamagedCities,
                    0,
                    resources.copy(),
                    selectedCities
            );
        }
    }

    public void generateAndTest(
            ArrayList<City> cities,
            int index,
            CenterResources resources,
            ArrayList<City> selectedCities) {

        if (index == cities.size()) {

            printDistribution(selectedCities);

            return;
        }

        City currentCity = cities.get(index);

        if (resources.canServe(currentCity)) {

            CenterResources remaining = resources.copy();

            remaining.deduct(currentCity);

            selectedCities.add(currentCity);

            generateAndTest(
                    cities,
                    index + 1,
                    remaining,
                    selectedCities
            );

            selectedCities.remove(selectedCities.size() - 1);
        }

        generateAndTest(
                cities,
                index + 1,
                resources,
                selectedCities
        );
    }

    public void printDistribution(ArrayList<City> selectedCities) {

        System.out.println("Selected Cities:");

        if (selectedCities.isEmpty()) {
            System.out.println("No cities selected.");
        }

        for (City city : selectedCities) {
            System.out.println(city.name);
        }

        System.out.println("Distribution: VALID");

        System.out.println("----------------------");
    }
}
