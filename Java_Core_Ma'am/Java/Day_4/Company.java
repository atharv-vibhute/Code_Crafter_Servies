/*
 // Fourth Program -
 // Task 2 - Create the company & print the details.
 */

package Day_4;

public class Company {
	
	public Company() {
		System.out.println("No details of company provided by the user.");
	}
	
	public Company(String name, long revenue) {
		System.out.println("The details of company is given below -");
		System.out.println("The name of comapny is - " + name);
		System.out.println("The revenue of this company is - Rs." + revenue);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Company object1 = new Company();
		Company object2 = new Company("Mediheal", 990022554);
	}

}
