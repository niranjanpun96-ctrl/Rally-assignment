import java.util.ArrayList;
import java.util.List;

public class ChampionshipManager {
    private static ChampionshipManager instance;
    private static int totalDriversCount = 0;
    private static int totalRacesCount = 0;
    
    private List<Driver> drivers;
    private List<RaceResult> races;

    private ChampionshipManager() {
        drivers = new ArrayList<>();
        races = new ArrayList<>();
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDriversCount++;
    }

    public void addRace(RaceResult race) {
        races.add(race);
        totalRacesCount++;
    }

    public static void printChampionshipStandings() {
        ChampionshipManager mgr = getInstance();
        
        mgr.drivers.sort((d1, d2) -> Integer.compare(d2.getTotalPoints(), d1.getTotalPoints()));
        
        int rank = 1;
        for (Driver d : mgr.drivers) {
            System.out.println(rank + ". " + d.getName() + " (" + d.getCountry() + "): " + d.getTotalPoints() + " points");
            rank++;
        }
    }

    public static Driver getLeadingDriver() {
        ChampionshipManager mgr = getInstance();
        if (mgr.drivers.isEmpty()) return null;
        mgr.drivers.sort((d1, d2) -> Integer.compare(d2.getTotalPoints(), d1.getTotalPoints()));
        return mgr.drivers.get(0);
    }

    public static int getTotalChampionshipPoints() {
        ChampionshipManager mgr = getInstance();
        return mgr.drivers.stream().mapToInt(Driver::getTotalPoints).sum();
    }

    public List<Driver> getDrivers() { return drivers; }
    public List<RaceResult> getRaces() { return races; }
    public static int getTotalDriversCount() { return totalDriversCount; }
    public static int getTotalRacesCount() { return totalRacesCount; }
}