/*  
Third Program - 

// Anonymous Class (Abstract)  

**What is an Anonymous Class in Java?**  
- An **anonymous class** is a **class without a name**, created **directly at the point of instantiation**.  
- It is commonly used when you need a **short-lived implementation of an abstract class or an interface**.  
- Instead of defining a separate subclass, you **declare and instantiate the class in a single expression**.  
- It is Java 8 feacture.

### **How Does It Work?**  
1️) Define an **abstract class** or an **interface**.  
2️) Create an **anonymous inner class** by instantiating the abstract class or implementing the interface.  
3️) Do **not put a semicolon `;` after the `new` keyword** when defining methods.  
4️) After defining the methods inside `{}` brackets, end the statement with a semicolon `;`.  

### **Why Use Anonymous Classes?**  
- It was introduced before Java 8 (not in Java 8).  
- It **secures the data** by preventing direct subclass access.  
- Useful for **quick, one-time implementations** of abstract classes and interfaces.  
*/

package Day_21;

abstract class person {
	abstract void msg();
}

public class Anamolas_Class_Abstract {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		person p = new person() {
			// Override
			void msg() {
				System.out.println("Anamolas Class");
			}
		};
		p.msg();
	}

}
