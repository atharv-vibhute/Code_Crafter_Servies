/*
// Sixth Program -
 
Develop a Seat Booking System where passengers can reserve seats. The system should:
1. Allow 4 passengers to book the first 4 available seats.
2. Check the status of seats at any time (whether they are booked or unbooked).
3. If a seat is already booked, throw an exception when trying to book it again.
4. If a seat is available, book it immediately. 

// It is Professional which is practice in market.

🔹 Key Features
✅ Encapsulation – Uses a SeatBookingSystem class to manage seats.
✅ Exception Handling – Throws a custom exception when trying to book an already booked seat.
✅ Efficient Data Structure – Uses an ArrayList<Boolean> to store seat availability.
✅ Modular Methods – Separate methods for booking seats, checking status, and displaying available seats.
✅ Real-World Approach – Mimics a professional backend service for seat reservations.

🔹 How It Works?
✔ Users can manually book seats (throws an exception if already booked).
✔ Users can check seat status anytime.
✔ Users can auto-book the first 4 available seats.
✔ Handles invalid inputs and exceptions gracefully.

🔹 Why Is This Market-Standard?
✔ Object-Oriented Design – Uses a dedicated class (SeatBookingSystem).
✔ Exception Handling – Prevents incorrect bookings.
✔ Scalable – Can be extended to handle multiple users.
✔ Interactive UI – User-friendly menu for better UX.
*/

package Day_26;

import java.util.ArrayList;
import java.util.Scanner;

// Custom Exception for Booking Error
class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

// Seat Booking System Class
class SeatBookingSystem {
    private final ArrayList<Boolean> seats;

    // Constructor to initialize 10 seats (false = unbooked)
    public SeatBookingSystem() {
        seats = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            seats.add(false);
        }
    }

    // Method to book a seat
    public void bookSeat(int seatNo) throws SeatAlreadyBookedException {
        if (seatNo < 1 || seatNo > 10) {
            throw new IllegalArgumentException("Invalid seat number! Choose between 1-10.");
        }
        if (seats.get(seatNo - 1)) {
            throw new SeatAlreadyBookedException("Error: Seat " + seatNo + " is already booked!");
        } else {
            seats.set(seatNo - 1, true);
            System.out.println("✅ Seat " + seatNo + " booked successfully.");
        }
    }

    // Method to check seat status
    public void checkSeats() {
        System.out.println("\n🔹 Seat Status: (✅ = Booked, ⬜ = Available)");
        for (int i = 0; i < 10; i++) {
            System.out.print("Seat " + (i + 1) + ": " + (seats.get(i) ? "✅" : "⬜") + "  |  ");
        }
        System.out.println("\n");
    }

    // Method to auto-book 'n' passengers
    public void autoBookSeats(int passengers) {
        int bookedSeats = 0;
        for (int i = 0; i < seats.size() && bookedSeats < passengers; i++) {
            if (!seats.get(i)) {
                seats.set(i, true);
                bookedSeats++;
            }
        }
        System.out.println("✅ Auto-booked " + passengers + " seat(s).");
    }
}

// Main Class
public class Task_Book_Ticket_Professional_ChatGPT {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SeatBookingSystem bookingSystem = new SeatBookingSystem();

        while (true) {
            System.out.println("\n🔹 MENU");
            System.out.println("1️) Book a Seat");
            System.out.println("2️) Check Seat Status");
            System.out.println("3️) Auto-Book 4 Seats");
            System.out.println("4️) Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter seat number to book (1-10): ");
                        int seatNo = sc.nextInt();
                        bookingSystem.bookSeat(seatNo);
                        break;
                    case 2:
                        bookingSystem.checkSeats();
                        break;
                    case 3:
                        bookingSystem.autoBookSeats(4);
                        break;
                    case 4:
                        System.out.println("🔴 Exiting... Thank you!");
                        sc.close();
                        return;
                    default:
                        System.out.println("❌ Invalid choice. Try again.");
                }
            } catch (Exception e) {
                System.out.println("⚠️ " + e.getMessage());
            }
        }
    }
}

