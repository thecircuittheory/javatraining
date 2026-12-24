class Employee {
    String employeeName;

    Employee(String employeeName) {
        this.employeeName = employeeName;
    }

    void calculateSalary() {
    }
}

class FullTimeEmployee extends Employee {
    double basicSalary;
    double bonus;

    FullTimeEmployee(String employeeName, double basicSalary, double bonus) {
        super(employeeName);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    void calculateSalary() {
        double salary = basicSalary + bonus;
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Full Time");
        System.out.println("Total Salary: " + salary);
        System.out.println();
    }
}

class PartTimeEmployee extends Employee {
    int hoursWorked;
    double hourlyRate;

    PartTimeEmployee(String employeeName, int hoursWorked, double hourlyRate) {
        super(employeeName);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    void calculateSalary() {
        double salary = hoursWorked * hourlyRate;
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Part Time");
        System.out.println("Total Salary: " + salary);
    }
}

public class EmployeePolymorphism {
    public static void main(String[] args) {
        Employee fullTime = new FullTimeEmployee("Arun", 30000, 5000);
        Employee partTime = new PartTimeEmployee("Priya", 80, 200);

        fullTime.calculateSalary();
        partTime.calculateSalary();
    }
}
