import java.util.LinkedHashMap;
import java.util.Map;

public class RallyRaceResult implements RaceResult {
    private String raceName;
    private Map<Driver, Integer> results;

    public RallyRaceResult(String raceName) {
        this.raceName = raceName;
       
        this.results = new LinkedHashMap<>(); 
    }

    @Override
    public void recordResult(Driver driver, int points) {
        results.put(driver, points);
        driver.addPoints(points); 
    }

    @Override
    public Map<Driver, Integer> getResults() {
        return results;
    }

    @Override
    public String getRaceName() {
        return raceName;
    }
}