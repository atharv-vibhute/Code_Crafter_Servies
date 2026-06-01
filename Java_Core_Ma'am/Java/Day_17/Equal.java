/* 
Fifth Program - 

// equals() Method - 

**equals() Method in Java**:
- The `equals()` method **compares the content (value) of two strings**, not their memory addresses.
- It performs a **case-sensitive** comparison.
- If the content of both strings is the same, it returns `true`; otherwise, it returns `false`.

**Syntax:**
```java
boolean result = string1.equals(string2);
*/

package Day_17;

public class Equal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "Hello";
		String s2 = new String("Hello");
		String s3 = "Java";
		
		System.out.println(s1.equals(s2));
		System.out.println(s1.equals(s3));
	}

}
