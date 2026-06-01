/* 
// Second Program 
// Daemon Thread 

// A Daemon Thread is a system service thread that runs in the background 
// and provides services to user threads. It is created and managed by the JVM 
// for communication between the user and the system. 

// To set a thread as a Daemon thread: setDaemon(boolean value) is used. 
// Example:
// setDaemon(true)  - Makes it a Daemon Thread.
// setDaemon(false) - Makes it a User Thread (default).

// User Thread - A thread that performs user-defined tasks and keeps running 
// even if the JVM is about to terminate, unlike Daemon threads, 
// which automatically terminate when all user threads finish execution.

// Exception Handling:
// e.printStackTrace() - Displays a detailed error message with the exact line number.
// System.out.println(e) - Displays only the error message without details. 

// It is recommended to use try-catch for handling exceptions, and 
// inside the try-catch block, conditional (if-else) statements can be used.
 */

package Day_23;

public class Daemon_Thread extends Thread {
	
	public void run() {
		try {
			if(Thread.currentThread().isDaemon()) {
				System.out.println("Deamon thread work");
			} else {
				System.out.println("User thread");
			}
		} catch(Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Daemon_Thread t1 = new Daemon_Thread();
		Daemon_Thread t2 = new Daemon_Thread();
		
		t1.setDaemon(true);
	//	t1.setDaemon(false); Deamon Thread acted as user thread.
		t1.start();
		t2.start();
	}

}
