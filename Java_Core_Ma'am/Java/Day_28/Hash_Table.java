/*
// First Program -
// Hash Table -

📌 HashTable in Java
A Hashtable in Java is a collection that stores key-value pairs using a hashing mechanism. It is similar to HashMap but has important differences, such as synchronization and not allowing null keys or values.

📌 Key Features of Hashtable
✅ Stores key-value pairs using hashing.
✅ Does NOT allow null keys or null values.
✅ Keys must be unique (no duplicates).
✅ Thread-safe (synchronized) – suitable for multi-threaded environments.
✅ Slower than HashMap due to synchronization overhead.
✅ Time Complexity:
O(1) (Best/Average case for put(), get())
O(n) (Worst case due to collisions)

📌 How Data is Stored in Hashtable?
Hash Function:
1) The key is passed through a hash function to determine an index (bucket location).
2) The bucket stores key-value pairs.

Collision Handling (Chaining):
1) If multiple keys hash to the same index, they are stored in a linked list at that bucket.
2) Java 8+ optimizes this using Red-Black Trees when too many entries exist in one bucket.

Overriding Behavior:
1) If a key already exists, the new value overrides the old value.

📌 Diagram of Hashtable Storage
Index | Key  | Value   | Points to (Linked List)
----------------------------------------
  0   |  12  | "Alice" |  → (22, "Bob") → null
  1   |  35  | "Charlie" | → null
  2   |  42  | "David" |  → (52, "Eve") → null
  3   |  17  | "Frank" |  → null
  4   |  -   |   -   | (Empty)
  5   |  99  | "Grace" | → null
1) Keys 12 and 22 collide and are stored using chaining (linked list).
2) Keys 42 and 52 collide, forming another linked list.
3) Each bucket contains either a key-value pair or a linked list/tree if collisions occur.

📌 Import Statement
import java.util.Hashtable;
import java.util.Map.Entry;

📌 Syntax
Hashtable<Integer, String> ht = new Hashtable<>();

📌 When to Use Hashtable?
🔹 When you need thread-safe key-value storage.
🔹 When you don’t need null keys or values.
🔹 When fast lookups (O(1)) are needed with possible collisions handled using chaining.
*/

package Day_28;

import java.util.Hashtable;
import java.util.Map.Entry;

public class Hash_Table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hashtable<Integer, String> HT = new Hashtable<>();
		HT.put(1, "First");
		HT.put(2, "Null");
		HT.put(3, "Third");
		HT.put(4, "Null");
		HT.put(5, "Fifth");
		HT.put(6, "");
	//	HT.put(7, null); // It is doesn't allow the null value
		HT.put(8, "Eighth");
	//	HT.put(null, "");  // It is doesn't allow the null key
		HT.put(9, "Ninth");
		HT.put(10, "Tenth");
		HT.put(11, "");
		HT.put(12, "Twelth");
		
		System.out.println(HT);
		for(Entry<Integer, String> al: HT.entrySet()) {
			System.out.println(al.getKey() + " " + al.getValue());
		}
		
		HT.remove(5);
		System.out.println(HT);
	}

}
