/* 
// Fourth Program - 

//Garbage Collection

// Object Class Methods Related to Garbage Collection:
// - equals()
// - toString()
// - finalize()
// - notify()
// - notifyAll()

// What is Garbage Collection?
// - Garbage Collection automatically removes unused objects from memory.
// - When an object is no longer referenced, it becomes eligible for Garbage Collection.

// Memory Allocation in Java:
// - `ClassName objectName;`  → Creates a reference (stored in heap memory).
// - `ClassName objectName = new ClassName();`  → Creates an object in heap memory.
// - `objectName = null;`  → The object is no longer referenced and becomes eligible for garbage collection.

// Garbage Collection Process:
// - `System.gc();` is a function that requests the JVM to run the Garbage Collector.
// - It internally calls the `finalize()` method before removing an object from memory.

// Understanding the `finalize()` Method:
// - `finalize()` is a method in the **Object** class (in the `java.lang` package).
// - It is **protected** because it is defined in the base `Object` class.
// - It is automatically called **before** an object is garbage collected.
// - It can be **overridden** to define custom cleanup actions before an object is destroyed.
// - `super.finalize();` calls the parent class's finalize method.
// - The `final` keyword is different from `finalize()`. The `final` keyword prevents modification, while `finalize()` is related to garbage collection.
 */

package Day_23;

public class Garbage_Collection {
	
//	public void name() {
//		System.out.println("Hello");
//	}
	
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Object is garbage Collected");
		//super.finalize();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Garbage_Collection g = new Garbage_Collection();
		g = null;
		System.gc();
		//g.name(); // Not Working.
	}

}
