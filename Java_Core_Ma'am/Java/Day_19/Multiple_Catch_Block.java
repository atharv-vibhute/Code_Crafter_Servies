/*  
Seventh Program - 

// Multiple Catch Blocks  

**What are Multiple Catch Blocks in Java?**  
- A **single `try` block** can be followed by **multiple `catch` blocks** to handle different types of exceptions.  
- **Only one catch block executes**, and it is the **first one that matches the exception**.  
- The **first `catch` block** should handle the **most specific exception**.  
- The **second `catch` block** should handle a **more general exception** (`Exception`).  
- The **third `catch` block** can handle **all exceptions and errors** using `Throwable`.  

### **Rules for Multiple Catch Blocks**  
1️ The **most specific** exception should be caught **first**.  
2️ The **more general** exceptions (`Exception`, `Throwable`) should be **placed last**.  
3️ If a general exception is placed before a specific one, it will cause a **compilation error (unreachable code).**  
*/

package Day_19;

public class Multiple_Catch_Block {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			System.out.println("Try Block");
			int i = 10 / 0;
			System.out.println(i);
		} catch(ArithmeticException e) {
			System.out.println("Arithmatic Exception Block");
			System.out.println(e);
		} catch(Exception e) {
			System.out.println("Exception Block");
			System.out.println(e);
		} catch(Throwable e) {
			System.out.println("Thrwoable Block");
			System.out.println(e);
		}

	}

}
