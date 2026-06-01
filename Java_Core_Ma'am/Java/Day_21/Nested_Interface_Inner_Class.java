/*  
Sixth Program - 

// Nested Interface - 

**What is a Nested Interface in Java?**  
- A **nested interface** is an interface **defined inside another interface**.  
- The **outer interface** can declare methods, and the **inner interface** can also have its own methods.  
- To implement the nested interface, use the **`implements` keyword** with the syntax:  
  ```java
  class MyClass implements OuterInterface.InnerInterface { }
The nested interface can be accessed using OuterInterface.InnerInterface.
*/

package Day_21;

interface A {
	void show();
	
	interface B {
		void msg();
	}
}

class demo implements A.B {
	public void show() {
		System.out.println("Show");
	}
	
	public void msg() {
		System.out.println("Message");
	}
}

public class Nested_Interface_Inner_Class {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		demo object = new demo();
		object.show();
		object.msg();
	}

}
