
public class Patient {

    public static String hospitalName = "City Hospital";
    String name;
    String ailment;
    public final int patientID;
    public static int totalPatients = 0;

    public Patient(String name, String ailment, int patientID) {
        this.name = name;
        this.ailment = ailment;
        this.patientID = patientID;
        totalPatients++;
    }

    public static void displayTotalPatients() {
        System.out.println("Total patients: " + totalPatients);
    }

    public void displayDetails() {
        if (this instanceof Patient) {
            System.out.println("Hospital Name: " + hospitalName);
            System.out.println("Name: " + name);
            System.out.println("Ailment: " + ailment);
            System.out.println("Patient ID: " + patientID);
        }
    }

    public static void main(String[] args) {
        Patient p1 = new Patient("ram", "cold", 101);
        Patient p2 = new Patient("shyam", "Cold", 102);

        p1.displayDetails();
        p2.displayDetails();
        Patient.displayTotalPatients();
    }
}
