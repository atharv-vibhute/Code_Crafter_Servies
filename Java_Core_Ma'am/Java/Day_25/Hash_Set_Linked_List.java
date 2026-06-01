/*  
// 📌 **Fourth Program - 
// LinkedHashSet**  
//
// ✅ **Similar to HashSet but maintains insertion order.**  
// ✅ **Uses a Linked List + Hash Table internally.**  
//  
// 📌 **Import Statement:**  
// import java.util.LinkedHashSet;  
//  
// 📌 **Syntax:**  
// LinkedHashSet<String> lhs = new LinkedHashSet<>();  
//  
// 📌 **Key Features:**  
// - **Maintains insertion order (Unlike HashSet).**  
// - **Does NOT allow duplicate values** (same as HashSet).  
// - **Allows one `null` value.**  
// - **Faster than ArrayList & LinkedList for search operations.**  
// - **Slightly slower than HashSet because it maintains order.**  
//  
// 📌 **Performance Comparison:**  
// - ✅ **Faster than** `ArrayList` and `LinkedList` for search operations.  
// - ✅ **Maintains insertion order (unlike HashSet).**  
// - ❌ **Slightly slower than** `HashSet` due to maintaining order.  
// - ❌ **Slower than HashMap & LinkedHashMap** because they use key-value pairs.  
//  
// 📌 **Important Notes:**  
// - **Does NOT support indexing (like an ArrayList).**  
// - **Does NOT allow duplicate elements.**  
// - **Best suited when uniqueness & ordering are required.**  
// - ❌ **DOES NOT support `addFirst()` and `addLast()` methods.**  
//    → These methods belong to `LinkedList`, not `LinkedHashSet`.  
*/


package Day_25;

import java.util.LinkedHashSet;

public class Hash_Set_Linked_List {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedHashSet<String> ls = new LinkedHashSet<>();
		ls.add("Maharashtra");
		ls.add("");
		ls.addFirst("Gujarath");
		ls.add("Kerala");
		ls.add(null);
		ls.addFirst("Tamilnadu");
		ls.add("Karnataka");
		ls.add(null);
		ls.add("Hariyana");
		ls.add("");
		ls.add("Delhi");
		ls.add("Goa");
		ls.add("Punjab");
		ls.add("Rajashtan");
		ls.add("Goa");
		ls.addLast("Manipur");
		ls.add("Nagaland");
		ls.add(null);
		ls.add("Tripura");
		ls.add("Goa");
		ls.add("Uttar Pradesh");
		ls.addLast("Madya Pradesh");
		ls.add("Andra Pradesh");
		
		System.out.println(ls);
		
		for(String l: ls) {
			System.out.println(l);
		}
	}

}
