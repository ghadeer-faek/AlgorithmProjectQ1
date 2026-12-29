
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class GreedyAllocator {

    public Result allocateForCenter(
            City center,
            CenterResources resources,
            List<City> assignedZones) {

        if (center == null || resources == null
                || assignedZones == null || assignedZones.isEmpty()) {

            System.out.println("No resources or assigned cities.");
            return new Result(0, 0, new ArrayList<>());
        }

        System.out.println("\nCenter: " + center.name);

        CenterResources remaining = resources.copy();

        List<City> sortedZones = new ArrayList<>(assignedZones);

        sortedZones.sort(
                Comparator.comparingInt((City z) -> z.importance).reversed()
                        .thenComparing(z -> z.name)
        );

        int totalBeneficiaries = 0;
        int totalImportance = 0;

        List<City> servedZones = new ArrayList<>();

        System.out.println("Assigned Cities:");

        for (City zone : sortedZones) {

            if (remaining.canServe(zone)) {

                remaining.deduct(zone);

                totalBeneficiaries += zone.beneficiaries;
                totalImportance += zone.importance;

                servedZones.add(zone);

                System.out.println(zone.name
                        + " - Served - Importance: " + zone.importance);

            } else {

                System.out.println(zone.name
                        + " - Not Served - Importance: " + zone.importance);
            }
        }

        System.out.println("Total Beneficiaries: " + totalBeneficiaries);
        System.out.println("Total Importance Served: " + totalImportance);

        return new Result(
                totalBeneficiaries,
                totalImportance,
                servedZones
        );
    }

    public List<City> allocateFromMap(
            Map<City, ArrayList<City>> centerMap,
            Map<City, CenterResources> centerResourcesMap) {

        List<City> unservedZones = new ArrayList<>();

        if (centerMap == null || centerMap.isEmpty()) {
            return unservedZones;
        }

        for (Map.Entry<City, ArrayList<City>> entry : centerMap.entrySet()) {

            City center = entry.getKey();
            ArrayList<City> zones = entry.getValue();

            CenterResources resources = (centerResourcesMap != null)
                    ? centerResourcesMap.get(center)
                    : null;

            Result result = allocateForCenter(center, resources, zones);

            for (City zone : zones) {

                if (!result.servedZones.contains(zone)) {
                    unservedZones.add(zone);
                }
            }
        }

        return unservedZones;
    }
}
