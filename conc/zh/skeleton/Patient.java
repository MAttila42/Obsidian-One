

public class Patient {
    public final Complaint complaint;
    public Ticket ticket;


    public Patient(Complaint complaint) {
        this.complaint = complaint;
        this.ticket = null;
    }

    //Wait until your ticket is called by a doctor
    //After the examination is done, print the following string to the standard output:
    //"Patient with number: " + ticket.number + " has been treated. Going home."
}
