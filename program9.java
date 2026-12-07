class BusReservation {

    int availableSeats = 1;
    boolean sync;

    BusReservation(boolean sync) {
        this.sync = sync;
    }

    void bookSeat(String name) {

        if (sync) {
            synchronized (this) {
                booking(name);
            }
        } else {
            booking(name);
        }
    }

    void booking(String name) {

        System.out.println(name + " is checking seat availability");

        if (availableSeats > 0) {

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            availableSeats--;

            System.out.println(name + " booked the seat successfully");

        } else {

            System.out.println(name + " failed. Seat not available");
        }
    }
}

class Customer implements Runnable {

    BusReservation bus;
    String name;

    Customer(BusReservation bus, String name) {
        this.bus = bus;
        this.name = name;
    }

    public void run() {
        bus.bookSeat(name);
    }
}

public class program9 {

    public static void main(String[] args)
            throws InterruptedException {

        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation(false);

        Thread t1 = new Thread(
            new Customer(bus1, "Customer 1")
        );

        Thread t2 = new Thread(
            new Customer(bus1, "Customer 2")
        );

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Available seats: "
                           + bus1.availableSeats);

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation(true);

        Thread t3 = new Thread(
            new Customer(bus2, "Customer 1")
        );

        Thread t4 = new Thread(
            new Customer(bus2, "Customer 2")
        );

        t3.start();
        t4.start();

        t3.join();
        t4.join();

        System.out.println("Available seats: "
                           + bus2.availableSeats);
    }
}