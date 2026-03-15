import java.util.Map;

/**
 * Abstraction for recording and retrieving race results.
 */
public interface RaceResult {
    void recordResult(Driver driver, int position, int points);

    Map<Integer, String> getResults();

    String getRaceName();

    String getLocation();

    String getSurface();
}
