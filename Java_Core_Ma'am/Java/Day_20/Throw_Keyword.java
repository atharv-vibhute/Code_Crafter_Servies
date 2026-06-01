/*
 // Fifth Program 
 // Throw keyword
 */

package Day_20;

public class Throw_Keyword {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		int age = 17;
		if(age < 18) {
			throw new Exception("Age is not vaild");
		} else {
			System.out.println("Age is valid");
		}
	}

}
