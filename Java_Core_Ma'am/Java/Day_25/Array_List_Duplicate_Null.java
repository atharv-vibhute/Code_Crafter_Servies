// First Program -
// Duplicate Value & Null in the ArrayList

package Day_25;

import java.util.ArrayList;

public class Array_List_Duplicate_Null {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> al = new ArrayList<>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(null);
		al.add(40);
		al.add(10);
		al.add(50);
		al.add(null);
		al.add(60);
		
		System.out.println(al);
		
		for(Integer a: al) {
			System.out.println(a);
		}
	}

}
