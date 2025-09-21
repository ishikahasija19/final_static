
public class student {

    public static String universityName = "Chitkara University";
    String name;
    String grade;
    public final int rollNumber;
    public static int totalStudents = 0;

    public student(String name, String grade, int rollNumber) {
        this.name = name;
        this.grade = grade;
        this.rollNumber = rollNumber;
        totalStudents++;
    }

    public static void displayTotalStudents() {
        System.out.println("Total students: " + totalStudents);
    }

    public void displayDetails() {
        if (this instanceof student) {
            System.out.println("University Name: " + universityName);
            System.out.println("Name: " + name);
            System.out.println("Grade: " + grade);
            System.out.println("Roll Number: " + rollNumber);
        }
    }

    public static void main(String[] args) {
        student s1 = new student("Ishika", "A", 101);
        student s2 = new student("Ishu", "B", 102);

        s1.displayDetails();
        s2.displayDetails();
        student.displayTotalStudents();
    }

}
