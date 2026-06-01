/* 
First Program - 

// Exception Handling

**What is Exception Handling in Java?**
- An **error** is an **unexpected event** that occurs during program execution.  
- **Errors** usually occur at **compile time or runtime** and **cannot be handled** (e.g., `OutOfMemoryError`).  
- **Exceptions** can be handled using **try-catch blocks** to prevent program crashes.  
- Exceptions are classified into two types:  
  1️) **System-Defined Exceptions (Built-in)** – Generated automatically by Java (e.g., `NullPointerException`).  
  2️) **User-Defined Exceptions (Custom)** – Created by programmers to handle specific scenarios (e.g., invalid input validation).  

### **Exception Handling Blocks in Java**
1️) **`try` Block:**  
   - The `try` block contains code that **may generate an exception**.  
2️) **`catch` Block:**  
   - The `catch` block is executed **only if an exception occurs in the `try` block**.  
  
 1) System-Defined Exceptions -
  public class SystemExceptionExample {
    public static void main(String[] args) {
        try {
            int result = 10 / 0; // Causes ArithmeticException
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("System-Defined Exception Caught: " + e);
        }
    }
}

  2) User-Definded Exceptions -
  // Custom exception class
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class UserDefinedExceptionExample {
    static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        } else {
            System.out.println("Valid age.");
        }
    }

    public static void main(String[] args) {
        try {
            validateAge(16); // Throws user-defined exception
        } catch (InvalidAgeException e) {
            System.out.println("User-Defined Exception Caught: " + e.getMessage());
        }
    }
}
*/

package Day_19;

public class Arithmatic_Exception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			System.out.println("Hello");
			int i = 10 / 0;
			System.out.println(i);
			System.out.println("Hi");
		} catch (Exception e) {
			System.out.println(e);
		}
	}

}
