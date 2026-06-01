// Sixth Program - 
// Sleep Method in Thread (implemating the Runnable class)

package Day_22;

public class Sleep_Mode_Interface implements Runnable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Sleep_Mode_Interface tr = new Sleep_Mode_Interface();
		Thread t1 = new Thread(tr);
		Thread t2 = new Thread(tr);
		
		t1.start();
		t2.start();
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i = 0; i < 10; i++) {
			try {
				Thread.sleep(1000);
			} catch(Exception e) {
				System.out.println(e);
			}
			System.out.println("Thread " + i);
		}
	}

}
