/* 
Fourth Program - 

// StringBuilder

**What is StringBuilder in Java?**
- A `String` is **immutable** in Java, meaning its value **cannot be changed** once created.
- `StringBuilder` is **mutable**, meaning its value **can be changed** without creating a new object.
- `StringBuilder` is a **class** in Java that provides **modifiable string objects**.
- `StringBuilder` is **not thread-safe** because its methods are **not synchronized**, making it **faster** than `StringBuffer`.
- `StringBuffer` is **thread-safe** because its methods are **synchronized**, making it suitable for **multi-threaded environments**.
- `StringBuilder` is **more efficient** than `StringBuffer` for **single-threaded applications**.
- `String` consumes **more memory** because every modification creates a **new object**, whereas `StringBuilder` is **memory-efficient** since it modifies the same object.
*/

package Day_18;

public class String_Builder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuilder sb = new StringBuilder("Hello");
		System.out.println(sb);
		sb.append("Java");
		String s = new String("Hi");
		System.out.println(s);
	}

}
