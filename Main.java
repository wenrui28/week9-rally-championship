import java.util.List;
import java.util.Map;

/**
 * Entry point for the Rally Championship Management System.
 */
public class Main {
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance();

        RallyCar ogierGravelCar = new GravelCar("Toyota", "GR Yaris Rally1", 500, 38.0);
        RallyCar kalleGravelCar = new GravelCar("Toyota", "GR Yaris Rally1", 505, 40.0);
        RallyCar tanakGravelCar = new GravelCar("Hyundai", "i20 N Rally1", 495, 39.0);
        RallyCar neuvilleGravelCar = new GravelCar("Hyundai", "i20 N Rally1", 490, 37.0);

        Driver ogier = new Driver("Sebastien Ogier", "France", ogierGravelCar);
        Driver kalle = new Driver("Kalle Rovanpera", "Finland", kalleGravelCar);
        Driver tanak = new Driver("Ott Tanak", "Estonia", tanakGravelCar);
        Driver neuville = new Driver("Thierry Neuville", "Belgium", neuvilleGravelCar);

        manager.registerDriver(ogier);
        manager.registerDriver(kalle);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland", "Jyvaskyla", "Gravel");
        race1.recordResult(ogier, 1, 25);
        race1.recordResult(tanak, 2, 18);
        race1.recordResult(kalle, 3, 15);
        race1.recordResult(neuville, 4, 12);
        manager.addRaceResult(race1);

        // Demonstrate car switching before the second race
        ogier.switchCar(new AsphaltCar("Toyota", "GR Yaris Rally1", 500, 52.0));
        kalle.switchCar(new AsphaltCar("Toyota", "GR Yaris Rally1", 505, 55.0));
        tanak.switchCar(new AsphaltCar("Hyundai", "i20 N Rally1", 495, 54.0));
        neuville.switchCar(new AsphaltCar("Hyundai", "i20 N Rally1", 490, 53.0));

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally", "Monaco", "Asphalt");
        race2.recordResult(kalle, 1, 25);
        race2.recordResult(neuville, 2, 18);
        race2.recordResult(ogier, 3, 15);
        race2.recordResult(tanak, 4, 12);
        manager.addRaceResult(race2);

        printStandings();
        printLeader();
        printStatistics(manager.getDrivers());
        printRaceResults(manager.getRaceResults());
        printCarPerformance(ogierGravelCar, ogier.getCar());
    }

    private static void printStandings() {
        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        List<Driver> standings = ChampionshipManager.getChampionshipStandings();

        for (int i = 0; i < standings.size(); i++) {
            Driver driver = standings.get(i);
            System.out.println((i + 1) + ". " + driver.getName() + " (" + driver.getCountry() + "): "
                    + driver.getTotalPoints() + " points");
        }
    }

    private static void printLeader() {
        Driver leader = ChampionshipManager.getLeadingDriver();
        System.out.println("===== CHAMPIONSHIP LEADER =====");
        if (leader != null) {
            System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");
        }
    }

    private static void printStatistics(List<Driver> drivers) {
        System.out.println("===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + Driver.getTotalDrivers());
        System.out.println("Total Races: " + ChampionshipStatistics.countTotalRacesHeld());
        System.out.printf("Average Points Per Driver: %.2f%n",
                ChampionshipStatistics.calculateAveragePointsPerDriver(drivers));
        System.out.println("Most Successful Country: "
                + ChampionshipStatistics.findMostSuccessfulCountry(drivers));
        System.out.println("Total Championship Points: "
                + ChampionshipManager.getTotalChampionshipPoints());
    }

    private static void printRaceResults(List<RaceResult> raceResults) {
        System.out.println("===== RACE RESULTS =====");
        for (RaceResult raceResult : raceResults) {
            System.out.println("Race: " + raceResult.getRaceName() + " (" + raceResult.getLocation()
                    + ", " + raceResult.getSurface() + ")");
            for (Map.Entry<Integer, String> entry : raceResult.getResults().entrySet()) {
                System.out.println(" Position " + entry.getKey() + ": " + entry.getValue());
            }
        }
    }

    private static void printCarPerformance(RallyCar gravelCar, RallyCar asphaltCar) {
        System.out.println("===== CAR PERFORMANCE RATINGS =====");
        System.out.printf("Gravel Car Performance: %.2f%n", gravelCar.calculatePerformance());
        System.out.printf("Asphalt Car Performance: %.2f%n", asphaltCar.calculatePerformance());
    }
}
