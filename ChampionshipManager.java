import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Singleton manager for the rally championship.
 */
public class ChampionshipManager {
    private static ChampionshipManager instance;

    private final List<Driver> drivers;
    private final List<RaceResult> raceResults;

    private ChampionshipManager() {
        drivers = new ArrayList<>();
        raceResults = new ArrayList<>();
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
    }

    public void addRaceResult(RaceResult raceResult) {
        raceResults.add(raceResult);
    }

    public List<Driver> getDrivers() {
        return new ArrayList<>(drivers);
    }

    public List<RaceResult> getRaceResults() {
        return new ArrayList<>(raceResults);
    }

    public static List<Driver> getChampionshipStandings() {
        List<Driver> standings = getInstance().getDrivers();
        standings.sort(Comparator.comparingInt(Driver::getTotalPoints).reversed());
        return standings;
    }

    public static Driver getLeadingDriver() {
        List<Driver> standings = getChampionshipStandings();
        if (standings.isEmpty()) {
            return null;
        }
        return standings.get(0);
    }

    public static int getTotalChampionshipPoints() {
        int total = 0;
        for (Driver driver : getInstance().drivers) {
            total += driver.getTotalPoints();
        }
        return total;
    }
}
