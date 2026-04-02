import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Bogie {
    String name;
    int capacity;

    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        List<Bogie> bogies = new ArrayList<>();

        for (int i = 1; i <= 100000; i++) {
            bogies.add(new Bogie("Bogie " + i, i % 100));
        }

        long loopStart = System.nanoTime();

        List<Bogie> loopFiltered = new ArrayList<>();

        for (Bogie bogie : bogies) {
            if (bogie.capacity > 60) {
                loopFiltered.add(bogie);
            }
        }

        long loopEnd = System.nanoTime();
        long loopDuration = loopEnd - loopStart;

        long streamStart = System.nanoTime();

        List<Bogie> streamFiltered = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());

        long streamEnd = System.nanoTime();
        long streamDuration = streamEnd - streamStart;

        System.out.println("Loop-Based Filtering Time: " + loopDuration + " ns");
        System.out.println("Stream-Based Filtering Time: " + streamDuration + " ns");
    }
}