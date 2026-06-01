/*
 // Third Program -
 
Develop a Seat Booking System where passengers can reserve seats. The system should:
1. Allow 4 passengers to book the first 4 available seats.
2. Check the status of seats at any time (whether they are booked or unbooked).
3. If a seat is already booked, throw an exception when trying to book it again.
4. If a seat is available, book it immediately.

// Implemtneted Throw Array given by ChatGPT.
*/

package Day_26;

import java.util.Scanner;

public class Task_Book_Ticket_Array_ChatGPT {

    public static void main(String[] args) throws Exception {
        int[] seats = new int[10]; // 0 = Unbooked, 1 = Booked
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of passengers (Max 10): ");
        int passengers = sc.nextInt();

        if (passengers < 1 || passengers > 10) {
            System.out.println("Invalid input! Only 1-10 seats available.");
        } else {
            // Book first available seats
            for (int i = 0; i < passengers; i++) {
                seats[i] = 1;
            }
            System.out.println(passengers + " seats booked.");
        }

        // Check seat booking status
        System.out.print("Enter seat number to check (1-10): ");
        int seatNo = sc.nextInt();

        if (seatNo < 1 || seatNo > 10) {
            System.out.println("Invalid seat number!");
        } else if (seats[seatNo - 1] == 1) {
            throw new Exception("Seat " + seatNo + " is already booked!");
        } else {
            seats[seatNo - 1] = 1;
            System.out.println("Seat " + seatNo + " booked successfully.");
        }

        sc.close();
    }


}
