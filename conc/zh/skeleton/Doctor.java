import java.util.concurrent.ThreadLocalRandom;

public class Doctor {
    private final ThreadLocalRandom rng;
    private final String name;


    public Doctor(String name) {
        this.name = name;
    }

    //While the clinic is open, and there are patients in the waiting room,
    //choose a patient randomly,
    //anounce their number (by printing out the following string: "Doctor " + name + " - next patient: " + patient.ticket.number),
    //and let them know that it's their turn.
    //'Wait' the duration of the specific treatment.
}
