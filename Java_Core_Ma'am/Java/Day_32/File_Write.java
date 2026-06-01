/*
/// First Code
/// File Handling - File Write 
///
/// 🔹 Import: 
///     import java.io.FileNotFoundException;
///     import java.io.FileOutputStream;
///
/// 🔹 Procedure:
/// 1️) The `main` function **throws** a `FileNotFoundException`.
/// 2️) Use a **try-catch** block for handling exceptions.
/// 3️) Create an **object** of `FileOutputStream`.
/// 4️) Pass the **file path** or **file name** to the `FileOutputStream` constructor.
/// 5️) Create **data** (any datatype information to be written to the file).
/// 6️) Convert the **string into bytes** using `.getBytes()`. 
///      🔹 `byte[] b = s.getBytes();`
///
/// 🔹 What are Bytes?
///     - A byte is the **smallest unit of data storage** in computers.
///     - It consists of **8 bits** (each bit is either 0 or 1).
///     - In Java, characters (like 'A', 'B', 'C') are stored as bytes using **character encoding** (e.g., UTF-8).
///
/// 7️) Use the **write()** method to write the byte data into the file.
/// 8️) Call `.close()` to ensure data is **flushed** from the buffer to the file.
///     🔹 Without `.close()`, the file may not be written properly.
/// 9️) If the file does not exist, it will be **automatically created**.
/// 10) The **catch block** will handle any errors that occur during file writing.
*/

package Day_32;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;

public class File_Write {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		try {
			FileOutputStream fout = new FileOutputStream("D:/Java Files/Hello1.txt");
			String s = "Hello";
			byte[] b = s.getBytes();
			fout.write(b);
			fout.close();
			System.out.println("Operation is sucessful!");
		} catch(Exception e) {
			System.out.println("File is not found");
			System.out.println(e);
		}
	}

}
