import java.util.Map;
import java.util.TreeMap;

/**
 * Concrete race result implementation for rally events.
 */
public class RallyRaceResult implements RaceResult {
    private static int totalRaces = 0;

    private final String raceName;
    private final String location;
    private final String surface;
    private final Map<Integer, String> results;

    public RallyRaceResult(String raceName, String location, String surface) {
        this.raceName = raceName;
        this.location = location;
        this.surface = surface;
        this.results = new TreeMap<>();
        totalRaces++;
    }

    @Override
    public void recordResult(Driver driver, int position, int points) {
        driver.addPoints(points);
        results.put(position, driver.getName() + " - " + points + " points");
    }

    @Override
    public Map<Integer, String> getResults() {
        return results;
    }

    @Override
    public String getRaceName() {
        return raceName;
    }

    @Override
    public String getLocation() {
        return location;
    }

    @Override
    public String getSurface() {
        return surface;
    }

    public static int getTotalRaces() {
        return totalRaces;
    }
}
