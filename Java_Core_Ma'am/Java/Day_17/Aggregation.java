/* 
First Program -
// Aggregation

**Aggregation**:
- Aggregation is a relationship where one class contains a **reference** to another class.
- It is a **"Has-A"** relationship (e.g., A **Car** has an **Engine**).
- Instead of inheriting properties from another class, **one class stores a reference to another class**.
- **Aggregation allows code reusability and better maintainability**.

### **Steps to Implement Aggregation**:
1️ **Create an Entity Class** (The class whose object will be referenced in another class).  
   - This class will have **attributes** and a **constructor**.

2️ **Create a Main Class** (The class that contains an object of the Entity Class).  
   - This class will have a **constructor that accepts an object of the Entity Class**.

3️ **Create Objects and Pass References**:  
   - First, create an object of the Entity Class.  
   - Then, create an object of the Main Class and **pass the previously created object** as an argument.  
*/


package Day_17;

class Address {
	int pincode;
	String city;
	String State;
	
	Address(int pincode, String city, String State) {
		this.pincode = pincode;
		this.city = city;
		this.State = State;
	}
}

class Student {
	int id;
	String name;
	Address adr;
	
	Student(int id, String name, Address adr) {
		this.id = id;
		this.name = name;
		this.adr = adr;
		System.out.println(id + " " + name + " " + adr.pincode + " " + adr.city + " " + adr.State);
	}
}

public class Aggregation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Address a = new Address(402020, "Kolhapur", "Maharashtra");
		Student object = new Student(100100, "Yash", a);
	}

}
