/*  
Third Program - 

// Throw Exception  

**What is `throw` in Java?**  
- The `throw` keyword is used to **explicitly throw an exception** within a method.  
- It is used when we want to **manually trigger an exception** at a specific point in the program.  
- **Syntax:**  
  ```java
  throw new ExceptionType("Error Message");
  
Difference Between throw and throws
- throw creates and throws an exception inside a method.
- throws declares exceptions in the method signature.

Key Rules for throw
1️) throw is used inside a method or a block of code.
2️) Only one exception can be thrown at a time.
3️) After throw, no further statements in that block are executed.
4️) The throws keyword must be used in the method signature if throw is used for a checked exception.

🚨 Note: The throws keyword is not compulsory in the main function. It is only needed if main() does not handle a checked exception and needs to propagate it further. 
*/

package Day_20;

public class Throw_Exception {
	
	public static void vote(int age) throws Exception {
		if(age < 18) {
			throw new Exception("Age is not vaild");
		} else {
			System.out.println("Age is valid");
		}
	}

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Throw_Exception object = new Throw_Exception();
		object.vote(17);	
	}

}
