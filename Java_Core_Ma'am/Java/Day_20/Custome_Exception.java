/*  
Seventh Program - 

// Custom Exception  

**What is a Custom Exception in Java?**  
- A **custom exception** is a user-defined exception created by extending the `Exception` class.  
- It allows developers to create meaningful exceptions **specific to their application logic**.  

### **How to Create a Custom Exception?**  
1️) Create a class that **extends `Exception`** (for checked exceptions) or `RuntimeException` (for unchecked exceptions).  
2️) Define a **constructor** that takes a message and passes it to the `Exception` superclass using `super()`.  
3️) Use the custom exception in a method and **throw it when needed**.  
4️) Handle the exception using **try-catch** in the `main()` method.  
*/

package Day_20;

class InvalidAgeException extends Exception {
		
	public InvalidAgeException(String str) {
		super(str);
	}
	
}

public class Custome_Exception {
	static void validate(int age) throws InvalidAgeException {
		if(age <18) {
			throw new InvalidAgeException("Not Valid");
		}
		else {
			System.out.println("Valid Age");
		}
	}

	public static void main(String[] args) throws InvalidAgeException {
		validate(12);
	}
}
