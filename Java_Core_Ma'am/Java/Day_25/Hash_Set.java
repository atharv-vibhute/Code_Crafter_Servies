/*  
// 📌 **Third Program - 
// HashSet**  
//
// ✅ **Completely different from ArrayList.**  
// ✅ **Used for storing unique elements (no duplicates).**  
//  
// 📌 **Import Statement:**  
// import java.util.HashSet;  
//  
// 📌 **Syntax:**  
// HashSet<String> hs = new HashSet<>();  
//  
// 📌 **Key Features:**  
// - **Allows `null` values** (but only one).  
// - **Does NOT allow duplicate values** (If a duplicate is added, it is ignored, NOT replaced).  
// - **Does NOT maintain insertion order** (Elements are stored based on HashCode).  
// - **Uses Hashing for storage, making search operations O(1) on average.**  
// - **Faster than ArrayList & LinkedList** for lookups, but **slower than `LinkedHashSet` for iteration**.  
//  
// 📌 **Performance Comparison:**  
// - ✅ **Faster than** `ArrayList` and `LinkedList` for search operations.  
// - ✅ **Faster than** `TreeSet` for insertion/removal (TreeSet is O(log n), HashSet is O(1) on average).  
// - ❌ **Slower than** `LinkedHashSet` for iteration (LinkedHashSet maintains insertion order).  
//  
// 📌 **Additional Notes:**  
// - **Does NOT support indexing (like an ArrayList).**  
// - **Elements are NOT sorted (Unlike `TreeSet`).**  
// - **Best suited when uniqueness is required & ordering doesn’t matter.**  
*/

package Day_25;

import java.util.HashSet;

public class Hash_Set {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashSet<String> hs = new HashSet<>();
		hs.add("India");
		hs.add("USA");
		hs.add("UK");
		hs.add("Japan");
		hs.add("France");
		hs.add(null);
		hs.add("Canada");
		hs.add("India");
		hs.add("Russia");
		hs.add(null);
		hs.add("UAE");
		hs.add("");
		hs.add("China");
		hs.add("South Africa");
		hs.add("UK");
		hs.add("Brazil");
		hs.add("");
		hs.add("Germany");
		
		System.out.println(hs);
		
		for(String j: hs) {
			System.out.println(j);
		}
		
	}

}
