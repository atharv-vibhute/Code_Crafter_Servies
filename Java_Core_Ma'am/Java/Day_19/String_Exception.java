/*  
Fifth Program - 

// String Length Exception  

**What is `StringIndexOutOfBoundsException` in Java?**  
- `StringIndexOutOfBoundsException` occurs when trying to **access an index that is out of range** in a string.  
- This is a **runtime exception** (unchecked exception).  
- It occurs if:  
  1️ Trying to access a character **beyond the string length**.  
  2️ Using `charAt(index)` with an **invalid index**.  
*/

package Day_19;

public class String_Exception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			String object = null;
			System.out.println(object.length());
		} catch(Exception e) {
			System.out.println(e);
		}
	}

}
