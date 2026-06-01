// Sixth Program -
// Sequence Input Stream - Write & Read.

package Day_32;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.SequenceInputStream;

public class Sequensce_Input_Stream_Write_Read {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub
		try {
			FileOutputStream fout1 = new FileOutputStream("D:/Java Files/Kolhapur.txt");
			String k = "Kolhapur";
			byte[] b1 = k.getBytes();
			fout1.write(b1);
			fout1.close();
			System.out.println("Writeing in First file is sucessfully!");
			
			FileOutputStream fout2 = new FileOutputStream("D:/Java Files/Pune.txt");
			String p = "Pune";
			byte[] b2 = p.getBytes();
			fout2.write(b2);
			fout2.close();
			System.out.println("Writeing in Second file is sucessfully!");
			
			FileInputStream fin1 = new FileInputStream("D:/Java Files/Kolhapur.txt");
			FileInputStream fin2 = new FileInputStream("D:/Java Files/Pune.txt");
			SequenceInputStream fin = new SequenceInputStream(fin1, fin2);
			int i = 0;
			while((i = fin.read()) != -1) {
				System.out.print((char)i);
			}
			fin.close();
			System.out.println();
			System.out.println("Reading operation is sucessfully!");
		} catch(Exception e) {
			System.out.println("File is not found");
			System.out.println(e);
		}
	}

}
