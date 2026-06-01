/* 
// First Program -
// Inheritance in Java:
// Inheritance is the process where a child class (subclass) inherits properties and behaviors (fields and methods) from a parent class (superclass).
// The `extends` keyword is used for class inheritance, while the `implements` keyword is used for interfaces.
// Inheritance promotes code reuse and establishes a parent-child relationship between classes.
//
// Types of Inheritance in Java:
// 1) Single Inheritance:
//    - A single child class inherits from one parent class.
//    - Example:
//          A (Child class)
//          ^
//          |
//          B (Parent Class)

// 2) Multilevel Inheritance:
//    - A chain of inheritance where a class inherits from another class, and another class inherits from it.
//    - Example:
//          A (Grandchild class)
//          ^
//          |
//          B (Child class)
//          ^
//          |
//          C (Parent Class)

// 3) Hierarchical Inheritance:
//    - Multiple child classes inherit from the same parent class.
//    - Example:
//          A      B (Child Classes)
//          ^      ^
//          |      |
//          C (Parent Class)

// 4) Hybrid Inheritance:
//    - A combination of two or more types of inheritance (e.g., hierarchical and multilevel).
//    - Java does not support hybrid inheritance with classes directly to avoid ambiguity (Diamond Problem).
//    - Hybrid inheritance is achieved using `interfaces` in Java because interfaces allow multiple inheritance without ambiguity.
//    - Example using interfaces:
//          A (Interface)      B (Interface)
//               ^               ^
//                \             /
//                 \           /
//                  C (Interface)
//                       ^
//                       |
//                    D (Class)

// 5) Multiple Inheritance (via Interfaces):
//    - A class can inherit from multiple interfaces to implement multiple behaviors.
//    - Java does not support multiple inheritance with classes to avoid the "Diamond Problem."
//    - Example:
//          A      B (Interfaces)
//          ^      ^
//           \    /
//            C (Implementing Class)

// Important Notes:
// - Java supports Single, Multilevel, and Hierarchical Inheritance with classes.
// - Hybrid and Multiple Inheritance are supported only using `interfaces`.
 */


package Day_5;

class Vehicle {
	void show() {
		System.out.println("Vehicle Class");
	}
}

class Car extends Vehicle {
	void print() {
		System.out.println("Car Class");
	}
}

public class Single_Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car object = new Car();
		object.print();
		object.show();
	}

}
