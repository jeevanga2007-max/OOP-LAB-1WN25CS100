class Box {
    private double width;
    private double height;
    private double depth;

    Box() { this(1.0, 1.0, 1.0); }
    Box(double side) { this(side, side, side); }
    Box(double width, double height, double depth) {
        this.width = width;
        this.height = height;
        this.depth = depth;
    }
    double getVolume() { return width * height * depth; }
}

public class BoxDemo {
    public static void main(String[] args) {
        Box p1 = new Box();
        Box p2 = new Box(5.0);
        Box p3 = new Box(2.0, 3.0, 7.0);
        System.out.println("Volume of P1 is: " + p1.getVolume());
        System.out.println("Volume of P2 is: " + p2.getVolume());
        System.out.println("Volume of P3 is: " + p3.getVolume());
    }
}
