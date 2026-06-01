/* 
// First Program -
// ✅ EnumSet in Java
//
// 🔹 What is EnumSet?
//   - EnumSet is a specialized implementation of the Set interface for storing Enum constants efficiently.
//   - It is part of the `java.util` package.
//   - `enum` is a **keyword in Java** used to define a collection of named constant values.
//
// 🔹 Key Features:
//   - **Optimized for Enums**: Works only with Enums (cannot store other types).
//   - **Faster than HashSet**: Internally uses **bitwise operations** for high performance.
//   - **Does not allow null values**: Adding `null` will throw a `NullPointerException`.
//
// 🔹 Syntax:
//     Set<Days> s = EnumSet.of(Days.MONDAY, Days.TUESDAY);  // Specific values
//     Set<Days> d = EnumSet.allOf(Days.class);  // All values
//
// 🔹 Required Imports:
//     import java.util.EnumSet;
//     import java.util.Iterator;
//     import java.util.Set;
//
// 🔹 Traversing an EnumSet using an Iterator:
//
//     Iterator<Days> it = s.iterator();
//     while (it.hasNext()) {
//         System.out.println(it.next());
//     }
//
// 🔹 Steps to Implement:
//   1️) Define an `enum` with unique constant values (null values are not allowed).
//   2️) Create an `EnumSet` using `of()` (specific values) or `allOf()` (all values).
//   3️) Use an `Iterator` to traverse through the EnumSet.
//   4️) Use a loop to print the elements.
//
// 🔹 Example:
//
    enum Days { MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY }

    public class EnumSetExample {
        public static void main(String[] args) {
            Set<Days> s = EnumSet.of(Days.MONDAY, Days.TUESDAY);
            Iterator<Days> it = s.iterator();

            while (it.hasNext()) {
                System.out.println(it.next());
            }
        }
    }
*/

package Day_31;

import java.util.EnumSet;
import java.util.Iterator;
import java.util.Set;

enum days {
	Monday, Tuesday, Wednsday, Thursday, Friday, Saturday, Sunday; // Constant Values.
}

public class Enum_Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Set<days> s = EnumSet.of(days.Monday, days.Tuesday);
		Iterator<days> it = s.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
		
		Set<days> d = EnumSet.allOf(days.class);
		Iterator<days> i = d.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
	}

}
