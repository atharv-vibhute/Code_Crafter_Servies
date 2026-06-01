/*
Third Program - 

Multiple Inheritance
- Multiple Inheritance means a single child class inherits from two parent classes.
- Java **does not support** Multiple Inheritance with classes due to the **Diamond Problem**.
- However, Multiple Inheritance can be achieved in Java using **interfaces**.

What is the Diamond Problem?
- The Diamond Problem occurs in Multiple Inheritance when a child class inherits from two parent classes that have a common method.
- This creates **ambiguity** because the compiler cannot determine which method to inherit.
- Java **avoids this problem** by **disallowing Multiple Inheritance with classes** but **allowing it with interfaces**.
*/

package Day_14;

class parent1 {
	void show() {
		System.out.println("Parent1");
	}
}

class parent2 {
	void show() {
		System.out.println("Parent2");
	}
}

class child extends parent1, parent2 {
	void print() {
		System.out.println("Multiple Inheritance");
	}
}

public class Multiple_Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		child object = new child();
		object.show();
		object.print();
	}

}
