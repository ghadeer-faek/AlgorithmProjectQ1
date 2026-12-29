import java.util.ArrayList;
import java.util.Map;

public class BruteForceResources {
    public void generateForAllCenters(Map<City, ArrayList<City>> centerMap, Map<City, CenterResources> resourcesMap,
            ArrayList<CityRequirement> requirements) {

        for (Map.Entry<City, ArrayList<City>> entry : centerMap.entrySet()) {

            City center = entry.getKey();

            ArrayList<City> centerDamagedCities = entry.getValue();

            CenterResources resources = resourcesMap.get(center);

            ArrayList<City> selectedCities = new ArrayList<>();

            generateAndTest(
                    centerDamagedCities,
                    requirements,
                    0,
                    resources,
                    selectedCities);
        }
    }

    public void generateAndTest(ArrayList<City> cities, ArrayList<CityRequirement> requirements, int index,
            CenterResources resources, ArrayList<City> selectedCities) {

        if (index == cities.size()) {

            boolean valid = checkDistribution(
                    selectedCities, requirements, resources);

            printDistribution(selectedCities, valid);

            return;
        }

        City currentCity = cities.get(index);

        selectedCities.add(currentCity);

        generateAndTest(
                cities, requirements, index + 1,
                resources, selectedCities);

        selectedCities.remove(selectedCities.size() - 1);

        generateAndTest(
                cities, requirements, index + 1,
                resources, selectedCities);
    }

    public boolean checkDistribution(ArrayList<City> selectedCities, ArrayList<CityRequirement> requirements,
            CenterResources resources) {

        int totalAmbulance = 0;
        int totalFuel = 0;
        int totalMedicine = 0;
        int totalFood = 0;

        for (City city : selectedCities) {

            for (CityRequirement req : requirements) {

                if (req.getCity().equals(city)) {

                    totalAmbulance += req.getAmbulance();
                    totalFuel += req.getFuel();
                    totalMedicine += req.getMedicine();
                    totalFood += req.getFood();

                    break;
                }
            }
        }

        if (totalAmbulance <= resources.ambulance &&
                totalFuel <= resources.fuel &&
                totalMedicine <= resources.medicine &&
                totalFood <= resources.food) {

            return true;
        }

        return false;
    }

    public void printDistribution(
            ArrayList<City> selectedCities,
            boolean valid) {

        System.out.println("Selected Cities:");

        for (City city : selectedCities) {
            System.out.println(city.name);
        }

        if (valid) {
            System.out.println("Distribution: VALID");
        } else {
            System.out.println("Distribution: INVALID");
        }

        System.out.println("----------------------");
    }

}
