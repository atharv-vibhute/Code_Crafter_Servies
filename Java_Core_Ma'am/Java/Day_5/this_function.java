/*
 // Seventh Program -
 // Function Revoke -
 */

package Day_5;

public class this_function {
	
	void show() {
		System.out.println("Zero Parmeter");
	}
	
	void show(String meassage) {
		show(); // Call function() first for the no-argument method and function(i) for the parameterized method.
		System.out.println("Parameter - " + meassage);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		this_function object = new this_function();
		object.show("Hello");
	}

}
