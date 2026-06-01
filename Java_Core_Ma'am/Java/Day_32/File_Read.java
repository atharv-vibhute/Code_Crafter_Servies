/*
// Third Program -
// File Handling - File Read
//
// 🔹 Import Required:
//    import java.io.FileInputStream;
//
// 🔹 Procedure:
//
// 1️) The `main()` function should throw `FileNotFoundException` or handle it using try-catch.
// 2️) Use `FileInputStream` to read the file (it reads data in **bytes**).
// 3️) Create an object of `FileInputStream`, passing the **path of an existing file** as an argument.
// 4️) Declare an integer variable (`i`) and initialize it with `0`.
// 5️) Use a `while` loop with `read()` method and check if the value is **not equal to `-1`** (`i != -1`).
// 6️) **Why check `-1`?**  
//     - The `read()` method returns `-1` when **end of the file (EOF) is reached**.  
//     - This prevents reading beyond the available data.
// 7️) Print `i`, but **typecast it to `char`** because it reads bytes (ASCII values).
// 8️) Close the file using `close()` to **ensure proper resource management**.
//
// 🔹 Example Code:
//
//     FileInputStream fin = new FileInputStream("example.txt");
//     int i;
//     while ((i = fin.read()) != -1) {  // Check for EOF (-1)
//         System.out.print((char) i);  // Convert byte to char and print
//     }
//     fin.close();  // Good practice to close the file
//
// 🔹 Summary:
//   - Reads **character-by-character** from a file using `FileInputStream`.
//   - Uses `read()` method, which returns **ASCII values of characters**.
//   - **Checks for `-1` (EOF) to stop reading** and prevent errors.
//   - **Typecasting (`char`) is required** for proper character output.
//   - **Always close the file** using `close()` to avoid memory leaks.
*/

package Day_32;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class File_Read {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		try {
			FileInputStream  fin = new FileInputStream("D:/Java Files/Hello1.txt");
			int i = 0;
			while((i = fin.read()) != -1) {		
				System.out.print((char)i);
			}
			fin.close();
		} catch(Exception e) {
			System.out.println(e);
		}
	}

}
