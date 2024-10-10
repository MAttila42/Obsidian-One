package bead1;

import java.util.Scanner;

/**
 * @author x5tgh1
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Planet planet = new Planet();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter file: ");
        String filePath = sc.nextLine();
        planet.read(filePath);
        
        planet.simulate();

        System.out.println("\nAfter the simulation:");
        System.out.println(planet);
    }
}
