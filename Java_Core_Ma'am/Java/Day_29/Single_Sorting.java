/*
 * Second Program -
 * Comparable (Integer)
 * 
 * Comparable is an interface that must be implemented by a class to define a default sorting order.
 * It requires overriding the compareTo() method.
 * 
 * ✅ Comparable is used to sort objects in a collection framework where only a **single component** 
 *    will be sorted in **ascending order** (default order).
 * 
 * ✅ When using Comparable, we must decide which field (component) will be sorted 
 *    when calling Collections.sort().
 * 
 * 🔹 Steps to use Comparable:
 *   1️) Create a class and implement the Comparable<T> interface.
 *   2️) Override the compareTo() method to define the sorting logic.
 *   3️) Create objects and add them to a collection (e.g., ArrayList).
 *   4️) Use Collections.sort() to sort the list.
 * 
 * 🔹 Return values in compareTo():
 *   - Return `0` → If objects are equal.
 *   - Return `1` → If the current object is **greater** than the compared object.
 *   - Return `-1` → If the current object is **less** than the compared object.
 * 
 * 🔹 Sorting by Integer:
 *   - Use `Integer.compare(this.value, other.value);`
 * 
 * 🔹 Sorting by String:
 *   - Use `this.name.compareTo(other.name);` (String's compareTo method)
 * 
 * 📌 Required Import:
 * import java.util.*;
 * 
 * ⚠️ **Important Notes:**
 * - Comparable provides a **default sorting mechanism** inside the class.
 * - Collections.sort() is the **default method** for sorting lists using Comparable.
 */

package Day_29;

import java.util.*;

public class Single_Sorting implements Comparable<Single_Sorting> {
	
	String Name;
	int id;
	
	Single_Sorting(String Name, int id) {
		this.Name = Name;
		this.id = id;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Single_Sorting s1 = new Single_Sorting("Tushar", 4);
		Single_Sorting s2 = new Single_Sorting("Kedar", 3);
		Single_Sorting s3 = new Single_Sorting("Yash", 2);
		Single_Sorting s4 = new Single_Sorting("Atharv", 1);
		
		ArrayList<Single_Sorting> al = new ArrayList<>();
		al.add(s1);
		al.add(s2);
		al.add(s3);
		al.add(s4);
		Collections.sort(al);
		
		for(Single_Sorting a: al) {
			System.out.println(a.Name + " " + a.id);
		}
	}

	@Override
	public int compareTo(Single_Sorting o) {
		// TODO Auto-generated method stub
		if(id == o.id) {
			return 0;
		} else if(id > o.id) {
			return 1;
		} else {
			return -1;
		}
	}

}
