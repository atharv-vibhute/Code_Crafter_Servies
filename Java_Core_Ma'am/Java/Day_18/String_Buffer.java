/* 
Third Program - 

// StringBuffer

**What is StringBuffer in Java?**
- A `String` is **immutable** in Java, meaning its value **cannot be changed** once created.
- `StringBuffer` is **mutable**, meaning its value **can be changed** without creating a new object.
- `StringBuffer` is a **class** in Java that provides **modifiable string objects**.
- `StringBuffer` is **thread-safe** because its methods are **synchronized**, unlike `StringBuilder`, which is not.
- `StringBuffer` allows **only one thread** to modify the string at a time, making it suitable for **multi-threaded environments**.
- `String` consumes **more memory** because every modification creates a **new object**, whereas `StringBuffer` is **memory-efficient** since it modifies the same object.
*/

package Day_18;

public class String_Buffer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer sb = new StringBuffer("Hello");
		System.out.println(sb);
		sb.append("Java");
		System.out.println(sb);
	}

}
