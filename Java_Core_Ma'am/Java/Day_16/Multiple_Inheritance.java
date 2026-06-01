/*
Fifth Program - 

// Multiple Inheritance

**What is Multiple Inheritance in Java?**
- **Multiple inheritance** occurs when a **single child class inherits from two parent classes**.
- **Java does not support multiple inheritance with classes** to avoid the **Diamond Problem**.
- However, **Java supports multiple inheritance using interfaces**.

### **How Java Achieves Multiple Inheritance?**
- A class can **implement multiple interfaces** to achieve multiple inheritance.
- Since interfaces **do not contain method implementations** (only declarations), there is no ambiguity in method resolution.

### **Multiple Inheritance Using Interfaces in Java**
Parent1      Parent2  
   |           |  
   \          /  
    \        /  
    ChildClass (Implements both Parent1 and Parent2)
*/

package Day_16;

interface fish {
	void swim();
}

interface animal {
	void eat();
}

class crocodile implements fish, animal {
	public void swim() {
		System.out.println("Crocodile can swim.");
	}
	
	public void eat() {
		System.out.println("Crocodile can eat.");
	}
}

public class Multiple_Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		crocodile Object = new crocodile();
		Object.swim();
		Object.eat();
	}

}
