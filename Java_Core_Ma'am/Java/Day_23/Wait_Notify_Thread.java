/* 
// Fifth Program -
// Wait-Notify Thread

// synchronized(Thread) is NOT valid; instead, synchronized blocks or methods are used for Wait-Notify threads. 
// A separate class is used to create and manage the thread.

// Two synchronized blocks are used: 
// - One for wait()
// - One for notify()

// In the main function, a thread is passed into a synchronized block to control execution.
// Another synchronized(this) block is used inside the class to manage the thread using the "this" keyword.

// Execution Flow:
// 1. The main class handles the request first.
// 2. The wait() function makes the current thread wait, releasing the lock.
// 3. Another thread (from a different class) starts execution.
// 4. Once that thread finishes, notify() is called to wake up the waiting thread.
// 5. The main thread resumes execution after being notified.

// Exception Handling:
// - The main class throws InterruptedException when using wait() and notify().

// Difference Between notify() and notifyAll():
// - notify() wakes up a **single** waiting thread (one-by-one processing, slower).
// - notifyAll() wakes up **all** waiting threads (parallel processing, faster).
*/


package Day_23;

class Other_Thread extends Thread {
	int sum = 0;
	public void run() {
		synchronized(this) {
			System.out.println("Main Thread other request started");
			for(int i = 1; i <= 100; i++) {
				sum += i;
				System.out.println("Main Thread other request Number: " + i);
				this.notify();
			}
		}
	}
}

public class Wait_Notify_Thread {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		Other_Thread Main_Thread = new Other_Thread();
		Main_Thread.start();
		
		synchronized(Main_Thread) {
			System.out.println("Main Thread request started");
			Main_Thread.wait();
			System.out.println("Main Thread request stopped");
			System.out.println(Main_Thread.sum);
		}
	}

}
