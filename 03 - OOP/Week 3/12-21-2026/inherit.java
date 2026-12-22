class Employee {
    String name;
    int id;
    double salary;

    public void display() {
        System.out.printf("%s %d %.2f\n", name, id, salary);
    }
}

class Developer extends Employee {
}

class Manager extends Employee {
}

public class inherit {
    public static void main(String[] args) {
        Developer d = new Developer();
        d.name = "praneeth";
        d.id = 67;
        d.salary = 30000;
        d.display();

        Manager m = new Manager();
        m.name = "pratheesh";
        m.id = 69;
        m.salary = 50000;
        m.display();
    }
}
