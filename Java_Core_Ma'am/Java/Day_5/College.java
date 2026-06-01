/*
 // Third Program - 
 // Task - Create 3 classes (HOD, Second year MCA Student & First year MCA Student) & print their's details (name & id).
 */

package Day_5;

class HOD {
	void show() {
		System.out.println("HOD Class");
	}
}

class SecondMCA extends HOD {
	void SecondStudent(String name, int id) {
		System.out.println("The name of Student is - " + name);
		System.out.println("The id of Student is - " + id);
	}
}

class FirstMCA extends SecondMCA {
	void FirstStudent(String name, int id) {
		System.out.println("The name of Student is - " + name);
		System.out.println("The id of Student is - " + id);
	}
}

public class College {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FirstMCA Student = new FirstMCA();
		Student.FirstStudent("Arnav", 10);
		Student.SecondStudent("Aditya", 20);
		Student.show();
	}

}
