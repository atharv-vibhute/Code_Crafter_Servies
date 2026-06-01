/* 
Sixth Program - 

== (Equal to Equal to) Method

**== (Equality Operator) in Java**
- The `==` operator is used to **compare memory references** (not content).
- It checks whether **two String references point to the same object in memory**.
- It does **not** compare the actual content of the strings.

### **String Storage in Java**
1️) **String Literals (`"Hello"`)**:
   - Stored in the **String Pool** (inside Heap Memory).
   - If a string already exists in the pool, Java **reuses the reference** instead of creating a new object.

2️) **String Objects (`new String("Hello")`)**:
   - Created in **Heap Memory** (outside the String Pool).
   - Even if the same value exists in the String Pool, Java **creates a new object**.
   - The object will not be **automatically added to the String Pool**, unless `.intern()` is used.

### **Comparison with `==` Operator**
- `==` returns **true** if two references point to the same object.
- `==` returns **false** if they are different objects, even if the content is the same.
*/


package Day_17;

public class Equal_to_Equal_to {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "Hello";
		String s2 = new String("Hello");
		String s3 = "Java";
		String s4 = "Java";
		String s5 = new String("Hello");
		
		System.out.println(s1 == s2);
		System.out.println(s2 == s5);
		System.out.println(s1 == s3);
		System.out.println(s3 == s4);
		System.out.println(s2 == s5);
	}

}
