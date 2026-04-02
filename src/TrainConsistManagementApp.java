import java.util.ArrayList;
import java.util.List;

class GoodsBogie {
    String type;
    String cargo;

    GoodsBogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        List<GoodsBogie> goodsBogies = new ArrayList<>();

        goodsBogies.add(new GoodsBogie("Box", "Coal"));
        goodsBogies.add(new GoodsBogie("Flatbed", "Machinery"));
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Open", "Cement"));

        boolean isSafetyCompliant = goodsBogies.stream()
                .allMatch(bogie ->
                        !bogie.type.equals("Cylindrical") ||
                                bogie.cargo.equals("Petroleum")
                );

        if (isSafetyCompliant) {
            System.out.println("Train is safety compliant.");
        } else {
            System.out.println("Train is not safety compliant.");
        }
    }
}