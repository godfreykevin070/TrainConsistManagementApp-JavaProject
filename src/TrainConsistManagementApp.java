import java.util.HashSet;
import java.util.Set;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // Create a HashSet to store unique bogie IDs
        Set<String> bogieIds = new HashSet<>();

        // Add bogie IDs
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG101"); // Duplicate ID
        bogieIds.add("BG104");
        bogieIds.add("BG102"); // Duplicate ID

        // Display all unique bogie IDs
        System.out.println("Unique Bogie IDs in Train Consist:");
        for (String id : bogieIds) {
            System.out.println(id);
        }

        // Display total count of unique bogies
        System.out.println("\nTotal Unique Bogies: " + bogieIds.size());
    }
}