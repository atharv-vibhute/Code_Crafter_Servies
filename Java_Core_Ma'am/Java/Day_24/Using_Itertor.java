/*
Eighth Program - 

Using Iterator

// 1. Create an ArrayList and add data to it.
// 2. Create an Iterator to traverse the ArrayList.
// 3. Use a while loop to iterate through the list and print the data.
//
// Syntax: 
// Iterator<Integer> it = list.iterator();
//
// Reason:
// - The Iterator helps in sequentially accessing elements in a collection.
// - It avoids modifying the list while iterating, preventing ConcurrentModificationException.
*/


package Day_24;

import java.util.Iterator;
import java.util.ArrayList;

public class Using_Itertor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> i = new ArrayList<Integer>();
		i.add(10);
		i.add(20);
		i.add(30);
		
		System.out.println(i);
		
		Iterator<Integer> l = i.iterator();
		
		while(l.hasNext()) {
			System.out.println(l.next());
		}
	}

}