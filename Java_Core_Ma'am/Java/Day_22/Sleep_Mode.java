/*  
Fourth Program - 

// Sleep Mode in Thread (Extending `Thread` Class)  

### **What is `sleep()` in Java Threads?**  
- The `Thread.sleep(milliseconds)` method **pauses a thread for a specific time** (in milliseconds).  
- It is used for **synchronization** to temporarily stop a thread from executing.  
- The **`sleep()` method must be used inside a `try-catch` block** because it can throw an `InterruptedException`.  

### **Key Features of `sleep()` Method**  
1) **Pauses the thread** for a given time (in milliseconds).  
2️) Allows **other threads to execute** during the sleep period.  
3️) Does **not release locks** (if the thread holds any).  
4️) Used in **server response handling** and **controlling thread execution speed**.  
*/

package Day_22;

public class Sleep_Mode extends Thread {
	
	public void run() {
		for(int i = 0; i < 10; i++) {
			try {
				Thread.sleep(1000);
			} catch(Exception e) {
				System.out.println(e);
			}
			
			System.out.println("Thread " + i);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Sleep_Mode t1 = new Sleep_Mode();
		t1.start();
		
		Sleep_Mode t2 = new Sleep_Mode();
		t2.start();
	}

}
