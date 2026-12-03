import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) { super(message); }
}

class Reservation {
    private final boolean[] booked = new boolean[5];

    void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
        if (seatNumber < 1 || seatNumber > booked.length) {
            throw new IllegalArgumentException("Invalid seat number. Choose 1-5.");
        }
        if (booked[seatNumber - 1]) {
            throw new SeatAlreadyBookedException("Seat already booked.");
        }
        booked[seatNumber - 1] = true;
        System.out.println("Seat " + seatNumber + " reserved successfully!");
    }
}

public class RailwayReservationDemo {
    public static void main(String[] args) {
        Reservation reservation = new Reservation();
        try (Scanner input = new Scanner(System.in)) {
            for (int attempt = 0; attempt < 2; attempt++) {
                try {
                    System.out.print("Enter seat number (1-5): ");
                    int seat = input.nextInt();
                    reservation.reserveSeat(seat);
                } catch (SeatAlreadyBookedException | IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                } catch (java.util.InputMismatchException e) {
                    System.out.println("Invalid input. Enter a whole number.");
                    input.nextLine();
                } finally {
                    System.out.println("Transaction completed.");
                }
            }
        }
    }
}
