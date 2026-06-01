// Third Program -
// Create MultiThreades & assign work one to them.

package Day_24;

public class Task_One_After_Thread extends Thread {
	
	public void run() {
		System.out.println("Task");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task_One_After_Thread t1 = new Task_One_After_Thread();
		Task_One_After_Thread t2 = new Task_One_After_Thread();
		t1.start();
		t2.start();
	}

}
