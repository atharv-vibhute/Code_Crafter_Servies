/*
// Seventh Program -
// Task -

// Car Management System
A Car has private attributes:
carName → The name of the car (e.g., "BMW", "Vanganor").
carType → The type of car (based on the number of seats).
If carType (number of seats) is 6 or more, print "Bigger"; otherwise, print "Smaller".
The program should encapsulate these private attributes and use getter methods for accessing data.
*/

package Day_21;

public class Task_Inner_Classes {
	
	private String Car_Name1 = "BMW";
	private int Car_Type1 = 4;
	private String Car_Name2 = "Wagon R";
	private int Car_Type2 = 8;
	
	void display() {
		class Car {
			void show() {
				System.out.println("Car Details - ");
				System.out.println("Name - " + Car_Name1 + " Engine Type - " + Car_Type1);
				System.out.println("Name - " + Car_Name2 + " Engine Type - " + Car_Type2);
			}
			
			void difference() {
				if(Car_Type1 > 4) {
					System.out.println("Bigger");
				} else {
					System.out.println("Smaller");
				}
				
				if(Car_Type2 > 4) {
					System.out.println("Bigger");
				} else {
					System.out.println("Smaller");
				}
			}
		}
		
		Car object = new Car();
		object.show();
		object.difference();
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Task_Inner_Classes o = new Task_Inner_Classes();
		o.display();
	}

}
