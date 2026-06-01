/*
 // Second Program -
 // Multilevel Inheritance.
 // Note:
 // - Create an object of the most derived (child) class to access all the inherited members 
 //   from its parent and grandparent classes.
 */

/*
 // Multilevel Inheritance:
 // - Multilevel Inheritance is a type of inheritance where a class inherits from another class,
 //   and that class further inherits from a third class, creating a chain of inheritance.
 //
 // Example:
 //   class Grandparent {
 //       void displayGrandparent() {
 //           System.out.println("Grandparent class method");
 //       }
 //   }
 //
 //   class Parent extends Grandparent {
 //       void displayParent() {
 //           System.out.println("Parent class method");
 //       }
 //   }
 //
 //   class Child extends Parent {
 //       void displayChild() {
 //           System.out.println("Child class method");
 //       }
 //   }
 //
 //   public class Main {
 //       public static void main(String[] args) {
 //           Child childObject = new Child();
 //           childObject.displayGrandparent(); // Accessing grandparent class method
 //           childObject.displayParent();      // Accessing parent class method
 //           childObject.displayChild();       // Accessing child class method
 //       }
 //   }
 */

package Day_5;

class Principle {
	void show() {
		System.out.println("Principle Class");
	}
}

class Teacher extends Principle {
	void teach() {
		System.out.println("Teacher Class");
	}
}

class Student extends Teacher {
	void study() {
		System.out.println("Student Class");
	}
}

public class Multilevel_Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student object = new Student();
		object.study();
		object.teach();
		object.show();
	}

}
