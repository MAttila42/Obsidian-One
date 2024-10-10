package bead1;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import static java.lang.Integer.parseInt;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Planet class that contains the plants, the radiation and does the simulation
 *
 * @author x5tgh1
 */
public class Planet {

    private final ArrayList<Plant> plants;
    private Radiation radiation;
    private int simDays;

    /**
     * Constructor for the Planet class. Sets default radiation to NoRadition
     */
    public Planet() {
        this.plants = new ArrayList<>();
        this.radiation = new NoRadiation();
    }

    /**
     * Reads the given file and initializes the planet with the read data
     * 
     * @param filePath File to read
     */
    public void read(String filePath) {
        try {
            Scanner sc = new Scanner(new BufferedReader(new FileReader(filePath)));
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
                this.plants.add(plant);
            }
            simDays = parseInt(sc.nextLine());
        } catch (FileNotFoundException ex) {
            System.out.println("File not found!");
            System.exit(-1);
        }
    }

    /**
     * Simulates all days on the planet and prints log for each day
     */
    public void simulate() {
        for (int i = 0; i < this.simDays; i++) {
            System.out.println((i + 1) + ". day");
            System.out.println(this.toString() + "\n");
            nextDay();
        }
    }

    /**
     * Simulates a day on the planet
     */
    public void nextDay() {
        int demand = 0;
        for (Plant plant : plants) {
            if (plant.isAlive()) {
                demand += radiation.impact(plant);
            }
        }

        updateRadiation(demand);
    }

    private void updateRadiation(int demand) {
        if (demand >= 3) {
            this.radiation = new AlphaRadiation();
        } else if (demand <= -3) {
            this.radiation = new DeltaRadiation();
        } else {
            this.radiation = new NoRadiation();
        }
    }

    @Override
    public String toString() {
        String output
                = "Radiation: " + radiation + "\n"
                + "Plants: " + (plants.isEmpty() ? "none" : "");

        for (Plant plant : plants) {
            output += "\n\t" + plant;
        }

        return output;
    }
}
