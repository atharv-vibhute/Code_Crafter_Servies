/*
// Second Program -
// Types of Constructors Based on Arguments:
// 1) No-Argument Constructor:
//    - This constructor does not have any parameters.
//    - It initializes the object with default or predefined values.

// 2) Parameterized Constructor (Argumented Constructor):
//    - This constructor accepts one or more parameters (arguments).
//    - It is used to initialize the object with specific values provided at the time of object creation.
*/

package Day_4;

public class Argument_Types_Constructors {
	
	String name = "Pranav";
	
	public Argument_Types_Constructors() {
		System.out.println("No Arugment Constructor");
	}
	
	public Argument_Types_Constructors(String message) {
		System.out.println("Argumented Constructor");
		System.out.println("Constructor is calling..!");
		System.out.println(message);
	}
	
	void getName() {
		System.out.println(name);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Argument_Types_Constructors object1 = new Argument_Types_Constructors("Hi");
		object1.getName();
		Argument_Types_Constructors object2 = new Argument_Types_Constructors();
	}

}
