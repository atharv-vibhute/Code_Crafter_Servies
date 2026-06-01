/* First Program 
 // Abstraction

**Abstraction**:
- Abstraction means **showing only necessary data** and **hiding unnecessary details**.
- In Java, **abstraction** is achieved using **abstract classes** and **abstract methods**.

### **Key Points About Abstraction**:
1. **Abstract Class**:
   - An **abstract class** is declared with the **`abstract`** keyword.
   - **Abstract classes cannot be instantiated** (we cannot create objects directly from abstract classes).
   
2. **Abstract Methods**:
   - **Abstract methods** are methods that do not have a body and are declared with the **`abstract`** keyword.
   - An abstract class **must** have at least one **abstract method** to be considered abstract.
   - **If a class has abstract methods, it must be declared as abstract**.

3. **Abstraction Level**:
   - **0% abstraction** occurs when all methods in an abstract class have a body (i.e., it behaves like a regular class).
   - **100% abstraction** occurs when all methods in an abstract class are declared without a body (i.e., only method signatures are provided).
   
4. **Inheritance**:
   - Abstract classes are used to **create a blueprint** for other classes. The child class **extends** the abstract class and provides implementation for the abstract methods.
   
5. **Cannot Instantiate Abstract Class**:
   - You cannot create an **object** of an abstract class directly.
   - You must instantiate a subclass that implements all the abstract methods.

*/


package Day_16;

abstract class diagram {
	void print() {
		
	}
}

class circle extends diagram {
	void print() {
		System.out.println("Circle");
	}
}

public class Abstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		circle object = new circle();
		object.print();
	}

}
