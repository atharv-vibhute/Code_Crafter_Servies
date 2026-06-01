/* 
Fourth Program - 

// Interface

**What is an Interface in Java?**
- An **interface** is used to achieve **100% abstraction** in Java.
- In an interface, **we cannot create objects**.
- An interface **only declares method names**; it does **not provide method bodies**.
- We **override interface methods** in a **normal class** (concrete class) that implements the interface.
- All methods in an interface are **implicitly `public` and `abstract`**.
- All variables in an interface are **implicitly `public`, `static`, and `final`**.
- We use the **`implements`** keyword to implement an interface in a class.
*/

package Day_16;

interface Demo {
	void fly();
}

class bird implements Demo {
	public void fly() {
		System.out.println("Bird Fly");
	}
}

public class Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		bird s = new bird();
		s.fly();
	}

}
