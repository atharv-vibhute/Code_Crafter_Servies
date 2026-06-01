/* 
Eighth Program - 

// compareTo() Method

**compareTo() Method in Java**
- The `compareTo()` method **compares two strings lexicographically** (dictionary order).
- It **does not** compare only the first letter; it compares the **entire string character by character**.
- It returns:
  - `0` → if both strings are **equal**.
  - A **positive number** → if the first string is **greater** than the second (comes later in dictionary order).
  - A **negative number** → if the first string is **less** than the second (comes earlier in dictionary order).

**Syntax:**
```java
int result = string1.compareTo(string2);

Example -

---

### ✅ **Example Code for `compareTo()`**
```java
public class CompareToExample {
    public static void main(String[] args) {
        String s1 = "Apple";
        String s2 = "Banana";
        String s3 = "Apple";
        String s4 = "Aardvark";

        // Comparing strings lexicographically
        System.out.println(s1.compareTo(s2)); // Negative (-1) → "Apple" comes before "Banana"
        System.out.println(s1.compareTo(s3)); // 0 → "Apple" is equal to "Apple"
        System.out.println(s1.compareTo(s4)); // Positive (15) → "P" in "Apple" comes after "A" in "Aardvark"
    }
}
*/

package Day_17;

public class CompareTo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "Hello";
		String s2 = new String("Hello");
		String s3 = "Java";
		String s4 = "Java";
		String s5 = new String("Hello");
		
		System.out.println(s1.compareTo(s3));
		System.out.println(s1.compareTo(s2));
		System.out.println(s3.compareTo(s4));
		System.out.println(s2.compareTo(s5));
	}

}
