/*  
// 📌 **Fourth Program - 
// Collection Framework - ArrayList**  
//  
// 📌 **Collection Framework Hierarchy:**  
//  
//                           Iterator (Interface) (Super)  
//                                |  
//                     Collection (Interface) / Collections (Utility Class)  
//                                |  
//    ----------------------------------------------------------------------  
//    |                                     |                               |  
//  List (Interface)                      Set (Interface)                Map (Interface)  
//    |                                     |                               |  
//  ------------------          ----------------------         ----------------------  
//  |                |         |                    |         |                    |  
//  ArrayList      LinkedList  HashSet          LinkedHashSet  HashMap         LinkedHashMap  
//  (Class)       (Class)      (Class)          (Class)        (Class)         (Class)  
//  
// 📌 **Key Points About ArrayList:**  
// ✅ **ArrayList is a resizable array-based implementation of the `List` interface.**  
// ✅ **It uses a dynamic array to store elements (Automatically grows when needed).**  
// ✅ **Allows `null` values and duplicate elements.**  
// ✅ **Maintains insertion order (First-In-First-Out for general usage, NOT Queue-based FIFO).**  
// ✅ **Provides random access via indexing (Fast retrieval using `.get(index)`).**  
// ❌ **Slower than `LinkedList` for frequent insertions/deletions (except at the end).**  
// ❌ **Not synchronized (Use `Collections.synchronizedList(new ArrayList<>())` for thread safety).**  
//  
// 📌 **Performance Comparison:**  
// ✅ **Faster than `LinkedList` for retrieval (`O(1)`)**  
// ❌ **Slower than `LinkedList` for insertions/deletions (`O(n)`)**  
// ❌ **Slower than `HashSet`, `LinkedHashSet`, `HashMap`, and `LinkedHashMap` for searching (`O(n)`)**  
//  
// 📌 **Syntax:**  
// ArrayList<Integer> al = new ArrayList<>();  
//  
// 📌 **Import Statement:**  
// import java.util.ArrayList;  
//  
// 📌 **Operations & Methods:**  
// - `.add(element)` → Adds an element to the list.  
// - `.get(index)` → Retrieves the element at the given index.  
// - `.remove(index)` → Removes the element at the given index.  
// - `.contains(element)` → Checks if an element exists in the list.  
// - `.clear()` → Removes all elements from the list.  
// - `.size()` → Returns the number of elements in the list.  
// - `.set(index, newValue)` → Updates the element at the given index.  
// - `.indexOf(element)` → Returns the index of the first occurrence of the element.  
//  
// 📌 **Why Use Collection Framework?**  
// ✅ **Provides reusable data structures for efficient data management.**  
// ✅ **Offers multiple implementations (`ArrayList`, `LinkedList`, `HashMap`, etc.).**  
// ✅ **Supports advanced operations: Sorting, Searching, and Iteration efficiently.**  
*/


package Day_24;

import java.util.ArrayList;

public class Array_List {

	public static void main(String[] args) {
		//ArrayList<Integer> al = new java.util.ArrayList<Integer>();
		ArrayList<Integer> al = new ArrayList<Integer>();
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		System.out.println(al);
		al.remove(3);
		System.out.println(al);
		System.out.println(al.get(1));
		System.out.println(al.contains(10));
		al.clear();
		System.out.println(al);
	}

}
