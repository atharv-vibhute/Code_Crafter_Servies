/* 
// First Program 
// Thread Priority 

// Thread priority is used to run important user requests first and allows the CPU to allocate 
// maximum execution time to high-priority tasks. 

// To set priority: setPriority(int num) is used to assign a priority to the thread.
// To get priority: getPriority() is used to retrieve the priority of the thread. 

// The default priority is 5. The valid priority range is from 1 to 10. 
// There are 3 predefined priority constants: 
// 1) MIN_PRIORITY  - 1
// 2) NORM_PRIORITY - 5
// 3) MAX_PRIORITY  - 10

// Thread priority is commonly used in game development, web applications, and mobile app development.
 */

package Day_23;

public class Thread_Priority extends Thread {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Thread_Priority t1 = new Thread_Priority();
		System.out.println(t1.getPriority());
		t1.setPriority(3);
		System.out.println(t1.getPriority());
		
		Thread_Priority t2 = new Thread_Priority();
		System.out.println(t2.getPriority());
		t2.setPriority(2);
		System.out.println(t2.getPriority());
		
		System.out.println(Thread.MAX_PRIORITY);
		System.out.println(Thread.NORM_PRIORITY);
		System.out.println(Thread.MIN_PRIORITY);
	}

}
