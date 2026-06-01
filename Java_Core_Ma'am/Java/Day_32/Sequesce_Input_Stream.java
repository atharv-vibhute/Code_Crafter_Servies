/*
// Fifth Program -
// File Handling - SequenceInputStream
//
// 🔹 Purpose:
//   - `SequenceInputStream` is used to **read data from multiple files sequentially (one by one)**.
//   - It combines multiple `FileInputStream` objects into a **single stream**.
//   - The data from the **first file is read completely**, then the second file, and so on.
//
// 🔹 Required Imports:
//   - `java.io.FileInputStream` (for reading files).
//   - `java.io.SequenceInputStream` (for combining multiple streams).
//
// 🔹 Procedure:
//
// 1️) **Import Required Classes**  
//     - `FileInputStream` to read data from files.  
//     - `SequenceInputStream` to merge multiple file streams into one.  
//
// 2️) **Create Multiple FileInputStream Objects**  
//     - Each object points to a different file.  
//     - Example: `FileInputStream fin1 = new FileInputStream("file1.txt");`  
//     - Example: `FileInputStream fin2 = new FileInputStream("file2.txt");`  
//
// 3️) **Create a SequenceInputStream Object**  
//     - Pass the `FileInputStream` objects to `SequenceInputStream`.  
//     - Example: `SequenceInputStream sis = new SequenceInputStream(fin1, fin2);`  
//
// 4️) **Read Data Using a Loop**  
//     - Use `read()` inside a `while` loop until `-1` (EOF) is reached.  
//     - **Typecast `int` to `char`** while printing.  
//
// 5️) **Close All Streams**  
//     - Close `SequenceInputStream` first.  
//     - Close all `FileInputStream` objects separately.  
//
// 🔹 Example Code:
//
//     try {
//         // Creating FileInputStream objects for multiple files
//         FileInputStream fin1 = new FileInputStream("file1.txt");
//         FileInputStream fin2 = new FileInputStream("file2.txt");
//
//         // Merging both files using SequenceInputStream
//         SequenceInputStream sis = new SequenceInputStream(fin1, fin2);
//
//         // Reading data from SequenceInputStream
//         int i;
//         while ((i = sis.read()) != -1) {
//             System.out.print((char) i); // Convert byte to character and print
//         }
//
//         // Closing streams
//         sis.close();   // Close SequenceInputStream first
//         fin1.close();  // Close individual FileInputStreams
//         fin2.close();  
//
//     } catch (Exception e) {
//         System.out.println("An error occurred: " + e);
//     }
//
// 🔹 Summary:
//   - **Reads multiple files sequentially using `SequenceInputStream`**.
//   - **Processes data from the first file completely before moving to the second**.
//   - **Uses `read()` inside a loop until `-1` (EOF) is reached**.
//   - **Closes all streams properly to free resources**.
//   - **Ideal for merging and reading multiple small files**.
*/

package Day_32;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.SequenceInputStream;

public class Sequesce_Input_Stream {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		try {
			FileInputStream fin1 = new FileInputStream("D:/Java Files/Hello1.txt");
			FileInputStream fin2 = new FileInputStream("D:/Java Files/Hello2.txt");
			SequenceInputStream fin = new SequenceInputStream(fin1, fin2);
			int i = 0;
			while((i = fin.read()) != -1) {
				System.out.print((char)i);
			}
			fin.close();
			fin1.close();
			fin2.close();
		} catch(Exception e) {
			System.out.println(e);
		}
	}

}
