class InvalidCapacityException extends Exception {

    InvalidCapacityException(String message) {
        super(message);
    }
}

class PassengerBogie {
    String name;
    int capacity;

    PassengerBogie(String name, int capacity) throws InvalidCapacityException {
        if (capacity <= 0) {
            throw new InvalidCapacityException("Capacity must be greater than 0");
        }

        this.name = name;
        this.capacity = capacity;
    }

    void display() {
        System.out.println(name + " - Capacity: " + capacity);
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        try {
            PassengerBogie bogie1 = new PassengerBogie("Sleeper", 72);
            PassengerBogie bogie2 = new PassengerBogie("AC Chair", 78);
            PassengerBogie bogie3 = new PassengerBogie("Invalid Bogie", 0);

            bogie1.display();
            bogie2.display();
            bogie3.display();

        } catch (InvalidCapacityException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("Program continues safely.");
    }
}