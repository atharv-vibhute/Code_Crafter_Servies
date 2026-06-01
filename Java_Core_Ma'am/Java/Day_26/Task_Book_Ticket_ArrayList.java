/*
 // Fourth Program -
 
Develop a Seat Booking System where passengers can reserve seats. The system should:
1. Allow 4 passengers to book the first 4 available seats.
2. Check the status of seats at any time (whether they are booked or unbooked).
3. If a seat is already booked, throw an exception when trying to book it again.
4. If a seat is available, book it immediately.

// Implemtneted Throw ArrayList.
*/

package Day_26;

import java.util.ArrayList;
import java.util.Scanner;

class InvaildBookSeat extends Exception {
	public InvaildBookSeat(String str) {
		super(str);
	}
}

public class Task_Book_Ticket_ArrayList {

	public static void main(String[] args) throws InvaildBookSeat {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		ArrayList<Integer> Seat = new ArrayList<Integer>();
		for(int j = 1; j <= 11; j++) 
		{
			Seat.add(0);
		}
	    
		System.out.println("Enter the passenger for the travel: ");
		int passenger = sc.nextInt();
		
		if(passenger > 10) 
		{
			System.out.println("Only 10 seats are avalible");
		} 
		else if(passenger <= 0) 
		{
			System.out.println("Invaild Number");
		} 
		else 
		{
			for(int i = 1; i <= passenger; i++) 
			{
				Seat.addFirst(i);
			}
		
			System.out.println("Enter the seat number if the book or not:");
			int SeatNo = sc.nextInt();
	
			if(SeatNo > 10) 
			{
				System.out.println("Only 10 seats are avalible");
			} 
			else if(SeatNo <= 0) 
			{
				System.out.println("Invaild Number");
			} 
			else 
			{
				if(Seat.get(SeatNo - 1) != 0)
				{
					System.out.println("The Booked seats are - ");
					System.out.println(Seat);
			    	throw new InvaildBookSeat("The Seat is booked");
				}	
			    else 
			    {
			    	Seat.add(SeatNo);
			    	System.out.println("The Seat is booked");
			    }
			}
			
		   }
		sc.close();
	}

}
