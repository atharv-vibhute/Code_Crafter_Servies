/* 
// Seventh Program -
// File Handling - ByteArrayOutputStream
//
// 🔹 Purpose:
//   - `ByteArrayOutputStream` is used to **write the same data into multiple files simultaneously**.  
//   - Instead of writing data separately for each file, we write once into `ByteArrayOutputStream` and then distribute it to multiple files.
//
// 🔹 Required Imports:
//   - `java.io.ByteArrayOutputStream` (to hold data in memory before writing to files).
//   - `java.io.FileOutputStream` (to write data into files).
//
// 🔹 Procedure:
//
// 1️) **Import Required Classes**  
//     - `ByteArrayOutputStream` for temporary storage of data.  
//     - `FileOutputStream` to write data into multiple files.  
//
// 2️) **Create a String to Store Data**  
//     - Example: `String data = "Hello, Java!";`  
//
// 3️) **Convert String to Byte Array**  
//     - Use `getBytes()` to convert string into bytes (as files store data in binary).  
//     - Example: `byte[] byteData = data.getBytes();`  
//
// 4️) **Create a ByteArrayOutputStream Object**  
//     - `ByteArrayOutputStream` acts as a temporary buffer.  
//     - Example: `ByteArrayOutputStream baos = new ByteArrayOutputStream();`  
//
// 5️) **Write Data into ByteArrayOutputStream**  
//     - Example: `baos.write(byteData);`  
//
// 6️) **Write Data to Multiple Files**  
//     - Create `FileOutputStream` objects for multiple files.  
//     - Use `baos.writeTo(fileOutputStream);` to copy the same data to each file.  
//
// 7️) **Close All Streams**  
//     - Close `ByteArrayOutputStream` first.  
//     - Close all `FileOutputStream` objects separately.  
//
// 🔹 Summary:
//   - **Stores data in memory first using `ByteArrayOutputStream`**.  
//   - **Writes the same data to multiple files using `writeTo()`**.  
//   - **Efficient for writing identical data to different destinations**.  
//   - **All streams must be closed properly** to prevent memory leaks.
//
*/

package Day_32;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class Byte_Array_Output_Stream {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		try {
			FileOutputStream fout1 = new FileOutputStream("D:/Java Files/Hello6.txt");
			FileOutputStream fout2 = new FileOutputStream("D:/Java Files/Hello7.txt");
			
			ByteArrayOutputStream fout = new ByteArrayOutputStream();
			String s = "Good Morning";
			byte[] b = s.getBytes();
			fout.write(b);
			
			fout.writeTo(fout1);
			fout.writeTo(fout2);
			
			fout.close();
			fout1.close();
			fout2.close();	
			
			System.out.println("Writeing Process is sucessfully done.");
		} catch(Exception e) {
			System.out.println("File is not found!");
			System.out.println(e);
		}
	}

}
