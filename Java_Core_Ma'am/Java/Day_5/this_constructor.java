/*
 // Sixth Program -
 // Contructor Revoke -
 */

package Day_5;

public class this_constructor {
	
	this_constructor() {
		System.out.println("No Argument Consturctor");
	}
	
	this_constructor(String message) {
		this(); // Call the no-argument constructor first. Use this(i) to call a parameterized constructor.
		System.out.println("Paramiterized Contructor " + message);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		this_constructor object = new this_constructor("Hi");
	}

}
