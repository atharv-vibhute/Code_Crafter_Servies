/*
// Second Program -
// File Handling - Writing Only One Character
//
// 🔹 Procedure: (Similar to the first program with two key changes)
// 1️) The overall procedure remains the same as the first file-writing program.
// 2️) **Key Differences:**
//     ✅ We do **not** use the `getBytes()` function.
//     ✅ Instead of writing a string, we write **a single character** using its **ASCII value**.
//
// 🔹 How does it work?
//     - The `write(int)` method of `FileOutputStream` writes a **single byte** (character).
//     - Example: `fout.write(65);` will write **'A'** (because ASCII value of 'A' is 65).
//
// 🔹 Example Code:
//
//     FileOutputStream fout = new FileOutputStream("example.txt");
//     fout.write(65);  // Writes 'A' because ASCII(65) = 'A'
//     fout.close();    // Important to save the file properly
//
// 🔹 Summary:
//   - Used when you want to write **only one character at a time**.
//   - Does **not** require byte array conversion (`getBytes()`).
//   - Uses **ASCII values** directly in the `write()` method.
*/

package Day_32;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class File_Write_One_Letter {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		try {
			FileOutputStream fout = new FileOutputStream("D:/Java Files/Hello2.txt");
			fout.write(65);
			fout.close();
			System.out.println("Operation is sucessful!");
		} catch(Exception e) {
			System.out.println("File is not find.");
			System.out.println(e);
		}
	}

}
