/*  
Seventh Program - 

// Naming Threads  

### **How to Name Threads in Java?**  
- **`getName()`** → Returns the name of the thread.  
- **`setName(String name)`** → Sets a custom name for the thread.  
- By default, thread names start as **"Thread-0", "Thread-1", etc.** and increment sequentially.  

### **Why Name Threads?**  
- Helps in **debugging and identifying threads**.  
- Useful when working with **multiple threads** to track execution.  
*/

package Day_22;

public class Naming_Thread extends Thread{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Naming_Thread t1 = new Naming_Thread();
		t1.start();
		
		System.out.println(t1.getName());
		t1.setName("xyz");
		System.out.println(t1.getName());
	}

}
