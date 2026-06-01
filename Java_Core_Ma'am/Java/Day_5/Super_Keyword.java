/*
 // Fourth Program - 
 // Super Keyword:
 // - The `super` keyword in Java is used to access members (methods, variables, or constructors) of the parent class.
 // - Common uses of `super`:
 //   1) Call a parent class method if it is overridden in the child class.
 //   2) Access parent class variables if hidden by child class variables.
 //   3) Call the parent class constructor.
 //
 // Example:
 //   class Parent {
 //       void display() {
 //           System.out.println("This is the Parent class method.");
 //       }
 //   }
 //
 //   class Child extends Parent {
 //       void display() {
 //           System.out.println("This is the Child class method.");
 //       }
 //
 //       void show() {
 //           super.display(); // Call the Parent class method
 //       }
 //   }
 //
 //   public class Main {
 //       public static void main(String[] args) {
 //           Child child = new Child();
 //           child.display(); // Output: This is the Child class method.
 //           child.show();    // Output: This is the Parent class method.
 //       }
 //   }
 */

package Day_5;

class parent {
	void show() {
		System.out.println("Parent Class");
	}
	
	void write() {
		System.out.println("Parent Class Write");
	}
}

class child extends parent {
	void show() {
		System.out.println("Child Class");
	}
	
	void print() {
		super.show();
	}
}

public class Super_Keyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		child object = new child();
		object.print();
		object.show();
		object.write();
	}

}
