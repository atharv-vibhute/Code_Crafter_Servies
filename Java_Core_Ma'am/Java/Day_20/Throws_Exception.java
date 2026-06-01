/*  
First Program - 

// Throws Exception - 

**What is `throws` in Java?**  
- The `throws` keyword is used to **declare exceptions** in a method signature.  
- It allows a method to **propagate exceptions forward** instead of handling them directly.  
- **Exception Propagation:** If an exception occurs in a method, it propagates to the **calling method**, and so on, until it is caught or the program terminates.  
- To use `throws`, specify the **exception class** that the method may throw.  
- The `throws` keyword is **not compulsory for the `main` method**, but it can be used if the `main` method does not handle exceptions directly.  

### **Key Rules for `throws`**  
1️) If a method **can throw a checked exception**, it must be declared using `throws`.  
2️) `throws` only **declares the exception** but does not handle it.  
3️) The **calling method** must handle or further propagate the exception.  
*/

package Day_20;

public class Throws_Exception {
	
	void show() throws Exception {
		int i = 10 /0;
		System.out.println(i);
	}

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Throws_Exception object = new Throws_Exception();
		object.show();
	}

}
