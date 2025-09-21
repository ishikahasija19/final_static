
public class vehicle {

    public static double registrationFee = 500;
    public final int registrationNumber;

    String ownerName;
    String vehicleType;

    vehicle(String ownerName, String vehicleType, int registrationNumber) {
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.registrationNumber = registrationNumber;
    }

    public static void displayRegistrationFee() {
        System.out.println("registrationFee: " + registrationFee);
    }

    public void displayDetails() {
        if (this instanceof vehicle) {
            System.out.println("registrationFee: " + registrationFee);
            System.out.println("ownerName: " + ownerName);
            System.out.println("vehicleType: " + vehicleType);
            System.out.println("registrationNumber: " + registrationNumber);
        }
    }

    public static void main(String[] args) {
        vehicle v1 = new vehicle("ishika", "car", 101);
        vehicle v2 = new vehicle("ishu", "bike", 102);
        v1.displayDetails();
        v2.displayDetails();
        vehicle.displayRegistrationFee();
    }
}
