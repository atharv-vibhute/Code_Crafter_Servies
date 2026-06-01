/*
// First Program -
// TreeSet in Java
A TreeSet in Java is a collection that stores elements in a sorted, tree-based structure. It implements the NavigableSet interface and is based on a Self-Balancing Binary Search Tree (Red-Black Tree).

📌 Import Statement: 
import java.util.TreeSet;  
  
📌 Syntax:
TreeSet<String> ts = new TreeSet<>();

📌 Key Features of TreeSet
1) Sorted Order – TreeSet automatically sorts elements in natural order or using a custom comparator.
2) No Duplicate Values – It does not allow duplicate values; duplicate elements are overridden.
3) No Null Values – It does not allow null elements (throws NullPointerException).
4) Faster Access than LinkedList/ArrayList – Due to the tree structure, search, insert, and delete operations have O(log n) time complexity.
5) Maintains Ascending Order – Elements are stored left-to-right in sorted order.
6) Implements Self-Balancing Binary Tree (Red-Black Tree) – Each node has at most two child nodes for maintaining balance.
7) Slower than HashSet – Because HashSet uses hashing (O(1)) while TreeSet sorts elements (O(log n)).

📌 TreeSet Structure (Diagram)
                 (Root)
                    50
                  /    \
                30      70
               /  \    /  \
             20   40  60   80
1) The Root node is 50.
2) Each Subhead (Branch) can have at most 2 children.
3) Tail Nodes (Leaf Nodes) have no children (20, 40, 60, 80).
4) The Tree maintains balance (ensuring O(log n) performance).

📌 Important Notes:
1) headSet("C", false) → Returns elements before C (excluding C).
2) tailSet("C", true) → Returns elements from C onwards (including C).
3) TreeSet does NOT maintain insertion order (unlike ArrayList).
4) It is slower than TreeMap, but more secure for sorted sets.
 */

package Day_26;

import java.util.TreeSet;

public class Tree_Set {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet<String> TS = new TreeSet<>();
	//	TS.add(null);
		TS.add("A");
		TS.add("B");
		TS.add("C");
		TS.add("D");
		TS.add("E");
		TS.add("F");
		TS.add("G");
		TS.add("H");
		TS.add("H");
		
		System.out.println(TS.headSet("C",false));
				System.out.println(TS);
		
		for(String tree: TS) {
			System.out.println(tree);
		}
	}

}
