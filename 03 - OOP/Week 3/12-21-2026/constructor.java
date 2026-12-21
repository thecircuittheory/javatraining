public class constructor {
    String name;
    int age;

    constructor(String studentName, int studentAge) {
        name = studentName;
        age = studentAge;
    }

    void displayDetails() {
        System.out.printf("Name: %s%n", name);
        System.out.printf("Age: %d%n", age);
    }

    public static void main(String[] args) {
        constructor student = new constructor("Alex", 18);
        student.displayDetails();
    }
}
