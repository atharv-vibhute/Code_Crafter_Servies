// Third Program -
// File Write & Read

package Day_33;

import java.io.*;

public class File_Read_throu_File_Writer_Class {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		try {
			FileOutputStream fout = new FileOutputStream("D:/Java Files/File Write.txt");
			String S = "File Write";
			fout.write(S.getBytes());
			fout.close();
			System.out.println("File Writing is sucessful!");
			FileInputStream fin = new FileInputStream("D:/Java Files/File Write.txt");
			int i = 0;
			while((i = fin.read()) != -1) {
				System.out.print((char)i);
			}
			fin.close();
			System.out.println();
			System.out.println("File Reading is sucessful!");
		} catch(Exception e) {
			System.out.println("File is not found");
			System.out.println(e);
		}
	}

}
