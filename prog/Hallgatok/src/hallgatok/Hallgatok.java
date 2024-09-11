/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hallgatok;

import java.util.ArrayList;
import console.Console;

/**
 *
 * @author menyh
 */
public class Hallgatok {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ArrayList<Hallgato> hallgatok = new ArrayList<>();
        boolean exit = false;
        while (!exit) {
            System.out.println("[1] Uj hallgato felvetele");
            System.out.println("[0] Vege");
            int choice = Console.readInt();
            switch (choice) {
                case 1 -> {
                    String name = Console.readLine("Nev: ");
                    String nationality = Console.readLine("Nemzetiseg: ");
                    double score = Console.readDouble("Atlag: ");
                    hallgatok.add(new Hallgato(name, nationality, score));
                }
                default -> {
                    exit = true;
                }
            }
        }

        if (!hallgatok.isEmpty()) {
            Hallgato max = hallgatok.getFirst();
            Hallgato min = hallgatok.getFirst();

            for (Hallgato hallgato : hallgatok) {
                if (max.getScore() > hallgato.getScore()) {
                    max = hallgato;
                }
                if (min.getScore() < hallgato.getScore()) {
                    min = hallgato;
                }
            }

            System.out.println(max);
            System.out.println(min);

        }
    }
}
