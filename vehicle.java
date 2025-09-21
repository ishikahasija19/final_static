
public class vehicle {

    public static String registrationFee;
    String ownerName;
    String vehicleType;
    int registrationNumber;

    vehicle(String registrationFee, String ownerName, String vehicleType, int registrationNumber) {
        this.registrationFee = registrationFee;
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

    public class main {

        public static void main(String[] args) {
            vehicle v1 = new vehicle("2000", "ishika", "car", 101);
            vehicle v2 = new vehicle("3000", "ishu", "bike", 102);
            v1.displayDetails();
            v2.displayDetails();
            vehicle.displayRegistrationFee();
        }
    }
}
