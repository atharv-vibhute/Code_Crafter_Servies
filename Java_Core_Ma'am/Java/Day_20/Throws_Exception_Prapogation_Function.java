/*
// Sixth Program -
// Propogation Function
*/

package Day_20;

class prapogation {
	void division() throws Exception {
		int i = 10 / 0;
		System.out.println(i);
	}
	
	void show() throws Exception {
		division();
	}
	
	void print() throws Exception {
		show();
	}
}

public class Throws_Exception_Prapogation_Function {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		prapogation object = new prapogation();
		object.print();
	}

}
