/* 
Seventh Program - 

// equalsIgnoreCase() Method

**equalsIgnoreCase() Method in Java**
- The `equalsIgnoreCase()` method **compares two strings** while **ignoring case differences**.
- It **only checks the content** and **does not consider uppercase or lowercase letters**.
- Returns **true** if the strings are equal **regardless of case**, otherwise returns **false**.

**Syntax:**
```java
boolean result = string1.equalsIgnoreCase(string2);
*/

package Day_17;

public class Equal_Igonre_Case {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "Hello";
		String s2 = "HELLO";
		String s3 = new String("Java");
		String s4 = new String("JAVA");
		
		System.out.println(s1.equals(s2));
		System.out.println(s1.equalsIgnoreCase(s2));
		System.out.println(s3.equals(s4));
		System.out.println(s3.equalsIgnoreCase(s4));
	}

}
