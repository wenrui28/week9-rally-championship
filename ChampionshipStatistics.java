import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Utility class for championship statistics.
 */
public final class ChampionshipStatistics {
    private ChampionshipStatistics() {
    }

    public static double calculateAveragePointsPerDriver(List<Driver> drivers) {
        if (drivers.isEmpty()) {
            return 0.0;
        }
        return (double) ChampionshipManager.getTotalChampionshipPoints() / drivers.size();
    }

    public static String findMostSuccessfulCountry(List<Driver> drivers) {
        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver driver : drivers) {
            countryPoints.put(driver.getCountry(),
                    countryPoints.getOrDefault(driver.getCountry(), 0) + driver.getTotalPoints());
        }

        String bestCountry = "ZZZ";
        int bestPoints = -1;

        for (Map.Entry<String, Integer> entry : countryPoints.entrySet()) {
            if (entry.getValue() > bestPoints
                    || (entry.getValue() == bestPoints && entry.getKey().compareTo(bestCountry) < 0)) {
                bestPoints = entry.getValue();
                bestCountry = entry.getKey();
            }
        }

        return bestCountry;
    }

    public static int countTotalRacesHeld() {
        return RallyRaceResult.getTotalRaces();
    }
}
