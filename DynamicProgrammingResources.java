import java.util.*;

public class DynamicProgrammingResources {
    Map<City, CenterResources> remainingResourcesMap = new HashMap<>();

    Map<String, Result> memo = new HashMap<>();

    public Result allocateForCenter(
            City center,
            CenterResources resources,
            List<City> assignedZones) {

        if (center == null || resources == null || assignedZones == null) {
            System.out.println("No resources or assigned cities.");
            return new Result(0, 0, new ArrayList<>());
        }

        System.out.println("\nCenter: " + center.name);

        memo.clear();

        List<City> sortedZones = new ArrayList<>(assignedZones);

        sortedZones.sort(
                Comparator.comparingInt((City z) -> z.beneficiaries).reversed()
                        .thenComparing(
                                Comparator.comparingInt((City z) -> z.importance).reversed()));

        Result result = solve(0, resources.copy(), sortedZones);

        System.out.println("Total Beneficiaries: "
                + result.totalBeneficiaries);

        System.out.println("Total Importance: "
                + result.totalImportance);

        System.out.println("Served Cities:");

        for (City zone : result.servedZones) {
            System.out.println(zone.name);
        }

        return result;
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

    public Result solve(
            int index,
            CenterResources remaining,
            List<City> sortedZones) {

        // Base Case
        if (index == sortedZones.size()) {
            return new Result(0, 0, new ArrayList<>());
        }

        // Memoization Key
        String key = index + "-"
                + remaining.food + "-"
                + remaining.ambulance + "-"
                + remaining.fuel + "-"
                + remaining.medicine;

        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        City zone = sortedZones.get(index);

        // Skip Branch
        Result skipResult = solve(
                index + 1,
                remaining.copy(),
                sortedZones);

        // Serve Branch
        Result serveResult = null;

        if (remaining.canServe(zone)) {

            CenterResources afterServing = remaining.copy();
            afterServing.deduct(zone);

            Result subResult = solve(
                    index + 1,
                    afterServing,
                    sortedZones);

            List<City> served = new ArrayList<>(subResult.servedZones);
            served.add(0, zone);

            serveResult = new Result(
                    subResult.totalBeneficiaries + zone.beneficiaries,
                    subResult.totalImportance + zone.importance,
                    served);
        }

        // Choose Best Result
        Result bestResult;

        if (serveResult == null) {

            bestResult = skipResult;

        } else if (serveResult.totalBeneficiaries > skipResult.totalBeneficiaries) {

            bestResult = serveResult;

        } else if (serveResult.totalBeneficiaries < skipResult.totalBeneficiaries) {

            bestResult = skipResult;

        } else if (serveResult.totalImportance > skipResult.totalImportance) {

            bestResult = serveResult;

        } else {

            bestResult = skipResult;
        }

        // Save Result
        memo.put(key, bestResult);

        return bestResult;
    }
}

class Result {

    int totalBeneficiaries;
    int totalImportance;
    List<City> servedZones;

    public Result(int totalBeneficiaries, int totalImportance, List<City> servedZones) {
        this.totalBeneficiaries = totalBeneficiaries;
        this.totalImportance = totalImportance;
        this.servedZones = servedZones;
    }
}