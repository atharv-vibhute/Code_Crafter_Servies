/*  
Second Program - 

// Exception Propagation  

**What is Exception Propagation in Java?**  
- **Exception propagation** refers to how an **exception moves (propagates) from one method to another**.  
- If a method **does not handle an exception**, it is passed to the **calling method**.  
- The exception **keeps propagating up the call stack** until it is caught or the program crashes.  

### **How Exception Propagation Works?**  
1️) A method throws an **unchecked exception** (`RuntimeException`).  
2️) If the method does not handle it, the exception **propagates to the calling method**.  
3️) If the exception is **not handled at any level**, the program terminates.  
4️) Checked exceptions **do not propagate automatically** and must be explicitly declared using `throws`.  
*/

package Day_20;

public class Throws_Exception_Prapogation {
	
	void show() throws Exception {
		int i = 10 / 0;
		System.out.println(i);
	}
	
	void print() throws Exception {
		show();
	}

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Throws_Exception_Prapogation object = new Throws_Exception_Prapogation();
		object.print();
	}

}
