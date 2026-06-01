/*  
// 📌 **Seventh Program - 
// LinkedHashMap**
//  
// ✅ **Same as `HashMap`, but maintains insertion order.**  
// ✅ **Used for key-value pair storage with predictable ordering.**  
//  
// 📌 **Import Statement:**  
// import java.util.LinkedHashMap & java.util.Map;  
//  
// 📌 **Syntax:**  
// LinkedHashMap<String, String> lhm = new LinkedHashMap<>();  
//  
// 📌 **Key Features:**  
// - **Keys must be unique (No duplicate keys).**  
// - **Values can be duplicated.**  
// - **Only one `null` key is allowed.**  
// - **Multiple `null` values are allowed.**  
// - ✅ **Maintains insertion order (Unlike `HashMap`).**  
// - ✅ **Supports all functions of `HashMap`.**  
// - ✅ **Faster than `ArrayList`, `LinkedList`, `HashSet`, and `LinkedHashSet` for lookups.**  
// It is less secure than HashMap();
//  
// 📌 **Operations & Methods (Same as `HashMap`):**  
// - `.put(key, value)` → Adds/Updates an element in the `LinkedHashMap`.  
// - `.remove(key)` → Removes a key-value pair.  
// - `.clear()` → Removes all elements.  
// - `.get(key)` → Retrieves the value associated with a key.  
// - `.containsKey(key)` → Checks if a key exists.  
// - `.keySet()` → Returns all keys as a Set.  
// - `.values()` → Returns all values as a Collection.  
// - `.entrySet()` → Returns all key-value pairs as a Set.  
//  
// 📌 **Performance Comparison:**  
// - ✅ **Maintains insertion order (Unlike `HashMap`).**  
// - ✅ **Faster than `ArrayList`, `LinkedList`, `HashSet`, and `LinkedHashSet` for searching.**  
// - ❌ **Slightly slower than `HashMap` for insertions/deletions (because it maintains order).**  
//  
// 📌 **Important Notes:**  
// - **Does NOT support `putFirst()` or `putLast()` functions.**  
// - **Keys & Values can be of any data type.**  
*/

package Day_25;

import java.util.LinkedHashMap;
import java.util.Map;

public class Hash_Map_LikedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedHashMap<String, String> LHM = new LinkedHashMap<>();
		
		LHM.put("India", "New Dehli");
		LHM.put(null, null);
		LHM.put("Kolhapur", null);
		LHM.put("Norway","Oslo");
		LHM.putFirst("UK", "London");
		LHM.putLast("France", "Paris");
		LHM.put("", "");
		
		System.out.println(LHM);
		
		for(Map.Entry<String, String> al:LHM.entrySet()) {
			System.out.println(al.getKey() + " " + al.getValue());
		}
	}

}
