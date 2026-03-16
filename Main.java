import java.util.Map;

public class Main {
    public static void main(String[] args) {
    
        ChampionshipManager manager = ChampionshipManager.getInstance();

       
        RallyCar gravelToyota = new GravelCar("Toyota", "GR Yaris", 385);
        RallyCar asphaltHyundai = new AsphaltCar("Hyundai", "i20 N", 400);
        RallyCar gravelFord = new GravelCar("Ford", "Puma", 380);

     
        Driver ogier = new Driver("Sébastien Ogier", "France", gravelToyota);
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland", gravelToyota);
        Driver tanak = new Driver("Ott Tänak", "Estonia", gravelFord);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", asphaltHyundai);

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

      
        RaceResult finlandRally = new RallyRaceResult("Rally Finland (Jyväskylä)");
        finlandRally.recordResult(ogier, 25);
        finlandRally.recordResult(tanak, 18);
        finlandRally.recordResult(rovanpera, 15);
        finlandRally.recordResult(neuville, 12);
        manager.addRace(finlandRally);

     
        rovanpera.setCar(asphaltHyundai); 

        RaceResult monteCarlo = new RallyRaceResult("Monte Carlo Rally (Monaco)");
        monteCarlo.recordResult(rovanpera, 25);
        monteCarlo.recordResult(neuville, 18);
        monteCarlo.recordResult(ogier, 15);
        monteCarlo.recordResult(tanak, 12);
        manager.addRace(monteCarlo);

       
        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        ChampionshipManager.printChampionshipStandings();

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.getLeadingDriver();
        if (leader != null) {
            System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");
        }

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.getTotalDriversCount());
        System.out.println("Total Races: " + ChampionshipStatistics.getTotalRacesHeld());
        System.out.printf("Average Points Per Driver: %.2f\n", ChampionshipStatistics.calculateAveragePoints());
        System.out.println("Most Successful Country: " + ChampionshipStatistics.getMostSuccessfulCountry());
        System.out.println("Total Championship Points: " + ChampionshipManager.getTotalChampionshipPoints());

        System.out.println("\n===== RACE RESULTS =====");
        for (RaceResult race : manager.getRaces()) {
            System.out.println("Race: " + race.getRaceName());
            int pos = 1;
            for (Map.Entry<Driver, Integer> entry : race.getResults().entrySet()) {
                System.out.println("Position " + pos + ": " + entry.getKey().getName() + " " + entry.getValue() + " points");
                pos++;
            }
        }

      
        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance: " + gravelToyota.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + asphaltHyundai.calculatePerformance());
    }
}