public class TypeCastingDemo {
    public static void main(String[] args) {
        int a = 10;
        System.out.println("Before widening: " + a);

        long l = a;
        System.out.println("After widening: " + l);

        double d = l;
        System.out.println("After widening: " + d);

        d = 4.0;
        System.out.println("Before narrowing: " + d);

        int t = (int) d;
        System.out.println("After narrowing: " + t);
    }
}
