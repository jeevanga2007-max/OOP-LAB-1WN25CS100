class Student {
    private String usn;
    private String name;

    void input(String usn, String name) {
        this.usn = usn;
        this.name = name;
    }

    void display() {
        System.out.println("Name: " + name + " | USN: " + usn);
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student student1 = new Student();
        Student student2 = new Student();
        Student student3 = new Student();

        student1.input("1WN25CS001", "Aryan");
        student2.input("1WN25CS002", "Basavaraj");
        student3.input("1WN25CS003", "Chandan");

        student1.display();
        student2.display();
        student3.display();
    }
}
