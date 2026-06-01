/*  
// 📌 **Second Program - 
// LinkedList**  
//
// ✅ **Similar to ArrayList but implemented differently.**  
// ✅ **Uses a Doubly Linked List internally.**  
// ✅ **Better for frequent insertions & deletions (unlike ArrayList).**  
//  
// 📌 **Import Statement:**  
// import java.util.LinkedList;  
//  
// 📌 **Adding Elements:**  
// - `addFirst(element)` → Adds an element at the beginning.  
// - `addLast(element)` → Adds an element at the end.  
// - `add(element)` → Adds at the end (same as `addLast()`).  
//  
// 📌 **Syntax:**  
// LinkedList<String> ll = new LinkedList<>();  
//  
// 📌 **Key Features:**  
// - **Maintains insertion order.**  
// - **Allows duplicate & `null` values.**  
// - **Supports bidirectional traversal** using `ListIterator`.  
// - **Faster insertions/removals** compared to ArrayList (O(1) for addFirst/addLast).  
// - **Slower random access** compared to ArrayList (O(n) for `get(index)`).  
//  
// 📌 **Performance Comparison:**  
// - ✅ **Faster than ArrayList** for insertions & deletions in the middle of the list.  
// - ❌ **Slower than ArrayList** for random access (`get(index)`).  
// - ❌ **Slower than HashSet** for search operations.  
// - ✅ **Slower than HashMap** for key-based lookups.  
//  
// 📌 **Additional Notes:**  
// - **All LinkedList operations (including printing) are the same as ArrayList.** 
*/


package Day_25;

import java.util.LinkedList;

public class Linked_List {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<String> ll = new LinkedList<>();
		
		ll.add("Kolhapur");
		ll.addFirst("Pune");
		ll.add("Solapur");
		ll.add("Sangli");
		ll.add(null);
		ll.add("Satara");
		ll.add("Kolhapur");
		ll.add("Mumbai");
		ll.addLast("Thane");
		ll.add("Nagpur");
		ll.add(null);
		ll.addFirst("Gondia");
		
		System.out.println(ll);
		
		for(String t: ll) {
			System.out.println(t);
		}
	}

}
