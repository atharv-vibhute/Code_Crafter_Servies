/*  
Third Program - 

// Creating and Running Multiple Threads -

### **What Happens When Running Multiple Threads?**  
- When multiple threads are started, they run **independently and randomly**.  
- The **execution order of threads is not guaranteed** because the CPU scheduler determines which thread runs first.  
- Threads run **concurrently** but may **not execute in a fixed sequence**.  

### **Key Concept: Thread Scheduling**  
- **Thread execution is managed by the JVM and the operating system.**  
- The order of execution **depends on CPU scheduling**.  
- Even if two threads are started one after another, **they may execute in any order**.  
*/

package Day_22;

public class Both_Threads extends Thread {
	
	public void run() {
		for(int i = 0; i <= 10; i++) {
			System.out.println("Thread " + i);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Both_Threads t1 = new Both_Threads();
		t1.start();
		
		Both_Threads t2 = new Both_Threads();
		t2.start();
	}

}
