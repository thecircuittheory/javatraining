import java.util.Scanner;

class Emp {
    void bonus(double salary) {
        System.out.printf("Employee salary: %.2f\n", salary);
    }
}

class Mgr extends Emp {
    @Override
    void bonus(double salary) {
        double bonus = salary * 0.15;
        double total = salary + bonus;
        System.out.printf("Employee salary: %.2f\n", salary);
        System.out.printf("Manager salary: %.2f\n", total);
        System.out.printf("Manager bonus: %.2f\n", bonus);
    }
}

public class mgbon {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.printf("Enter employee salary: ");
        double a = s.nextDouble();
        Mgr m = new Mgr();
        m.bonus(a);
    }
}
