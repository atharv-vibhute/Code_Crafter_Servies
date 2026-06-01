// Second Program -
// Creating threads using implementing Runnable interface.

package Day_22;

public class Using_Interface implements Runnable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Using_Interface u = new Using_Interface();
		
		Thread t = new Thread(u);
		t.start();
		//.run();
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		System.out.println("Running the Thread");
	}

}
