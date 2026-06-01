/* 
Fifth Program - 

// Final Keyword -

**What is the `final` keyword in Java?**
- The `final` keyword can be used with **variables, methods, and classes**.
- A **final variable** cannot be reassigned after initialization (it becomes a constant).
- A **final method** cannot be overridden by subclasses.
- A **final class** cannot be inherited.
*/

package Day_18;

final class dem {
	void show() {
		System.out.println("Final keyword");
	}
}

public class final_keyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		dem object = new dem();
		object.show();
	}

}
