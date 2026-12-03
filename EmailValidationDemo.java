import java.util.Scanner;

public class EmailValidationDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Email Address: ");
        String email = input.nextLine();
        System.out.println("Length: " + email.length());

        email = email.toLowerCase();
        System.out.println("Lowercase Email: " + email);

        int at = email.indexOf('@');
        String username = email.substring(0, at);
        String domain = email.substring(at + 1);
        System.out.println("Username: " + username);
        System.out.println("Domain: " + domain);
        System.out.println(domain.equals("bmsce.ac.in")
                ? "Belongs to BMSCE" : "Does not belong to BMSCE");

        System.out.print("Enter Prefix: ");
        String prefix = input.nextLine().toLowerCase();
        System.out.println(email.startsWith(prefix)
                ? "Email starts with given prefix" : "Email does not start with given prefix");
        System.out.println(email.endsWith("bmsce.ac.in")
                ? "Email ends with valid domain" : "Email does not end with valid domain");

        String updated = email.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated Email: " + updated);

        System.out.print("Enter sequence to search: ");
        String search = input.nextLine().toLowerCase();
        System.out.println(email.contains(search)
                ? "Email contains given sequence" : "Email does not contain given sequence");

        String trimmedEmail = email.trim();
        System.out.println("Trimmed Email: " + trimmedEmail);

        System.out.print("Enter another email: ");
        String email2 = input.nextLine();
        System.out.println(trimmedEmail.equalsIgnoreCase(email2.trim())
                ? "Both email addresses are identical" : "Both email addresses are different");
        input.close();
    }
}
