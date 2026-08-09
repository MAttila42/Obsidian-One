import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Clinic {
    private static final List<Patient> patients = List.of(new Patient(Complaint.COLD), new Patient(Complaint.FEVER), new Patient(Complaint.NAUSEA),
                                                          new Patient(Complaint.HEADACHE), new Patient(Complaint.HEADACHE), new Patient(Complaint.COLD),
                                                          new Patient(Complaint.FEVER), new Patient(Complaint.COLD), new Patient(Complaint.NAUSEA),
                                                          new Patient(Complaint.COLD), new Patient(Complaint.FEVER), new Patient(Complaint.HEADACHE),
                                                          new Patient(Complaint.NAUSEA), new Patient(Complaint.HEADACHE), new Patient(Complaint.NAUSEA));
    //The entrance should have a limit of 50.
    public static final ??? isOpen;
    public static final Doctor[] doctors = { new Doctor("House"), new Doctor("Grey"), new Doctor("Shepherd") };
    public static final int MAX_PATIENTS_TO_TREAT = doctors.length * 10;
    public static final ??? entrance;
    public static final List<Patient> waitingRoom;


    //Basic task
    //All patients should start at the entrance.
    //Two Assistants should start registering the patients.
    //Wait 2 seconds, until the doctors are ready to treat patients.
    //Let the doctors start treating the patients.

    //Extended task
    //Start a new thread that generates a new patient with a random Complaint every 0.2 seconds, and adds them to queue.
    //This thread should not block the termination of your program.
    //Two Assistants should start registering the patients.
    //Wait 2 seconds, until the doctors are ready to treat patients.
    //Let the doctors start treating the patients.
    public static void main(String... args) throws InterruptedException {

    }

    //Put the patient to the waiting room
    //Let the patient start waiting for his turn
    public static void registerPatient(Patient patient) {
    }

    //No more patients can be registered after the clinic is closed.
    //Tip: If you've done it correctly, there should be no need to force the threads to terminate.
    public static void closeClinic() {
        
    }
}
