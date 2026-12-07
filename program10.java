import java.util.Scanner;

enum Result {
    PASS, FAIL, ABSENT
}

class Student {

    int USN;
    String Name;
    Integer Marks;
    Result status;

    Student(int USN, String Name, Integer Marks) {

        this.USN = USN;
        this.Name = Name;
        this.Marks = Marks;
    }

    void calculateResult() {

        // Unboxing occurs during numeric comparison
        if (Marks == -1) {

            status = Result.ABSENT;

        }
        else if (Marks >= 40) {

            status = Result.PASS;

        }
        else {

            status = Result.FAIL;
        }
    }

    void displayResult() {

        System.out.println("\n----- EXAMINATION RESULT -----");

        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + Marks);
        System.out.println("Result Status: " + status);
    }
}

public class program10 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        int usn = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks (-1 for absent): ");
        int m = sc.nextInt();

        // Autoboxing: int converted to Integer
        Integer marks = m;

        Student s = new Student(usn, name, marks);

        s.calculateResult();

        s.displayResult();

        sc.close();
    }
}