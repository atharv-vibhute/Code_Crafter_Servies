// First Program - 
// Create MultiThreades & assign work one to them.

package Day_24;

public class Task_MultiThreading extends Thread {
	
	public void run() {
		for(int i = 0; i < 100; i++) {
			try {
					if(i % 2 == 0) {
						System.out.println(i);
					}				
				Thread.sleep(100);
			} catch(Exception e) {
				System.out.println(e);
			}
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task_MultiThreading t1 = new Task_MultiThreading();
		Task_MultiThreading t2 = new Task_MultiThreading();
	
		t1.start();
		t2.start();
	}

}
