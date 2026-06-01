/*
// Eight Program -
// custom keyword
*/

package Day_20;

class Invaild extends Exception {
	public Invaild(String str) {
		super(str);
	}
}

public class Custom_Keyword {
	
	static void exception(int age, int weight) throws Invaild {
		if(age >= 18 && weight >= 55) {
			System.out.println("Eligible for blood donate");
		} else {
			throw new Invaild("Not eligible for blood donate");
		}
	}

	public static void main(String[] args) throws Invaild {
		// TODO Auto-generated method stub
		exception(16, 58);
	}

}
