/*
Fourth Program - 
// Overloading

// Polymorphism

**Polymorphism** means "many forms." It allows the same method name to be used in different ways.

**Compile-time Polymorphism (Method Overloading)**
- Also known as **Method Overloading / Static Binding / Early Binding**.
- Method overloading occurs when multiple methods have the **same name** but **different parameters**.

### Cases of Overloading:
1️ **Method Overloading**:  
   - Same method name but **different number of parameters** OR  
   - Same number of parameters but **different data types**.

2️ **Constructor Overloading**:  
   - Same class constructor but **different parameters** (number or data type).  
*/

package Day_14;

public class Overloading {
	
	void demo() {
		System.out.println("1");
	}
	
	void demo(int num) {
		System.out.println(num);
	}
	
	void demo(String num) {
		System.out.println(num);
	}
	
	void demo(int num, int number) {
		System.out.println(num + number);
	}
	
	Overloading() {
		System.out.println("Constructor");
	}
	
	Overloading(int n) {
		System.out.println(n);
	}
	
	Overloading(int n, int y) {
		System.out.println(n * y);
	}
	
	Overloading(String n) {
		System.out.println(n);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Overloading object = new Overloading();
		object.demo();
		object.demo(8);
		object.demo("5");
		object.demo(3, 5);
		
		Overloading num = new Overloading("r");
		Overloading n = new Overloading(2);
		Overloading Nu = new Overloading(9, 7);
	}

}
