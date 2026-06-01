/*
// Eight Program -
// Task -

// Car Management System
A Car has private attributes:
carName → The name of the car (e.g., "BMW", "Vanganor").
carType → The type of car (based on the number of seats).
If carType (number of seats) is 6 or more, print "Bigger"; otherwise, print "Smaller".
The program should encapsulate these private attributes and use getter methods for accessing data.
*/

package Day_21;

public class Task_Inner_Class_Data_Pass {
	private String Car_name;
	private int Car_type;
	
	void display() {
		class Car {
			public Car(String Car_Name, int Car_type) {
				if(Car_type > 4) {
					System.out.println("Bigger");
					System.out.println("Car Details -");
					System.out.println("Name - " + Car_Name);
					System.out.println("Type - " + Car_type);
				} else {
					System.out.println("Smaller");
					System.out.println("Car Details -");
					System.out.println("Name - " + Car_Name);
					System.out.println("Type - " + Car_type);
				}
			}
		}
		
		Car Car1 = new Car("BMW", 4);
		Car Car2 = new Car("Wagon_R", 8);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task_Inner_Class_Data_Pass object = new Task_Inner_Class_Data_Pass();
		object.display();
	}

}
