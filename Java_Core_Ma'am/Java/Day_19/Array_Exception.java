/*  
Sixth Program - 

// Array Index Out of Bounds Exception  

**What is `ArrayIndexOutOfBoundsException` in Java?**  
- `ArrayIndexOutOfBoundsException` occurs when trying to **access an invalid index** in an array.  
- This is a **runtime exception** (unchecked exception).  
- It happens when:  
  1️ Trying to access an **index beyond the array length**.  
  2️ Using a **negative index**.  
*/

package Day_19;

public class Array_Exception {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			char[] f = {'r', 'f', 'g','y'};
			for(int i = 0; i < 10; i++) {
				if('a' == f[i]) {
					System.out.println("a");
				} 
			}
		} catch(Exception e) {
			System.out.println(e);
		}
	}

}
