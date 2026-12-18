class constructor {
    String name;
    int age;

    constructor() {
        name = "Unknown";
        age = 0;
    }

    constructor(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        constructor person1 = new constructor();
        constructor person2 = new constructor("Aarav", 20);

        person1.display();
        System.out.println();
        person2.display();
    }
}
