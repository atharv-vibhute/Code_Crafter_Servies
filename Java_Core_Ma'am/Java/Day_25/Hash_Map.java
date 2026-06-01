/*  
// 📌 **Sixth Program - HashMap**  
// ✅ **Used for storing key-value pairs (Key → Value).**  
// ✅ **Uses Hashing for fast access (O(1) average time complexity).**  
//  
// 📌 **Import Statement:**  
// import java.util.HashMap;  
//  
// 📌 **Syntax:**  
// HashMap<Integer, String> hm = new HashMap<>();  
//  
// 📌 **Key Features:**  
// - **Keys must be unique (No duplicate keys).**  
// - **Values can be duplicated.**  
// - **Only one `null` key is allowed.**  
// - **Multiple `null` values are allowed.**  
// - **Unordered (Does NOT maintain insertion order).**  
// - **Faster than `ArrayList`, `LinkedList`, `HashSet`, and `LinkedHashSet` for searching.**  
// - **Slightly slower than `LinkedHashMap` for iteration (because LinkedHashMap maintains order).**  
// - HashMap is secure than the LinkdedHashMap
//  
// 📌 **Operations & Methods:**  
// - `.put(key, value)` → Adds/Updates an element in the HashMap.  
// - `.remove(key)` → Removes a key-value pair.  
// - `.clear()` → Removes all elements.  
// - `.get(key)` → Retrieves the value associated with a key.  
// - `.containsKey(key)` → Checks if a key exists.  
// - `.keySet()` → Returns all keys as a Set.  
// - `.values()` → Returns all values as a Collection.  
// - `.entrySet()` → Returns all key-value pairs as a Set.  
//  
// 📌 **Performance Comparison:**  
// - ✅ **Faster than** `ArrayList`, `LinkedList`, `HashSet`, and `LinkedHashSet`.  
// - ✅ **Best for fast lookups using keys.**  
// - ❌ **Slower than** `LinkedHashMap` for iteration (LinkedHashMap maintains order).  
//  
// 📌 **Important Notes:**  
// - **Keys & Values can be of any data type.**  
// - **Does NOT maintain insertion order** (Use `LinkedHashMap` if order is required).  
///
// It is sorted by key values. first will be null key then started from the zero.
// 
*/

package Day_25;

import java.util.HashMap;
import java.util.Map;

public class Hash_Map {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer, String> HM = new HashMap<>();
		HM.put(1, "TCS");
		HM.put(null, "Infosys");
		HM.put(null, null);
		HM.put(2, "Wipro");
		HM.put(3, "");
		HM.put(4, "Tech Mahindra");
		HM.put(4, null);
		HM.put(5, "Google");
		HM.put(6, "");
		HM.put(7, "Meta");
		
		System.out.println(HM);	
		HM.remove(6);		
		System.out.println(HM);		
		HM.clear();		
		System.out.println(HM);
		
		for(Map.Entry<Integer, String> al: HM.entrySet()) {
			System.out.println(al.getKey() + " " + al.getValue());
		}
	}

}
