/* 
// First Program - 
// File Handling - FileWriter 
//
// 🔹 Purpose: 
//   - `FileWriter` is used for writing **text data** (characters, strings) into a file.  
//   - It **automatically converts characters into bytes** and stores them in the file.  
//
// 🔹 Key Features: 
//   - Supports **writing text data** only (characters, strings).  
//   - Can accept **other data types** (int, float, etc.), but they must be **converted to strings** manually.  
//   - **Does NOT support direct writing of numbers as text**.  
//
// 🔹 Why is some data not showing? 
//   - `fout.write(int i);` writes the **ASCII character of the given integer**, not the number itself.  
//   - **Example:** `fout.write(100);` writes **'d'** (ASCII of 100), not `100`.  
//   - To write numbers properly, **convert them to strings first** using `String.valueOf()`.  
//
// 🔹 Corrected Procedure:
//
// 1️) **Import Required Classes**  
//     - `import java.io.FileWriter;`  
//
// 2️) **Create a FileWriter Object**  
//     - Pass the file path in the constructor.  
//     - Example: `FileWriter fout = new FileWriter("file.txt");`  
//
// 3️) **Write Data to File**  
//     - **Write strings using `write()`**.  
//     - **Convert numbers to strings using `String.valueOf()` before writing**.  
//
// 4️) **Close the FileWriter**  
//     - Use `close()` to flush the buffer and save data.  
//
// 🔹 Summary:
//   - **FileWriter does NOT directly support writing numbers as text**.  
//   - **Always convert int, float, double, etc., to string before writing**.  
//   - **Closing the file (`close()`) is necessary to save data**.  
*/

package Day_33;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;

public class File_Writer {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		try {
			FileWriter fout = new FileWriter("D:/Java Files/Java Programming.txt");
			String s = "Java Programming ";
			//String p = " Java";
			int i = 100;
			float f = 105.23f;
			fout.write(s);
			fout.write(i);
			fout.write(" ");
			fout.write((int)f);
			//fout.printf(" Marks of 10th is %f persentage.", 86.32);
			//fout.write(" Hello Java");
			fout.close();
			System.out.println("Operation is sucessful!");
		} catch(Exception e) {
			System.out.println("File is not found");
			System.out.println(e);
		}
	}

}
