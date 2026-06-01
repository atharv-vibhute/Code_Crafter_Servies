/*
 // Third Program -
 // Average calculated and accessed using an object.
 //
 // Explanation:
 // - The `Average_by_Object` class contains instance variables (`g`, `h`, and `i`).
 // - The average is calculated in the instance variable `i`.
 // - To access the value of `i`, an object of the class is created in the `main` method.
 // - Using the object reference, the value of `i` is printed to the console.
*/

package Day_1;

public class Average_by_Object {
	
	double g = 63.5896;
	double h = 96.3256;
	double i = (g + h)/2;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Average_by_Object j = new Average_by_Object();
		System.out.println(j.i);
	}

}
