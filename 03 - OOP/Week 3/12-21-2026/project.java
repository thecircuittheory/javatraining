class a {
    String name;
    int id;
    double salary;

    void show() {
        System.out.printf("Employee - Name: %s, ID: %d, Salary: %.2f\n", name, id, salary);
    }
}

class b extends a {
    void showB() {
        System.out.printf("Manager - Name: %s, ID: %d, Salary: %.2f\n", name, id, salary);
    }
}

class c extends a {
    void showC() {
        System.out.printf("Developer - Name: %s, ID: %d, Salary: %.2f\n", name, id, salary);
    }
}

public class project {
    public static void main(String[] args) {
        a p = new a();
        b q = new b();
        c r = new c();

        p.name = "Telex Pandiyan";
        p.id = 101;
        p.salary = 30000;

        q.name = "Kokki Kumar";
        q.id = 102;
        q.salary = 50000;

        r.name = "Watermelon star";
        r.id = 103;
        r.salary = 45000;

        p.show();
        q.show();
        q.showB();
        r.show();
        r.showC();
    }
}
