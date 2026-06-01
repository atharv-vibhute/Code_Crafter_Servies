/*  
First Program - 

// Thread Creation using `extends Thread`  

### **What is a Thread?**  
- A **thread** is a lightweight process that allows multiple tasks to execute concurrently.  
- **Multithreading** enables multiple threads to run within a single process, improving performance.  
- Used in **web development, application development, and game development**.  

### **Multitasking vs. Multithreading**  
- **Multitasking** → The operating system executes multiple processes simultaneously.  
- **Multithreading** → A single process executes multiple threads concurrently.  

---

### **Thread Life Cycle in Java**  
A thread has **five stages**:  

1️) **New** → A thread is created but not yet started.  
2️) **Runnable** → The thread is ready to run and waiting for CPU allocation.  
3️) **Blocked/Waiting** → The thread is **paused** and waiting for resources.  
4️) **Running** → The thread is **executing** its task.  
5️) **Terminated** → The thread has finished execution.  

New → Runnable → Running → Terminated |
Blocked/Waiting (Paused temporarily)

---

### **Ways to Create a Thread in Java**  
There are **two ways** to create a thread:  

1️) **Extending the `Thread` class**  
2️) **Implementing the `Runnable` interface**  

---

## **1️) Creating a Thread Using `extends Thread`**
📌 **Steps to create a thread using the `Thread` class**:  
1. Extend the `Thread` class.  
2. Override the `run()` method with the code to execute in the thread.  
3. Create an object of the class and call `start()` (which internally calls `run()`).  

📌 **Example:**  
class MyThread extends Thread {
    public void run() { // Overriding run() method
        System.out.println("Thread is running...");
    }

    public static void main(String[] args) {
        MyThread thread = new MyThread(); // Creating thread object
        thread.start(); // Starting the thread
    }
}
✅ Expected Output:
Thread is running...
📌 Explanation:
The start() method automatically calls run(), so we do not need to call run() manually.




2️) Creating a Thread Using implements Runnable
📌 Steps to create a thread using the Runnable interface:
Implement the Runnable interface.
Override the run() method with the task to execute.
Create an object of the class and pass it to a Thread object.
Call start() on the Thread object.

📌 Example:
class MyRunnable implements Runnable {
    public void run() { // Overriding run() method
        System.out.println("Thread is running...");
    }

    public static void main(String[] args) {
        MyRunnable obj = new MyRunnable(); // Create object of Runnable class
        Thread thread = new Thread(obj); // Pass object to Thread class
        thread.start(); // Start the thread
    }
}
✅ Expected Output:
Thread is running...
📌 Explanation:
The Thread class takes a Runnable object as an argument.
The start() method automatically calls run(), so we do not call run() manually.

✅ Comparison: Thread Class vs. Runnable Interface
Feature	Extending Thread Class	Implementing Runnable Interface
Inheritance	Extends Thread class	Implements Runnable interface
Flexibility	Cannot extend another class	Can extend other classes
Code Reusability	Less reusable	More reusable
Thread Object Required?	No, thread class object is used directly	Yes, needs Thread object
 */

package Day_22;

public class Multithreading extends Thread {
	
	public void run() {
		System.out.println("Running state of Thread");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Multithreading object = new Multithreading(); // Creating Thread
		object.start(); // Start the Thread
		//object.run(); // After started Thread
		
		Multithreading New_Object = new Multithreading();
		New_Object.start();
	}

}
