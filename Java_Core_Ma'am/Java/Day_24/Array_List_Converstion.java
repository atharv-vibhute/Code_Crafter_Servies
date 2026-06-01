/*
Fifth Program - 
Converting an ArrayList into a Wrapper Class

// An ArrayList can be converted into an array using a for-each loop, 
// freeing it from the ArrayList structure.
*/


package Day_24;

import java.util.ArrayList;

public class Array_List_Converstion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		System.out.println(al);
		
		for(Integer i:al)
		
		System.out.println(i);
		
	}

}
