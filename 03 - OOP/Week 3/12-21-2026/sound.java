import java.util.Scanner;

abstract class Vehicle {
    abstract void start();
}

class Car extends Vehicle {
    @Override
    void start() {
        System.out.printf("Car: vroom vroom%n");
    }
}

class Bike extends Vehicle {
    @Override
    void start() {
        System.out.printf("Bike: keee keee%n");
    }
}

class Bus extends Vehicle {
    @Override
    void start() {
        System.out.printf("Bus: pampadam pampadam pam pam pam%n");
    }
}

public class sound {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("1. Bus  2. Car  3. Bike%n");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                new Bus().start();
                break;
            case 2:
                new Car().start();
                break;
            case 3:
                new Bike().start();
                break;
            default:
                System.out.printf("Invalid choice%n");
        }
    }
}
