/*
// Fourth Program -
// File Handling - File Write & Read
//
// 🔹 Purpose:
//    - In this program, we **first write data to a file** and then **read the same file**.
//    - Both **write and read operations** are handled within a **single try block**.
//    - A `catch` block is used to handle any **errors**.
//
// 🔹 Procedure:
//
// 1️) **Import Required Classes:**  
//     - `java.io.FileOutputStream` for writing to the file.  
//     - `java.io.FileInputStream` for reading from the file.  
//
// 2️) **Create a FileOutputStream Object**  
//     - Pass the **file path** to `FileOutputStream` to create or overwrite the file.  
//     - Convert the string data into bytes using `.getBytes()`.  
//     - Use `write()` to store the data in the file.  
//     - **Close the stream** to ensure data is saved properly.
//
// 3️) **Create a FileInputStream Object**  
//     - Pass the **same file path** to `FileInputStream`.  
//     - Read **character-by-character** using `read()` inside a `while` loop.  
//     - **Check for `-1` (EOF) to stop reading**.  
//     - Print characters using **typecasting (`char`)**.  
//     - Close the stream after reading.
//
// 4️) **Use a Single Try-Catch Block**  
//     - Handles **both writing and reading operations** inside a single `try` block.  
//     - If any **exception occurs**, it is caught in the `catch` block.
//
// 🔹 Example Code:
//
//     try {
//         // Writing to the file
//         FileOutputStream fout = new FileOutputStream("example.txt");
//         String data = "Hello, Java!";
//         fout.write(data.getBytes()); // Convert string to bytes and write
//         fout.close(); // Close the file after writing
//
//         // Reading from the file
//         FileInputStream fin = new FileInputStream("example.txt");
//         int i;
//         while ((i = fin.read()) != -1) { // Read until EOF (-1)
//             System.out.print((char) i); // Convert byte to character
//         }
//         fin.close(); // Close the file after reading
//     } catch (Exception e) {
//         System.out.println("An error occurred: " + e);
//     }
//
// 🔹 Summary:
//   - **Writes a string to a file using `FileOutputStream`**.
//   - **Reads the file using `FileInputStream` and prints the content**.
//   - **Uses a single try-catch block** for both operations.
//   - **Handles errors properly** in case of missing files or permission issues.
//   - **Always closes file streams after use** to prevent memory leaks.
*/

package Day_32;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class File_Write_Read {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		try {
			FileOutputStream fout = new FileOutputStream("D:/Java Files/Java.txt");
			String s = "Java";
			byte[] b = s.getBytes();
			fout.write(b);
			fout.close();
			System.out.println("Write operation is sucessfully!");
			FileInputStream fin = new FileInputStream("D:/Java Files/Java.txt");
			int i = 0;
			while((i = fin.read()) != -1) {
				System.out.print((char)i);
			}
			fin.close();
			System.out.println();
			System.out.println("Read operation is sucessfully!");
		} catch(Exception e) {
			System.out.println("File is not found.");
			System.out.println(e);
		}
		
	}

}
