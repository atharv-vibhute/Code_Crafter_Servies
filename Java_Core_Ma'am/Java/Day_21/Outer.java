/*  
Second Program - 

// Local Inner Class  

**What is a Local Inner Class in Java?**  
- A **local inner class** is a class **declared inside a method**.  
- It can **access private data** of the enclosing class.  
- To use a local inner class, we **create an object inside the method** where it is defined.  
- In `main()`, we create an **outer class object** to call the method containing the local inner c - Itlass.  
### **Key Features of Local Inner Class**  
1️) Defined **inside a method** of the outer class.  
2️) Cannot have **static members** (except constants).  
3️) Can **access private data** of the outer class.  
4️) Instantiated **inside the method** where it is defined.  
*/

package Day_21;

public class Outer {
	private int data = 30;
	
	void display() {
		class local {
			void msg() {
				System.out.println(data);
			}
		}
		
		local object = new local();
		object.msg();
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Outer o = new Outer();
		o.display();
	}

}
