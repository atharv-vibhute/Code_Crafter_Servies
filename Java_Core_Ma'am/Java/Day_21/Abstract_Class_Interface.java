/*
// Fourth Class
// Anonymous Class (Interface) -
 */

package Day_21;

interface human {
	void msg();
}

public class Abstract_Class_Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		human p = new human() {
			public void msg() {
				System.out.println("Interface");
			}
		};
		p.msg();
	}

}
