import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Bogie {
    String name;
    String type;
    int capacity;

    Bogie(String name, String type, int capacity) {
        this.name = name;
        this.type = type;
        this.capacity = capacity;
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        List<Bogie> bogies = new ArrayList<>();

        bogies.add(new Bogie("Sleeper Coach 1", "Passenger", 72));
        bogies.add(new Bogie("Sleeper Coach 2", "Passenger", 72));
        bogies.add(new Bogie("AC Chair Coach", "Passenger", 78));
        bogies.add(new Bogie("Cargo Wagon 1", "Cargo", 50));
        bogies.add(new Bogie("Cargo Wagon 2", "Cargo", 60));
        bogies.add(new Bogie("Guard Van", "Utility", 5));

        Map<String, List<Bogie>> groupedBogies = bogies.stream()
                .collect(Collectors.groupingBy(b -> b.type));

        System.out.println("Grouped Bogies:");

        for (Map.Entry<String, List<Bogie>> entry : groupedBogies.entrySet()) {
            System.out.println(entry.getKey() + ":");

            for (Bogie bogie : entry.getValue()) {
                System.out.println("  " + bogie.name + " - Capacity: " + bogie.capacity);
            }
        }
    }
}