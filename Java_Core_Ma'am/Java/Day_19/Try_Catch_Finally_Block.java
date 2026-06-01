/*  
Ninth Program - 

// Try-Catch-Finally Block  

**What is Try-Catch-Finally in Java?**  
- The `try` block contains code that **may generate an exception**.  
- The `catch` block **handles the exception** if it occurs.  
- The `finally` block **always executes**, whether an exception occurs or not.  
- The `finally` block **must always come after the last `catch` block`**, if present.  
- If `System.exit(0)` is called inside a `try` or `catch` block, the **`finally` block does not execute** because the program terminates immediately.  
*/

package Day_19;

public class Try_Catch_Finally_Block {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			System.out.println("Try Block");
			int i = 10 / 0;
			System.out.println(i);
		} catch(Exception e) {
			System.out.println("Catch Block");
			System.out.println(e);
		} finally {
			System.out.println("Finally Block");
			System.exit(0);
			System.out.println("Code will not run");
		}
	}

}
