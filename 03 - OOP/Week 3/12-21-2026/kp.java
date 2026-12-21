public class kp {
    private String name;
    private int marks;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setMarks(int marks) {
        if (marks > 0 && marks <= 100)
            this.marks = marks;
        else
            System.out.println("Invalid marks");
    }

    public int getMarks() {
        return marks;
    }

    public static void main(String[] args) {
        kp student = new kp();
        student.setName("Praneeth");
        student.setMarks(85);

        System.out.printf("Name: %s\n", student.getName());
        System.out.printf("Marks: %d\n", student.getMarks());
    }
}
