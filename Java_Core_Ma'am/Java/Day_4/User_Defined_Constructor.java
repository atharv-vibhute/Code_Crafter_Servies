/* 
// First Program -
// Constructor in Java:
// A constructor is a special type of function in Java used to initialize objects of a class when they are created.
// Key Properties of a Constructor:
// 1. It has the same name as the class.
// 2. It has no return type, not even `void`.
// 3. It cannot return a value (unlike methods).
// 4. It is automatically called when an object of the class is created.
// 5. Initialization logic can be written inside the constructor, while variables and methods can be declared outside it.

// Types of Constructors:
// 1) Default Constructor:
//    - A default constructor is a no-argument constructor automatically provided by the compiler 
//      if no user-defined constructor exists in the class.
//    - It initializes instance variables with their default values (e.g., 0 for int, null for String).

// 2) User-Defined Constructor:
//    - A user-defined constructor is explicitly defined by the programmer to initialize an object
//      with specific values or perform custom logic during object creation.
*/

package Day_4;

public class User_Defined_Constructor {
	
	public User_Defined_Constructor() {
		System.out.println("User Defined Constructor");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		User_Defined_Constructor c = new User_Defined_Constructor();
	}

}
