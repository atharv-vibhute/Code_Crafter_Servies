/*
// Third Program -
// Comparable (String)
*/

package Day_29;

import java.util.*;
import java.lang.String;

public class Name_Sorting implements Comparable<Name_Sorting> {
	String Name;
	int id;
	
	Name_Sorting(String Name, int id) {
		this.Name = Name;
		this.id = id;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Name_Sorting s1 = new Name_Sorting("Tushar", 4);
		Name_Sorting s2 = new Name_Sorting("Kedar", 3);
		Name_Sorting s3 = new Name_Sorting("Yash", 2);
		Name_Sorting s4 = new Name_Sorting("Atharv", 1);
		
		ArrayList<Name_Sorting> al = new ArrayList<>();
		al.add(s1);
		al.add(s2);
		al.add(s3);
		al.add(s4);
		Collections.sort(al);
		
		for(Name_Sorting a: al) {
			System.out.println(a.Name + " " + a.id);
		}
	}

	@Override
	public int compareTo(Name_Sorting o) {
		// TODO Auto-generated method stub
		return this.Name.compareTo(o.Name);
	}

}
