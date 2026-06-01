// Second Program -
// Half Work

package Day_24;

public class Task_MultiThreading_Half_Work extends Thread {
	
	public void run() {
		try {
			for(int i = 0; i <= 100; i++) {
				if(Thread.currentThread().isDaemon()) {
					if(i % 2 == 0) {
						System.out.println(i);
					}
				} else {
					if(i % 2 != 0) {
						System.out.println(i);
					}
				}
				Thread.sleep(10);
			}
		} catch(Exception e) {
			System.out.println(e);
		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task_MultiThreading_Half_Work t1 = new Task_MultiThreading_Half_Work();
		Task_MultiThreading_Half_Work t2 = new Task_MultiThreading_Half_Work();
		
		t1.setDaemon(true);
		t2.start();
		t1.start();
	}

}
