import java.util.InputMismatchException;
import java.util.Scanner;

class AttendanceException extends Exception {
    AttendanceException(String message) { super(message); }
}

public class AttendanceValidation {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter Student Attendance Percentage: ");
            double attendance = input.nextDouble();
            if (Double.isNaN(attendance) || Double.isInfinite(attendance)
                    || attendance < 0 || attendance > 100) {
                throw new AttendanceException("Invalid Attendance Percentage!");
            }
            if (attendance < 75) throw new AttendanceException("Insufficient Attendance!");
            System.out.println("Student is eligible for examination.");
        } catch (AttendanceException e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Incorrect Input! Enter a numeric percentage.");
        }
    }
}
