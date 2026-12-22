class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Meow");
    }
}

class Parrot extends Animal {
    void sound() {
        System.out.println("Kili kili");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Bow bow");
    }
}

public class animal {
    public static void main(String[] args) {
        Cat c = new Cat();
        Parrot p = new Parrot();
        Dog d = new Dog();

        c.sound();
        p.sound();
        d.sound();
    }
}
