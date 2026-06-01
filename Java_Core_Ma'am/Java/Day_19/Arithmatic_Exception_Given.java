/*  
Fourth Program - 

// Arithmetic Exception  

**What is an Arithmetic Exception in Java?**  
- `ArithmeticException` is a **specific type of exception** that occurs when an **illegal arithmetic operation** is performed.  
- This exception is part of **Java’s built-in exception hierarchy**.  
- It is an **unchecked exception**, meaning it occurs at **runtime** and does not need to be explicitly handled.  

### **Common Causes of `ArithmeticException`**  
1️ **Division by zero (`/` or `%`)**  
2️ **Overflow in integer calculations**  
3️ **Invalid mathematical operations**  
*/

package Day_19;

public class Arithmatic_Exception_Given {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int i = 10 / 0;
			System.out.println(i);
		} catch(ArithmeticException e) {
			System.out.println(e);
		}
	}

}
