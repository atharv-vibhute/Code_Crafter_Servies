/* 
Fourth Program - 

// length() Method - 

**length() Method in Java**
- The `length()` method **returns the total number of characters** in a string.
- It **includes spaces, punctuation, and special characters**.
- It **does not count the null character (`\0`)** like in some other languages (e.g., C).

**Syntax:**
```java
int length = stringVariable.length();
*/

package Day_17;

import java.util.Iterator;

public class String_Length {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "Nipani";
		String s2 = new String("Kagal");
	
		System.out.println(s1.length());
		System.out.println(s2.length());
	}

}
