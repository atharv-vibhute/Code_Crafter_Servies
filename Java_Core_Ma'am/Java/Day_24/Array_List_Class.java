/*
Sixth Program - 
Passing a Class to an ArrayList

// 1. Create a class with global (instance) variables and a constructor.
// 2. Create an object with data and store it in an ArrayList.
// 3. Add the object to the ArrayList.
// 4. Use a for-each loop to print the data from the ArrayList.
//
// Reason: 
// - This demonstrates how to store and retrieve objects using an ArrayList.
// - Helps in handling multiple objects efficiently in Java.
*/

package Day_24;

import java.util.ArrayList;

public class Array_List_Class {
	int id;
	String name;
	
	public Array_List_Class(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Array_List_Class object = new Array_List_Class(10, "a");
		ArrayList<Array_List_Class> al = new ArrayList<>();
		al.add(object);
		
		for(Array_List_Class m:al) {
			System.out.println(m.id + " " + m.name);
		}
	}

}
