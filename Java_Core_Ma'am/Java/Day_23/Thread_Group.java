/* 
// Third Program - 

// Thread Group 

// What is a Thread Group?
// - A Thread Group is a collection of multiple threads categorized under a common group.
// - It helps manage and control multiple threads as a single unit.

// Creating a Thread Group:
// - `ThreadGroup groupName = new ThreadGroup("GroupName");`  → Creates a new thread group.

// Adding Threads to a Thread Group:
// - `Thread t1 = new Thread(groupName, "ThreadName");`  → Creates a thread and assigns it to a group.

// Listing Threads in a Group:
// - `groupName.list();`  → Displays all active threads in the thread group.

// Purpose of a Thread Group:
// - It organizes and controls multiple threads under one group.
// - It is useful in large applications where multiple threads need to be managed together.

// Important Notes:
// - The main thread belongs to the default thread group called "main."
// - Thread groups can have **parent-child relationships** for better hierarchy management.
 */


package Day_23;

public class Thread_Group extends Thread{
	
	public void run() {
		System.out.println(Thread.currentThread().getName());
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Thread_Group t_group = new Thread_Group();
		
		ThreadGroup tt_group = new ThreadGroup("Parent Thread Group");
	
		Thread t1 = new Thread(tt_group, "One");
		t1.start();
		Thread t2 = new Thread(tt_group, "Two");
		t2.start();
		Thread t3 = new Thread(tt_group, "Three");
		t3.start();
		Thread t4 = new Thread(tt_group, "Four");
		t4.start();

		tt_group.list();
		System.out.println(tt_group.getName());
	}

}



