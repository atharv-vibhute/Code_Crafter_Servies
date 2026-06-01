// Nineth Program -

package Day_17;

class address {
	int pincode;
	String city;
	
	address(int pincode, String city) {
		this.pincode = pincode;
		this.city = city;
	}
}

class Company {
	String name;
	int cin;
	int revenue;
	address adr;
	
	Company(String name, int cin, int revenue, address adr) {
		this.name = name;
		this.cin = cin;
		this.revenue = revenue;
		this.adr = adr;
	}
	
	void show() {
		System.out.println("Name of the company: " + name);
		System.out.println("cin: " + cin);
		System.out.println("Revenue of the company: " + revenue);
		System.out.println("Address");
		System.out.println("Pincode: " + adr.pincode);
		System.out.println("City: " + adr.city);
	}
}

public class Aggregation_Practice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		address object1 = new address(123456, "Mumbai");
		Company object2 = new Company("DocOnLink", 1234, 9526589, object1);
		object2.show();
	}

}
