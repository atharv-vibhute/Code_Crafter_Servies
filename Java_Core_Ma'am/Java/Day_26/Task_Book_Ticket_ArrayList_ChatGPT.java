/*
 // Fifth Program -
 
Develop a Seat Booking System where passengers can reserve seats. The system should:
1. Allow 4 passengers to book the first 4 available seats.
2. Check the status of seats at any time (whether they are booked or unbooked).
3. If a seat is already booked, throw an exception when trying to book it again.
4. If a seat is available, book it immediately.

// Implemtneted Throw ArrayList given by ChatGPT.
*/

package Day_26;

import java.util.ArrayList;
import java.util.Scanner;

class InvalidBookSeat extends Exception {
    public InvalidBookSeat(String message) {
        super(message);
    }
}

public class Task_Book_Ticket_ArrayList_ChatGPT {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> seats = new ArrayList<>();
        
        // Initialize 10 empty seats (0 means unbooked)
        for (int i = 0; i < 10; i++) {
            seats.add(0);
        }

        System.out.print("Enter the number of passengers: ");
        int passengers = sc.nextInt();

        if (passengers <= 0 || passengers > 10) {
            System.out.println("Invalid input! Only 1 to 10 seats are available.");
        } else {
            // Booking first 'passengers' seats
            for (int i = 0; i < passengers; i++) {
                seats.set(i, 1); // 1 means booked
            }

            System.out.print("Enter seat number to check (1-10): ");
            int seatNo = sc.nextInt();

            try {
                if (seatNo < 1 || seatNo > 10) {
                    System.out.println("Invalid seat number! Choose between 1-10.");
                } else if (seats.get(seatNo - 1) == 1) {
                    throw new InvalidBookSeat("Seat " + seatNo + " is already booked!");
                } else {
                    seats.set(seatNo - 1, 1); // Book the seat
                    System.out.println("Seat " + seatNo + " booked successfully.");
                }
            } catch (InvalidBookSeat e) {
                System.out.println(e.getMessage());
            }
        }
        sc.close();
    }

}
