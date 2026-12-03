import java.util.InputMismatchException;
import java.util.Scanner;

class LoanException extends Exception {
    LoanException(String message) { super(message); }
}

public class LoanValidation {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter Monthly Salary: Rs. ");
            double salary = input.nextDouble();
            if (Double.isNaN(salary) || Double.isInfinite(salary) || salary < 0) {
                throw new LoanException("Invalid Salary!");
            }
            if (salary < 15000) throw new LoanException("Loan Application Rejected!");
            System.out.println("Loan Application Approved!");
        } catch (LoanException e) {
            System.out.println(e.getMessage());
            if (!e.getMessage().equals("Invalid Salary!")) {
                System.out.println("Minimum Salary Required is Rs. 15000");
            }
        } catch (InputMismatchException e) {
            System.out.println("Incorrect Input! Enter a numeric salary.");
        }
    }
}
