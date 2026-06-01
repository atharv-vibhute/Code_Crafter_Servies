// Fourth Program -
// File Read & Print Writer -

package Day_33;

import java.io.*;

public class File_Read_throu_Print_Writer_Class {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		try {
			PrintWriter fout = new	PrintWriter("D:/Java Files/Print Write.txt");
			String S = "Print Write";
			int I = 10;
			fout.print(S);
			fout.print(I);
			fout.close();
			System.out.println("Writing Operation done sucessfully");
			FileInputStream fin = new FileInputStream("D:/Java Files/Print Write.txt");
			int i= 0;
			while((i = fin.read()) != -1) {
				System.out.print((char)i);
			}
			System.out.println();
			System.out.println("Reading Operation done sucessfully");
		} catch(Exception e) {
			System.out.println("File is not found");
			System.out.println(e);
		}
	}

}
