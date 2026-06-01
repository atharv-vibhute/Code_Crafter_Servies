/*
 // Fifth Program - 
 // this keyword -
 // The `this` keyword in Java refers to the current object and is used in the following scenarios:
 // 
 // 1) **Value Invocation (Instance Variable Assignment)**: 
 //    - It differentiates between instance (global) variables and local variables when they have the same name. 
 //    - Example: `this.i = i;` assigns the value of the local parameter `i` to the instance variable `i`.
 // 
 // 2) **Constructor Invocation**: 
 //    - The `this()` method is used to invoke another constructor of the same class, enabling constructor chaining.
 //    - Example: `this();` for a no-argument constructor or `this(params);` for a parameterized constructor.
 // 
 // 3) **Method Invocation**: 
 //    - It is used to call another method within the same class.
 //    - Example: `this.someMethod();` invokes the `someMethod` of the current object.
 // 
 // Note:
 // - `this` cannot be used in static methods, as static methods belong to the class and not to an instance of the class.
 */

package Day_5;

public class this_value {
	
	int i = 90;
	
	public this_value() {
		System.out.println("Default Constructor " + i);
	}
	
	public this_value(int i) {
		System.out.println(i);
		this.i = i; // Assigns the value of the local parameter `i` to the global (instance) variable `i`
		System.out.println(this.i);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		this_value object1 = new this_value();
		this_value object2 = new this_value(10);
	}

}
