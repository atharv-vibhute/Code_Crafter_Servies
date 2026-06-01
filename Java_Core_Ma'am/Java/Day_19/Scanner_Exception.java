/*  
Second Program -

 // Scanner Class Exception  

**What is a Scanner Class Exception in Java?**  
- The `Scanner` class is used to **take user input** from the console in Java.  
- If the `Scanner` class is **not imported**, a **compilation error** occurs (`Cannot find symbol`).  
- If an issue occurs while reading input (e.g., closed scanner, invalid input type), an **exception** is thrown.  

### **Common Exceptions in `Scanner` Class**  
1️ **`java.util.InputMismatchException`** → Occurs when input type does not match the expected type.  
2️ **`IllegalStateException`** → Occurs when attempting to use a closed `Scanner` object.  
*/


package Day_19;

import java.util.Scanner;

public class Scanner_Exception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the Integer: ");
			int i = sc.nextInt();
			System.out.println(i);
		} catch(Exception e) {
			System.out.println(e);
		}
	}

}
