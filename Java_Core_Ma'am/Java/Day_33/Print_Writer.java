/*  
// Second Program -  
// File Handling - PrintWriter Class  
//
// 🔹 Purpose:  
//   - `PrintWriter` is used for **writing formatted text data** into a file.  
//   - It provides more functionality than `FileWriter`, including **printing multiple data types directly**.  
//
// 🔹 Key Features:  
//   ✅ **Supports multiple data types** (int, float, double, boolean, etc.) **without manual conversion**.  
//   ✅ Supports **formatted output** using `printf()`.  
//   ✅ Can be used with **both files and console output**.  
//
// 🔹 Syntax:  
// ```java
// PrintWriter fout = new PrintWriter("D:/Java Files/Hello Java.txt");
// ```  
//
// 🔹 Why Use PrintWriter Instead of FileWriter?  
//   - `FileWriter` requires **manual conversion** of numbers to strings.  
//   - `PrintWriter` allows **direct writing of numbers, booleans, and formatted text**.  
//   - `PrintWriter` provides `print()`, `println()`, and `printf()` methods (similar to `System.out.print`).  
//
// 🔹 Summary:  
//   - `PrintWriter` allows **direct writing of different data types** (int, float, boolean, etc.).  
//   - Supports **formatted output** using `printf()`.  
//   - **Better than FileWriter** when working with multiple data types.  
*/

package Day_33;

import java.io.FileNotFoundException;
import java.io.PrintWriter;

public class Print_Writer {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		try {
			PrintWriter fout = new PrintWriter("D:/Java Files/Hello Java.txt");
			String s = "Hello Java ";
			//String p = "Hello";
			int i = 100;
			float f = 105.36f;
			fout.print(s);
			fout.print(i);
			fout.print(" ");
			fout.print(f);
			fout.printf(" Marks of 10th is %f persentage.", 86.36);
			//fout.print(" Hello ");
			fout.close();
			System.out.println("Writing Operation is sucessfully!");
		} catch(Exception e) {
			System.out.println("File is not found.");
			System.out.println(e);
		}
	}

}
