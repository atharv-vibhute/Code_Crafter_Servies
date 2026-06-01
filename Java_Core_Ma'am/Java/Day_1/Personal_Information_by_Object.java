/*
 // Fourth Program -
 // Displaying personal information using an object.
 //
 // Explanation:
 // - The `Personal_Information_by_Object` class contains instance variables (`Name`, `Phone_Number`, and `email`) to store personal information.
 // - An object of the class is created in the `main` method to access and display the values of these instance variables.
 // - Each value is printed using the object reference.
 //
 // Key Points:
 // - Instance variables store personal information such as name, phone number, and email.
 // - The object of the class provides access to these variables.
 */

package Day_1;

public class Personal_Information_by_Object {
	
	String Name = "Chinmay Patil";
	long Phone_Number = 999999999l;
	String email = "chinmaypatil@gmail.com";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Personal_Information_by_Object k = new Personal_Information_by_Object();
		System.out.println(k.Name);
		System.out.println(k.Phone_Number);
		System.out.println(k.email);
	}

}
