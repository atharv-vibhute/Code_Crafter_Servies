/* First Program -
 // Overriding

## Polymorphism

**Polymorphism** means "many forms." It allows the same method name to be used in different ways.

### **Run-time Polymorphism (Method Overriding)**
- Also known as **Method Overriding / Dynamic Binding / Late Binding**.
- Method overriding occurs when a **child class provides a new implementation** of a method that is already defined in the **parent class**.
- The method signature (name and parameters) **must be the same** in both the parent and child classes.
- **`super` keyword** is used to call the parent class method from the child class.
- **Constructors cannot be overridden**, but the `super()` keyword can be used to call a parent class constructor.

### **Best Practices**
- More objects consume more memory, so try to minimize object creation and use **methods effectively** within a class.
*/


package Day_15;

class parent {
	void show(int number) {
		System.out.println("Parent Number: " + number);
	}
	
	parent() {
		System.out.println("Parent Class Constructor");
	}
}

class child extends parent {
	void show(int number) {
		System.out.println("Child Number: " + number);
		super.show(10);
	}
	
	child() {
		System.out.println("Child Class Constructor");
	}
}

public class Overriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		child object = new child();
		object.show(20);
	}

}
