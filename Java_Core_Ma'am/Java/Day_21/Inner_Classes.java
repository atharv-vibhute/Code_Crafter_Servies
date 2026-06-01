/*  
First Program - 

// Member Inner Class - 

**What is an Inner Class in Java?**  
- An **inner class** is a class **defined inside another class**.  
- It is also known as a **nested class**.  

**What is a Member Inner Class?**  
- A **member inner class** is a **non-static class** defined inside another class.  
- It can **access private members** of the outer class.  
- To use a member inner class, we **first create an object of the outer class**, then **use it to create an inner class object**.  

### **Key Features of Member Inner Class**  
1️) Defined **inside the outer class** (but outside any method).  
2️) Can **access private data** of the outer class.  
3️) Requires an **outer class object** to create an inner class object.  
4️) Used when you need **inner functionality dependent on the outer class**.  
*/


package Day_21;

public class Inner_Classes {
	private int data = 30;
	
	public class Inner {
		void show() {
			System.out.println(data);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Inner_Classes object = new Inner_Classes();
		Inner_Classes.Inner i = object.new Inner();
		i.show();
	}

}
