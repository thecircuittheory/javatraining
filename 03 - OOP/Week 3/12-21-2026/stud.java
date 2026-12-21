class Student {
    String name;
    int age;
    String department;

    // Constructor with no parameters
    Student() {
        name = "unknown";
        age = 0;
        department = "Not assigned";
    }

    // Constructor with one parameter
    Student(String name) {
        this.name = name;
        age = 0;
        department = "Not assigned";
    }

    // Constructor with two parameters
    Student(String name, int age) {
        this.name = name;
        this.age = age;
        department = "Not assigned";
    }

    // Constructor with three parameters
    Student(String name, int age, String department) {
        this.name = name;
        this.age = age;
        this.department = department;
    }

    void display() {
        System.out.printf("Student name: %s%n", name);
        System.out.printf("Student age: %d%n", age);
        System.out.printf("Student department: %s%n%n", department);
    }
}

public class stud {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("Karthi");
        Student s3 = new Student("Praneeth", 67);
        Student s4 = new Student("Anu", 20, "ECE");

        s1.display();
        s2.display();
        s3.display();
        s4.display();
    }
}
