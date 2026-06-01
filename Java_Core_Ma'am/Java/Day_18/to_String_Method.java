/* 
Second Program - 

// Object Methods

**What are Object Methods in Java?**
- Every class in Java **implicitly inherits from the `Object` class**, which provides common methods.
- These methods can be **overridden** or used for various operations, such as:
  - Returning string representations (`toString()`).
  - Comparing objects (`equals()`).
  - Synchronization (`wait()`, `notify()`, `notifyAll()`).
  - Garbage collection handling (`finalize()`).  

### **Common Methods of the `Object` Class**
1️) `equals(Object obj)` → Compares two objects for **content equality**.  
2️) `toString()` → Returns a **string representation** of the object.  
3️) `hashCode()` → Returns a unique **integer hash code** for an object.  
4️) `notify()` → Wakes up **one** thread waiting on the object (used in multithreading).  
5️) `notifyAll()` → Wakes up **all** waiting threads on an object.  
6️) `wait()` → Makes the current thread wait **until `notify()` or `notifyAll()` is called**.  
7️) `finalize()` → Called by the Garbage Collector **before an object is removed from memory** (⚠ Deprecated in Java 9).  

### **Key Notes:**
- **We can override Object class methods**, such as `toString()`, `equals()`, and `hashCode()`.
- **Return statements are always present in methods that return a value.**
- **Methods should be declared with the `public` access modifier when overriding.**
*/

package Day_18;

class demo {
	int id;
	String name;
	
	demo(int id, String name) {
		this.id = id;
		this.name = name;
	}
	
	public String toString() {	// Important for Interviews - equals(), toString(), notify(), notifyAll(), wait(), finalize().
		return id + " " + name;
	}
}

public class to_String_Method {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		demo object = new demo(1, "Sanjay");
		System.out.println(object);
	}

}
