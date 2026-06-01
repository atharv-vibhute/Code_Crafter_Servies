/*
First Program - 

// Intern Method

**intern() Method in Java**:
- The `intern()` method is used to convert a **String object** into a **String literal**.
- It ensures that **identical string values share the same memory location** in the **String pool**.
- If the string is already in the **string pool**, it returns the reference to that existing string.
- This helps **save memory** and **improves performance**.

### When to Use `intern()`?
- When you want to **ensure that two identical strings share the same reference**.
- Useful for **reducing memory consumption** when working with a large number of duplicate strings.
*/


package Day_18;

public class Intern_Method {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "Hello";
		String object1 = new String("Hello");
		String object2 = object1.intern();
		
		System.out.println(s == object1);
		System.out.println(s == object2);
	}

}
