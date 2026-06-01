/*
 * First Program -
 * Collections.sort() -
 * 
 * Collections.sort() is a method that sorts elements in ascending order for numbers and
 * lexicographically (dictionary order) for strings.
 * 
 * 📌 Syntax:
 * Collections.sort(list);
 * 
 * 📌 Required Import:
 * import java.util.Collections;
 * 
 * 📌 To reverse a list:
 * Collections.reverse(list);   // Reverses the list (not sorted)
 * 
 * 📌 To sort in descending order:
 * Collections.sort(list, Collections.reverseOrder());
 */

package Day_29;

import java.util.*;

public class ArrayList_Sort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> al = new ArrayList<>();
		System.out.println("Give the number of element: ");
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i = 0; i < n; i++) {
			System.out.println("Enter " + (i + 1) + "th the element: ");
			int no = sc.nextInt();
			al.add(no);
		}
		sc.close();
		
		System.out.println(al);
		for(Integer a: al) {
			System.out.println(a);
		}
		
		Collections.sort(al);
		
		System.out.println(al);
		for(Integer a: al) {
			System.out.println(a);
		}
		
		al.reversed();
		System.out.println(al);
		for(Integer a: al) {
			System.out.println(a);
		}
	}

}
