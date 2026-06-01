/*  
Fourth Program - 

// Try-Catch Without `throws`  

**What is Try-Catch in Java?**  
- The `try` block contains code that **may generate an exception**.  
- The `catch` block **handles the exception** and prevents the program from crashing.  
- After the `catch` block, the **remaining code continues executing normally**.  
- In this case, we do **not use the `throws` keyword** in the method signature or `main` function because the exception is **handled inside the method itself**.  
*/

package Day_20;

public class Throws_Exception_try_catch {
	
	void show() {
		try {
			int i = 10 / 0;
			System.out.println(i);
		} catch(Exception e) {
			System.out.println("catch method");
			System.out.println(e);
		}
		
		System.out.println("Try Catch");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Throws_Exception_try_catch object = new Throws_Exception_try_catch();
		object.show();
	}

}
