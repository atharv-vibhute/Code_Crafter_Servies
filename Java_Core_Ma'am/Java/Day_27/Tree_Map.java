/*
// First Program -
// Tree Map -

What is a TreeMap?
A TreeMap in Java is a key-value pair collection that stores entries in sorted order based on the keys. It is implemented using a self-balancing Red-Black Tree.

📌 Key Features of TreeMap
✅ TreeMap stores elements in a sorted order based on keys.
✅ It maintains a Red-Black Tree structure for efficient search, insertion, and deletion.
✅ Keys must be unique (No duplicate keys allowed).
✅ Allows multiple duplicate values but not duplicate keys.
✅ Does not allow null keys, but allows multiple null values.
✅ Faster than HashMap for sorted data retrieval.
✅ Time Complexity: O(log n) for put(), get(), remove().

📌 Import Statement
import java.util.TreeMap;

📌 Syntax
TreeMap<Integer, String> map = new TreeMap<>();

📌 Diagram of TreeMap (Red-Black Tree)
                 (Root)
                    50
                  /    \
                30      70
               /  \    /  \
             20   40  60   80
1) Sorted by Key
2) Self-Balancing Red-Black Tree
3) Efficient Search and Insertion: O(log n)

📌 When to Use TreeMap?
🔹 When you need sorted key-value pairs.
🔹 When O(log n) complexity is acceptable for insert/search.
🔹 When you don’t need null keys but allow multiple null values.

🚀 TreeMap is best for scenarios where sorting and quick retrieval are required!
 */

package Day_27;

import java.util.TreeMap;
import java.util.Map;

public class Tree_Map {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeMap<Integer, String> TM = new TreeMap<>();
		//TM.put(null, null); // It is does not allow the null key.
		TM.put(1, "One");
		TM.put(2, "Two");
		TM.put(3, "Three");
		TM.put(4, "");
		TM.put(5, "Five");
		TM.put(6, "Six");
		TM.put(5, ""); // It is put new value on old value.
		TM.put(7, null);
		TM.put(8, "Eight");
		
		System.out.println(TM);
		for(Map.Entry<Integer, String> al: TM.entrySet()) {
			System.out.println(al.getKey() + " " + al.getValue());	
		}
		
		TM.remove(1);
		System.out.println(TM);
	}

}
