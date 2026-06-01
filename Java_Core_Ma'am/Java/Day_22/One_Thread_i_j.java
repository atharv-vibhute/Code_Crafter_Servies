// Fifth Program -
// Multiple Task with one Thread.

package Day_22;

public class One_Thread_i_j extends Thread {
	
	public void run() {
		for(int i = 0; i < 10; i++) {
				for(int j = 0; j < 10; j++) {
					System.out.println(j);
				}
				System.out.println("Thread " +  i);
			}
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		One_Thread_i_j t1 = new One_Thread_i_j();
		t1.start();
	}

}
