/*
 // Fifth Program -
 // Displaying personal information using a function.
 //
 // Explanation:
 // - The `Personal_Information_by_Function` class contains a method (`show`) to display personal information.
 // - The `show` method defines local variables (`Name`, `Phone_Number`, and `email`) to store the information.
 // - The `main` method creates an object of the class and calls the `show` method to display the information.
 //
 // Key Points:
 // - The `show` method encapsulates the logic for displaying personal information.
 // - Local variables are used within the `show` method to store the data temporarily.
 // - The function is invoked using an object of the class in the `main` method.
 */

package Day_1;

public class Personal_Information_by_Function {
	
	public void show() {
		String Name = "Chinmay Patil";
		long Phone_Number = 999999999l;
		String email = "chinmaypatil@gmail.com";
		
		System.out.println(Name);
		System.out.println(Phone_Number);
		System.out.println(email);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Personal_Information_by_Function l = new Personal_Information_by_Function();
		l.show();
	}

}
