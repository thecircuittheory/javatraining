import java.util.Scanner;

class employee {
    private int sal;
    int age;
    protected String dept;
    public String name;

    public void disp() {
        System.out.printf("Name: %s\n", name);
        System.out.printf("Age: %d\n", age);
        System.out.printf("Department: %s\n", dept);
        System.out.printf("Salary: %d\n", sal);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        employee e = new employee();

        System.out.printf("Enter name: ");
        e.name = scanner.nextLine();

        System.out.printf("Enter age: ");
        e.age = scanner.nextInt();
        scanner.nextLine();

        System.out.printf("Enter department: ");
        e.dept = scanner.nextLine();

        System.out.printf("Enter salary: ");
        e.sal = scanner.nextInt();

        System.out.printf("\nEmployee Details:\n");
        e.disp();

        scanner.close();
    }
}
