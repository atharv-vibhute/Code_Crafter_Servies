/* 
// Third Program - 

// valueOf() Method -
**valueOf() Method in Java**:
- The `String.valueOf()` method **converts different data types** (char, int, double, boolean, etc.) **into a String**.
- It is a **static method** of the `String` class.
- Commonly used to **convert numbers and characters into Strings**.
*/


package Day_17;

public class Character_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		char c[] = {'H', 'E', 'L', 'L', 'O'};
		String s = String.valueOf(c);
		System.out.print(s);
	}
}