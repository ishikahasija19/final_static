
public class Employee {

    public static String CompanyName = "TCS";
    static int totalEmployees = 0;
    String name;
    public final int id;
    String designation;

    Employee(String name, int id, String designation) {
        this.name = name;
        this.id = id;
        this.designation = designation;
        totalEmployees++;
    }

    public static void displayTotalEmployees() {
        System.out.println("Total Employees: " + totalEmployees);

    }

    void displayDetails() {
        if (this instanceof Employee) {
            System.out.println("Company Name: " + CompanyName);
        }
        System.out.println("Employee Name: " + name);
        System.out.println("Employee ID: " + id);
        System.out.println("Designation: " + designation);
    }

    public static void main(String[] args) {
        Employee emp1 = new Employee("ishika", 101, "Manager");
        Employee emp2 = new Employee("ishu", 102, "Developer");

        emp1.displayDetails();
        emp2.displayDetails();
        Employee.displayTotalEmployees();
    }
}
