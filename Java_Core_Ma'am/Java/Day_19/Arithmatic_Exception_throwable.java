/* 
Third Program - 

// Throwable Exception

**What is the `Throwable` Class in Java?**
- In Java, **`Throwable`** is the **superclass** of all errors and exceptions.
- The **`Exception`** class is a **subclass** of `Throwable`.
- The `Throwable` class is used for **handling both exceptions and errors**.
- The `Exception` class is used specifically for **handling recoverable exceptions**.

### **Hierarchy of Throwable in Java**
            Throwable  
            /       \  
      Exception     Error  
      /       \  
Checked     Unchecked
Exception   Exception

- **Checked Exceptions** (Must be handled): `IOException`, `SQLException`, etc.  
- **Unchecked Exceptions** (Runtime errors): `ArithmeticException`, `NullPointerException`, etc.  
- **Errors** (Cannot be handled): `OutOfMemoryError`, `StackOverflowError`, etc.
*/

package Day_19;

public class Arithmatic_Exception_throwable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int i = 10 / 0;
			System.out.println(i);
		} catch(Throwable e) {
			System.out.println(e);
		}
	}

}
