class Rectangle {
    private double length;
    private double width;

    void setDimensions(double length, double width) {
        this.length = length;
        this.width = width;
    }
    double calculateArea() { return length * width; }
    void displayDetails() {
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Area: " + calculateArea());
    }
}

public class RectangleDemo {
    public static void main(String[] args) {
        Rectangle first = new Rectangle();
        first.setDimensions(5, 15);
        Rectangle second = new Rectangle();
        second.setDimensions(7, 12);
        System.out.println("-- Rectangle 1 Details --");
        first.displayDetails();
        System.out.println("-- Rectangle 2 Details --");
        second.displayDetails();
    }
}
