package bead1;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import static java.lang.Integer.parseInt;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * @author x5tgh1
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file: ");
        String filePath = sc.nextLine();
        int simDays = 0;
        ArrayList<Plant> plants = new ArrayList<>();
        Radiation radiation = new NoRadiation();

        try {
            sc = new Scanner(new BufferedReader(new FileReader(filePath)));
            int length = parseInt(sc.nextLine());
            for (int i = 0; i < length; i++) {
                String[] m = sc.nextLine().split(" ");
                String name = m[0];
                int nutrient = parseInt(m[2]);

                Plant plant = null;
                switch (m[1]) {
                    case "a" ->
                        plant = new Puffancs(name, nutrient);
                    case "d" ->
                        plant = new Deltafa(name, nutrient);
                    case "p" ->
                        plant = new Parabokor(name, nutrient);
                }
                plants.add(plant);
            }
            simDays = parseInt(sc.nextLine());
        } catch (FileNotFoundException ex) {
            System.out.println("File not found!");
            System.exit(-1);
        }

        for (int i = 0; i < simDays; i++) {
            System.out.println((i + 1) + ". day");
            System.out.println("Radiation: " + radiation);
            System.out.println("Plants: " + (plants.isEmpty() ? "none" : ""));

            int demand = 0;
            for (Plant plant : plants) {
                System.out.println("\t" + plant);
                if (plant.isAlive()) {
                    demand += radiation.impact(plant);
                }
            }
            System.out.println("");

            if (demand >= 3) {
                radiation = new AlphaRadiation();
            } else if (demand <= -3) {
                radiation = new DeltaRadiation();
            } else {
                radiation = new NoRadiation();
            }
        }

        System.out.println("After the simulation:");
        System.out.println("Plants: " + (plants.isEmpty() ? "none" : ""));
        for (Plant plant : plants) {
            System.out.println("\t" + plant);
        }
    }
}
