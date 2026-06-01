/*  
Fifth Program - 

// Static Nested Class -

**What is a Static Nested Class in Java?**  
- A **static nested class** is a class **declared inside another class with the `static` keyword**.  
- It can **access only static members** of the outer class directly.  
- Unlike regular inner classes, a static nested class **does not require an object of the outer class** to be instantiated.  

### **Key Features of Static Nested Class**  
1️) A **static nested class** is **declared inside an outer class** but is **static**.  
2️) It **can access only `static` members** of the outer class.  
3️) Since it is static, it **does not depend on an instance of the outer class**.  
4️) To create an object of a static nested class, use **`OuterClass.NestedClass obj = new OuterClass.NestedClass();`**.  
*/

package Day_21;

public class Static_Nested_Class {
	static int id = 20;
	
	static class inner {
		void show() {
			System.out.println(id);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Static_Nested_Class.inner object = new Static_Nested_Class.inner();
		object.show();
	}

}
