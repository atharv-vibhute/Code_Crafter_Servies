/* 
Second Program - String in Java

**What is a String?**
- A **String** is a sequence (group) of **characters**.
- In Java, **Strings are immutable**, meaning their values **cannot be changed** once created.
- Strings can be defined in **two ways**:

1️) **Using String Literals** (Stored in the **String Pool**, which is part of the Heap Memory)
   ```java
String s1 = "Hello";
 - Creates a string in the String Pool (which is part of the Heap Memory).
 - If the same string already exists, Java reuses the reference, avoiding duplicate objects.
 - This improves memory efficiency.

2️) Using the new Keyword (Stored in Heap Memory)
String s2 = new String("Hello");
 - Creates a new String object in Heap Memory (outside the String Pool).
 - Even if "Hello" already exists in the String Pool, a new object is created.
 - To move it to the String Pool, use s2.intern();. 
*/

package Day_17;

public class String_Define_Methods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "Java";
		s = s.concat("Hello");
		System.out.println(s);
	}

}
