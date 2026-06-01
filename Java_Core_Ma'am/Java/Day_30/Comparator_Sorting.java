/*  
 * First Program - 
 * Comparator  
 * 
 * Comparator is an interface that allows custom sorting order in ascending or descending order.  
 * Unlike Comparable (which sorts by a single field), Comparator allows sorting by **multiple fields**.  
 * It requires **overriding the compare() method**.  
 * 
 * 🔹 Steps to use Comparator:
 *   1️) Create a class that implements the **Comparator<T>** interface.
 *   2️) Override the `compare(T o1, T o2)` method to define sorting logic.
 *   3️) Create objects and add them to a collection (e.g., ArrayList).
 *   4️) Use `Collections.sort(list, new ComparatorClass());` to sort the list.
 *
 * 🔹 Sorting Order:
 *   - **For Integer fields** (e.g., `id`):  
 *     → `return Integer.compare(o1.id, o2.id);`  
 *     - Returns `0` → Objects are equal.  
 *     - Returns `1` → `o1` is greater than `o2`.  
 *     - Returns `-1` → `o1` is smaller than `o2`.  
 *
 *   - **For String fields** (e.g., `name`):  
 *     → `return o1.name.compareTo(o2.name);`  
 *     - Uses `String.compareTo()` to sort alphabetically (A → Z).  
 * 
 * 🔹 Required Import:
 * import java.util.*;  
 */

package Day_30;

import java.util.*;

class Name_Comparator implements Comparator<Comparator_Sorting> {

	@Override
	public int compare(Comparator_Sorting o1, Comparator_Sorting o2) {
		// TODO Auto-generated method stub
		return o1.Country.compareTo(o2.Country);
	}
	
}

class Id_Comparator implements Comparator<Comparator_Sorting> {

	@Override
	public int compare(Comparator_Sorting o1, Comparator_Sorting o2) {
		// TODO Auto-generated method stub
		if(o1.Phonecode == o2.Phonecode) {
			return 0;
		} else if(o1.Phonecode > o2.Phonecode) {
			return 1;
		} else {
			return -1;
		}
	}
	
}

public class Comparator_Sorting {
	
	String Country;
	int Phonecode;
	
	Comparator_Sorting(String Country, int Phonecode) {
		this.Country = Country;
		this.Phonecode = Phonecode;
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Comparator_Sorting s1 = new Comparator_Sorting("India", 91);
		Comparator_Sorting s2 = new Comparator_Sorting("USA", 1);
		Comparator_Sorting s3 = new Comparator_Sorting("UK", 44);
		Comparator_Sorting s4 = new Comparator_Sorting("France", 33);
		Comparator_Sorting s5 = new Comparator_Sorting("South Africa", 27);
		
		ArrayList<Comparator_Sorting> al = new ArrayList<>();
		al.add(s1);
		al.add(s2);
		al.add(s3);
		al.add(s4);
		al.add(s5);
		
		System.out.println("Sorted By Country");
		Collections.sort(al, new Name_Comparator());
		for(Comparator_Sorting a: al) {
			System.out.println(a.Country + " " + a.Phonecode);
		}
		
		System.out.println("Sorted By Phonecode");
		Collections.sort(al, new Id_Comparator());
		for(Comparator_Sorting a: al) {
			System.out.println(a.Country + " " + a.Phonecode);
		}
	}

}
