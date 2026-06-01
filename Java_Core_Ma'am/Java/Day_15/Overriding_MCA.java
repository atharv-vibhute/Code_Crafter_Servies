// Second Program 

package Day_15;

class FirstMCA {
	FirstMCA(String name, int id) {
		System.out.println("First Year");
		System.out.println("Name: " + name);
		System.out.println("Id: " + id);
	}
}

class SecondMCA extends FirstMCA {
	SecondMCA(String name, int id) {
		super("Vaibhav", 6);
		System.out.println("Second Year");
		System.out.println("Name: " + name);
		System.out.println("Id: " + id);
	}
}

public class Overriding_MCA {

	public static void main(String[] args) {
		// TODO Auto-generated method stub		
		SecondMCA Object = new SecondMCA("Kiran", 10);
	}

}
