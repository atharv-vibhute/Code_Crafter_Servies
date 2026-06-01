/*
 // Second Program -
 
Develop a Seat Booking System where passengers can reserve seats. The system should:
1. Allow 4 passengers to book the first 4 available seats.
2. Check the status of seats at any time (whether they are booked or unbooked).
3. If a seat is already booked, throw an exception when trying to book it again.
4. If a seat is available, book it immediately.

// Implemtneted Throw Array.
*/

package Day_26;

import java.util.Scanner;

public class Task_Book_Ticket_Array {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		int[] Seats = new int[10];
		Scanner sc = new Scanner(System.in);
	    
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
				Seats[i] = i;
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
				if(Seats[SeatNo] == SeatNo)
				{
					System.out.println("The UnBooked Seats are -");
					for(int i = SeatNo + 1; i <= 10; i++) {
						System.out.print(i + " ");
					}
					System.out.println();
					throw new Exception("The Seat is booked");
				}	
			    else 
			    {
			    	Seats[SeatNo] = SeatNo;
			    	System.out.println("Seat booked");
			    }
			}	
			
		   }
		sc.close();
	}

}
