import java.util.HashMap;
import java.util.Map;

public class ChampionshipStatistics {

    public static double calculateAveragePoints() {
        int totalPoints = ChampionshipManager.getTotalChampionshipPoints();
        int totalDrivers = ChampionshipManager.getTotalDriversCount();
        if (totalDrivers == 0) return 0.0;
        return (double) totalPoints / totalDrivers;
    }

    public static String getMostSuccessfulCountry() {
        Map<String, Integer> countryPoints = new HashMap<>();
        
        for (Driver d : ChampionshipManager.getInstance().getDrivers()) {
            countryPoints.put(d.getCountry(), countryPoints.getOrDefault(d.getCountry(), 0) + d.getTotalPoints());
        }

        String topCountry = "None";
        int maxPoints = -1;
        
        for (Map.Entry<String, Integer> entry : countryPoints.entrySet()) {
            if (entry.getValue() > maxPoints) {
                maxPoints = entry.getValue();
                topCountry = entry.getKey();
            }
        }
        return topCountry;
    }

    public static int getTotalRacesHeld() {
        return ChampionshipManager.getTotalRacesCount();
    }
}