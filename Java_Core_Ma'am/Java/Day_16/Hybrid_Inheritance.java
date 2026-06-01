/* 
Sixth Program - 
// Hybrid Inheritance

**What is Hybrid Inheritance in Java?**
- **Java does not support hybrid inheritance with classes** to avoid the **Diamond Problem**.
- **Hybrid inheritance** is a combination of **multiple inheritance** and **multilevel inheritance**.
- **Java supports hybrid inheritance using interfaces**.

### **How Hybrid Inheritance Works in Java**
- Hybrid inheritance occurs when a **single child class** inherits from **multiple parent interfaces** and also extends another class.
- Since Java does not allow multiple inheritance with classes, **interfaces are used to achieve hybrid inheritance**.

#### **Example Diagram**
Parent1    Parent2  
   |          |  
   \         /  
    \       /  
     \     /  
      Child  
     /     \  
    /       \  
Grandchild  Grandchild
*/


package Day_16;

interface A {
	void print();
}

interface B extends A {
	void show();
}

interface C extends A {
	void sys();
}

class D implements B, C {
	public void print() {
		System.out.println("A");
	}
	
	public void show() {
		System.out.println("B");
	}
	
	public void sys() {
		System.out.println("C");
	}
}

public class Hybrid_Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		D object = new D();
		object.print();
		object.show();
		object.sys();
	}

}
