/*  
Eight Program - 

// Nested Try Block  

**What is a Nested Try Block in Java?**  
- A **nested try block** is a `try-catch` block **inside another `try` block**.  
- This is useful when:  
  1️ You need to handle **multiple levels of exceptions** separately.  
  2️ You want to catch exceptions that may occur **inside inner blocks** first.  

### **Flow of Execution**  
- If an exception occurs in the **inner `try` block**, the **inner `catch` block** handles it first.  
- If the **inner `catch` block** does not handle the exception, the **outer `catch` block** catches it.  
- If **no catch block handles the exception**, the program **terminates abnormally**.  

### **Diagram Representation**  
Outer Try
│
├── Inner Try → Exception occurs here
│ ├── Inner Catch → Handles exception if possible
│ └── If not handled, control goes to Outer Catch
│
└── Outer Catch → Handles any remaining exceptions
*/

package Day_19;

public class Nested_Try_Block_Catch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			System.out.println("Outer Try Block");
			
			try {
				System.out.println("Inner Try Block");
				int i = 10 / 0;
				System.out.println(i);
			} catch(Exception e) {
				System.out.println("Inner Exception Block");
				System.out.println(e);
			}
			
		} catch(Exception e) {
			System.out.println("Outer Exception Block");
			System.out.println(e);
		}
	}

}
