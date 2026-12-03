public class LargestOfThree {
    public static void main(String[] args) {
        int a = 10, b = 45, c = 27;
        int largest;
        if (a >= b && a >= c) largest = a;
        else if (b >= a && b >= c) largest = b;
        else largest = c;
        System.out.println("Largest number: " + largest);
    }
}
